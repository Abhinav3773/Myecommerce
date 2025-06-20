package com.app.PiyushClothCollection.api;

import java.io.IOException;
import java.util.List;

import com.app.PiyushClothCollection.dto.ProductVariantDTO;
import com.app.PiyushClothCollection.entity.ProductVariant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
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

import com.app.PiyushClothCollection.dto.ProductDTO;
import com.app.PiyushClothCollection.entity.Product;
import com.app.PiyushClothCollection.service.ProductService;


@RestController
@RequestMapping("/product")
public class ProductAPI {
	
	@Autowired
	private ProductService productService;	
	
//  1. Fetch All Product : fetch a list of all products on the basis of category(saree/suit....) with limited info :plp
	
	@GetMapping("/get-all-prod")
    public ResponseEntity<List<ProductDTO>> getAllProduct() throws IOException{
		List<ProductDTO> productDTO = productService.getAllProduct();
    	return new ResponseEntity<>(productDTO, HttpStatus.OK);
    }

	
// Fetch all the details of the product with all variants
	
	@GetMapping("/get-prod/{id}")
    public ResponseEntity<ProductDTO> getProduct(@PathVariable String id) throws IOException{
    	ProductDTO productDTO = productService.getProduct(id);
    	return new ResponseEntity<>(productDTO, HttpStatus.OK);
    }
	
// Fetch a specific variant of a product
	
	@GetMapping("/get-prod/{id}/{variantId}")
    public ResponseEntity<ProductDTO> getProductWithVariant(@PathVariable String id, @PathVariable String variantId) throws IOException{
    	ProductDTO productDTO = productService.getProductWithVariant(id,variantId);
    	return new ResponseEntity<>(productDTO, HttpStatus.OK);
    }
	
	
	
//	To Add a new product 
//	http://localhost:8080/product/create-prod

    @PostMapping("/create-prod")
    public ResponseEntity<Product> createProduct(@RequestBody ProductDTO productDTO) throws IOException{
    	Product product = productService.createProduct(productDTO);
    	return new ResponseEntity<>(product, HttpStatus.CREATED);
    }

    @PostMapping("/add-variant/{productId}")
    public ResponseEntity<Product> createVariant(@PathVariable String productId, @RequestBody ProductVariantDTO productVariantDTO) throws IOException{
        Product product = productService.createVariant(productId, productVariantDTO);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }

//    To Update any product
    
    @PutMapping("/update-prod/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable String id, @RequestBody ProductDTO productDTO) throws IOException{
    	Product product = productService.updateProduct(id,productDTO);
    	return new ResponseEntity<>(product, HttpStatus.OK);
    }


//    To Remove any Product
    
    @DeleteMapping("remove-prod/{id}")
    public ResponseEntity<Product> deleteProduct(@PathVariable String id) throws IOException{
    	Product product = productService.deleteProduct(id);
    	return new ResponseEntity<>(product, HttpStatus.CREATED);
    }
    
//    To Remove any Variant 
    
    @DeleteMapping("remove-prod/{id}/{variantId}")
    public ResponseEntity<Product> deleteProductVariant(@PathVariable String id, @PathVariable String variantId) throws IOException{
    	Product product = productService.deleteProductVariant(id,variantId);
    	return new ResponseEntity<>(product, HttpStatus.CREATED);
    }
    
//    Search on the basis of product Category (saree/ suit...)
//    http://localhost:8080/product/category-prod/Saree
    
    @GetMapping("category-prod/{categoryName}")
    public ResponseEntity<List<ProductDTO>> getProductsByCategory(@PathVariable String categoryName) throws IOException{
    	List<ProductDTO> productDTO = productService.getProductsByCategory(categoryName);
    	return new ResponseEntity<>(productDTO, HttpStatus.OK);
    }
	
    
//    Filter Api : to fetch the list of products on the basis of the filters selected (color, work, type, fabric)
//    http://localhost:8080/product/filter-prod?color=Red&work=Embroidery
    
    @GetMapping("/filter-prod")
    public ResponseEntity<List<Product>> filterProducts(
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String work,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String fabric,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice) throws IOException {
        
        List<Product> products = productService.filterProducts(color, work, type, fabric, minPrice, maxPrice);
        return ResponseEntity.ok(products);
    }

}
