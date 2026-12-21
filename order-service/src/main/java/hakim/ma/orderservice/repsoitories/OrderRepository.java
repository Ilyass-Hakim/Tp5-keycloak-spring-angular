package hakim.ma.orderservice.repsoitories;


import hakim.ma.orderservice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}
