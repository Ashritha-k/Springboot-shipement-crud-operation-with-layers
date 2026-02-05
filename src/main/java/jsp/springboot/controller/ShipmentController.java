package jsp.springboot.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Shipment;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordAvilableException;
import jsp.springboot.repository.ShipmentRepository;
import jsp.springboot.service.ShipmentService;

@RestController
@RequestMapping("shipment/details")
public class ShipmentController {
	@Autowired
	private ShipmentService shipmentService;
	
	
	@PostMapping
	public ResponseEntity<ResponseStructure<List<Shipment>> >saveShipment(@RequestBody List<Shipment> shipment)
	{
		return shipmentService.saveShipment(shipment);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Shipment>>> allshipmentDetails()
	{ return shipmentService.allshipmentDetails();
	
	}
		@GetMapping("/{id}")
		public ResponseEntity<ResponseStructure<Shipment>> shipmentDetail(@PathVariable Integer  id)
		{
			return shipmentService.shipmentDetail(id);
			
		}
	
		
		@PutMapping("/{id}")
		public ResponseEntity<ResponseStructure<Shipment>> updatingshipment( @PathVariable Integer id,@RequestBody Shipment shipment )
		{
		return shipmentService.updatingshipment(id,shipment);
		}
		@DeleteMapping("/{id}")
		public ResponseEntity<ResponseStructure<String>> deletingShipment(@PathVariable Integer id){
			return shipmentService.deletingShipment(id);
		}
		@GetMapping("/tracking")
		 public ResponseEntity<ResponseStructure<Shipment>> fetchByTrackingNumber(@RequestParam String trackingNumber)
		 {
	
			return shipmentService.fetchByTrackingNumber(trackingNumber);
		 }
		@GetMapping("page/{pN}/{pS}/{feild}")
		public ResponseEntity<ResponseStructure<Page<Shipment>>> fetchByPaginationAndSorting(@PathVariable int pN,@PathVariable int pS,@PathVariable String feild)
		{
			return shipmentService.fetchShipmentByPaginationAndSorting(pN, pS, feild);
		}
		@GetMapping("/carrier")
		public ResponseEntity<ResponseStructure<List<Shipment>>> fetchAllshipmentDetailsByCarrier(@RequestParam String carrier)
		{ 
			return shipmentService.fetchallshipmentDetailsByCarrier(carrier);
		}
		@GetMapping("/status")
		public ResponseEntity<ResponseStructure<List<Shipment>>> fetchAllshipmentDetailsByStatus(@RequestParam String status)
		{ 
			return shipmentService.fetchallshipmentDetailsByStatus(status);
		}

	}
	

