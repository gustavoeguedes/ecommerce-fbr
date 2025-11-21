package guedes.gustavo.ecommerce_fbr.service;

import guedes.gustavo.ecommerce_fbr.controller.dto.CreateOrderDto;
import guedes.gustavo.ecommerce_fbr.controller.dto.OrderItemDto;
import guedes.gustavo.ecommerce_fbr.controller.dto.OrderSummaryDto;
import guedes.gustavo.ecommerce_fbr.entities.*;
import guedes.gustavo.ecommerce_fbr.exception.CreateOrderException;
import guedes.gustavo.ecommerce_fbr.repository.OrderItemRepository;
import guedes.gustavo.ecommerce_fbr.repository.OrderRepository;
import guedes.gustavo.ecommerce_fbr.repository.ProductRepository;
import guedes.gustavo.ecommerce_fbr.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(UserRepository userRepository, OrderRepository orderRepository, ProductRepository productRepository) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public OrderEntity createOrder(CreateOrderDto dto) {

        var order = new OrderEntity();
        var user = validateUser(dto);
        var orderItems = validateOrderItems(order, dto);
        var total = calculateOrderTotal(orderItems);
        order.setOrderDate(LocalDateTime.now());
        order.setUser(user);
        order.setTotal(total);
        order.setItems(orderItems);
        return orderRepository.save(order);
    }

    private BigDecimal calculateOrderTotal(List<OrderItemEntity> items) {
        return items.stream()
                .map(item -> item.getSalePrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private UserEntity validateUser(CreateOrderDto dto) {
        return userRepository.findById(dto.userId())
                .orElseThrow(() -> new CreateOrderException("user not found"));


    }

    private List<OrderItemEntity> validateOrderItems(OrderEntity order, CreateOrderDto dto) {
        if(dto.items().isEmpty()) {
            throw new CreateOrderException("order items is empty");
        }
        return dto.items()
                .stream()
                .map(orderItemDto -> getOrderItem(order, orderItemDto))
                .toList();
    }

    private OrderItemEntity getOrderItem(OrderEntity order , OrderItemDto dto) {
        var orderItemEntity = new OrderItemEntity();
        var id = new OrderItemId();
        var product = getProduct(dto.productId());

        id.setProduct(product);
        id.setOrder(order);
        orderItemEntity.setId(id);
        orderItemEntity.setQuantity(dto.quantity());
        orderItemEntity.setSalePrice(product.getPrice());

        return orderItemEntity;
    }

    private ProductEntity getProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new CreateOrderException("product not found"));
    }

    public Page<OrderSummaryDto> findAll(int page, int pageSize) {
        var pageable = PageRequest.of(page, pageSize);
        return orderRepository.findAll(pageable)
                .map(order -> new OrderSummaryDto(
                        order.getOrderId(),
                        order.getOrderDate(),
                        order.getUser().getUserId(),
                        order.getTotal()
                ));
    }

    public Optional<OrderEntity> findById(Long orderId) {
        return orderRepository.findById(orderId);
    }
}
