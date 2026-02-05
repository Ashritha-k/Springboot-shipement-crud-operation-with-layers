package jsp.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import jsp.springboot.dao.ShipmentDao;
import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Shipment;
import jsp.springboot.exception.IdNotFoundException;

@Service
public class ShipmentService {
	@Autowired
	private ShipmentDao shipmentDao;
	
	public ResponseEntity<ResponseStructure<List<Shipment>>> saveShipment( List<Shipment> shipment)
	{
		ResponseStructure<List<Shipment>>response = new ResponseStructure<List<Shipment>>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Succesfull");
		response.setData(shipmentDao.saveShipment(shipment));
		return new ResponseEntity<ResponseStructure<List<Shipment>>>(response,HttpStatus.CREATED);
		
	}
	public ResponseEntity<ResponseStructure<List<Shipment>>> allshipmentDetails()
	{
		ResponseStructure<List<Shipment>> response = new ResponseStructure<List<Shipment>>();
		
			response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Fetched Succesfully");
		response.setData(shipmentDao.allshipmentDetails());
		return new ResponseEntity<ResponseStructure<List<Shipment>>>(response,HttpStatus.OK);
		
		}
	public ResponseEntity<ResponseStructure<Shipment>> shipmentDetail( Integer  id)
	{
		ResponseStructure<Shipment> response = new ResponseStructure<Shipment>();
		
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("record fetched ");
			response.setData(shipmentDao.shipmentDetail(id));
			return new ResponseEntity<ResponseStructure<Shipment>>(response,HttpStatus.OK);
		
	}
	public ResponseEntity<ResponseStructure<Shipment>> updatingshipment(Integer id ,Shipment shipment )
	{
		ResponseStructure<Shipment> response = new ResponseStructure<Shipment>();
		
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("record updated ");
			response.setData(shipmentDao.updatingshipment(id,shipment));
			return new ResponseEntity<ResponseStructure<Shipment>>(response,HttpStatus.OK);
				
	}
	public ResponseEntity<ResponseStructure<String>> deletingShipment( Integer id){
		ResponseStructure<String> response = new ResponseStructure<String>();

	    shipmentDao.deletingShipment(id); 
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage(" deleted ");
			response.setData("success");
			return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
					
		}
	public ResponseEntity<ResponseStructure<Shipment>> fetchByTrackingNumber(String trackingNumber)
	{
		ResponseStructure<Shipment> response = new ResponseStructure<Shipment>();
		
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("record fetched ");
			response.setData(shipmentDao.fetchByTrackinNumber(trackingNumber));
			return new ResponseEntity<ResponseStructure<Shipment>>(response,HttpStatus.OK);
		
	}
	
	public ResponseEntity<ResponseStructure<Page<Shipment>> >fetchShipmentByPaginationAndSorting( int pN,int pS,String feild)
	{
		ResponseStructure<Page<Shipment>> response = new ResponseStructure<Page<Shipment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("record fetched ");
		response.setData(shipmentDao.getShipmentByPaginationAndSorting(pN, pS, feild));
		return new ResponseEntity<ResponseStructure<Page<Shipment>>>(response,HttpStatus.OK);
	
	}

	public ResponseEntity<ResponseStructure<List<Shipment>>> fetchallshipmentDetailsByCarrier(String carrier)
	{
		ResponseStructure<List<Shipment>> response = new ResponseStructure<List<Shipment>>();
		
			response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Fetched Succesfully");
		response.setData(shipmentDao.fetchShipmentByCarrier(carrier));
		return new ResponseEntity<ResponseStructure<List<Shipment>>>(response,HttpStatus.OK);
		
		}
	public ResponseEntity<ResponseStructure<List<Shipment>>> fetchallshipmentDetailsByStatus(String status)
	{
		ResponseStructure<List<Shipment>> response = new ResponseStructure<List<Shipment>>();
		
			response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Fetched Succesfully");
		response.setData(shipmentDao.fetchShipmentByStatus(status));
		return new ResponseEntity<ResponseStructure<List<Shipment>>>(response,HttpStatus.OK);
		
		}
	

	

	
	

}
