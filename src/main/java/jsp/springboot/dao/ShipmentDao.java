package jsp.springboot.dao;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Shipment;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordAvilableException;
import jsp.springboot.repository.ShipmentRepository;

@Repository
public class ShipmentDao {
	@Autowired
	private ShipmentRepository shipmentRepository;
	
	
	public List<Shipment >saveShipment(List<Shipment >shipment)
	{
		return shipmentRepository.saveAll(shipment);

	}
	public List<Shipment> allshipmentDetails()
	{
		List<Shipment> shipments = shipmentRepository.findAll();
		if(shipments.isEmpty())
		{
			throw  new NoRecordAvilableException("No records avilable in db");
			
		}
		else return shipments;
	}
	public Shipment shipmentDetail( Integer  id)
	{
		Optional<Shipment> opt = shipmentRepository.findById(id);
		if(opt.isPresent())
		{
			return opt.get();
		}
		else
			throw new IdNotFoundException("id is not present in the database");
		
		
	}
	
	public Shipment updatingshipment(Integer id, Shipment shipment )
	{
		 if (shipment.getId() == null) {
	            throw new IdNotFoundException("Id must be provided");
	        }
	        Optional<Shipment> opt = shipmentRepository.findById(shipment.getId());
	        if (opt.isPresent()) {
	            return shipmentRepository.save(shipment);
	        }
	        throw new IdNotFoundException("Id not found");
	    }
	public void deletingShipment(Integer id){
		Optional<Shipment> opt = shipmentRepository.findById(id);
		
		if(opt.isPresent())
		{
			shipmentRepository.deleteById(id);		
		}
		else 
			throw new IdNotFoundException("id not present in Db");
		

	}
	public Shipment fetchByTrackinNumber(String trackingNumber)
	{
		Optional<Shipment> opt = shipmentRepository.findByTrackingNumber(trackingNumber);
		if(opt.isPresent())
		{
			return opt.get();
		}
		else
			throw new IdNotFoundException("id is not present in the database");
		
		
	}
	public Page<Shipment> getShipmentByPaginationAndSorting(int pN,int pS,String feild)
	{
		Page<Shipment> pages = shipmentRepository.findAll(PageRequest.of(pN, pS, Sort.by(feild).ascending()));
		if(pages.isEmpty())
		{
			throw new NoRecordAvilableException("No record present in database");
			
			
		}
		else {
			return pages;
		}
	}
	public List<Shipment> fetchShipmentByCarrier(String carrier){
	List<Shipment> shipments = shipmentRepository.findByCarrier(carrier);
	if(shipments.isEmpty())
	{
		throw  new NoRecordAvilableException("No records avilable in db");
		
	}
	else return shipments;

	
	}
	public List<Shipment> fetchShipmentByStatus(String Status){
		List<Shipment> shipments = shipmentRepository.findByStatus(Status);
		if(shipments.isEmpty())
		{
			throw  new NoRecordAvilableException("No records avilable in db");
			
		}
		else return shipments;

		
		}
}

