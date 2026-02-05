package jsp.springboot.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.springboot.entity.Shipment;

public interface ShipmentRepository  extends JpaRepository<Shipment, Integer>{
	
	Optional<Shipment> findByTrackingNumber(String trackingNumber);
	
	List<Shipment> findByCarrier(String carrier);
	List<Shipment> findByStatus(String Status);

	

}
