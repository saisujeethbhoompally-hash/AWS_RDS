package src.main.java.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import src.main.java.entity.ProductEntity;
import src.main.java.repository.IProductRepository;

@RestController
public class ProductController {
	
	@Autowired	
	private IProductRepository ipr;
	
	@PostMapping(value="/saveProduct",
			consumes= {MediaType.APPLICATION_XML_VALUE,
					MediaType.APPLICATION_JSON_VALUE})
	public ResponseEntity<String> saveProduct(@RequestBody ProductEntity pe){
		ProductEntity pev=ipr.save(pe);
		String completeProductValues=pev.getProductId()+" :: "+pev.getProductCode()+" :: "
				+pev.getProductName()+" :: "+pev.getProductType()+
				" :: "+pev.getCreatedDateTime()+" :: "+pev.getLastUpdatedDateTime()+
				" :: "+pev.getLineOfBusiness();
		return new ResponseEntity<>(completeProductValues,HttpStatus.CREATED);
	}
	
	@GetMapping(value="/getProducts",
			produces= {MediaType.APPLICATION_XML_VALUE,
					MediaType.APPLICATION_JSON_VALUE})
	public ResponseEntity<List<ProductEntity>> getProducts(){
		List<ProductEntity> lpe=ipr.findAll();
		return new ResponseEntity(lpe,HttpStatus.OK);
	}
	@GetMapping(value="/getProduct",
			produces= {MediaType.APPLICATION_XML_VALUE,
					MediaType.APPLICATION_JSON_VALUE})
	public ResponseEntity<ProductEntity> getProduct(String productCode){
		ProductEntity pe=ipr.findByProductCode(productCode);
		return new ResponseEntity(pe,HttpStatus.OK);
	}
}
