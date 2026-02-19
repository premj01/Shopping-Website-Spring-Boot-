package com.ecomerse.ecomerse;

import com.ecomerse.ecomerse.model.Product;
import com.ecomerse.ecomerse.services.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin()
public class ProductController {

    ProductService service;
    public ProductController(ProductService productService){
        this.service = productService;
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
         List<Product> products = service.getAllProducts();
        if(products != null){
            return new ResponseEntity<>(products , HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImage(@PathVariable int productId){
        Product p= service.getImage(productId);
        return  ResponseEntity.ok().contentType(MediaType.valueOf(p.getFiletype())).body(p.getFiledata()) ;
    }

    @PostMapping("/product")
    public ResponseEntity<?> addproduct(@RequestPart Product product , @RequestPart MultipartFile imageFile){
        try{

        Product product1 = service.addProduct(product,imageFile);
        return new ResponseEntity<>( product1 , HttpStatus.CREATED);
        }catch (Exception e){
           return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductByProductId(@PathVariable int id){
        return  ResponseEntity.ok().body(service.getProductByProductId(id));
    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<?> deleteProductById(@PathVariable int id){
        try{
            service.deleteProductById(id);
        return  new ResponseEntity<>(HttpStatus.OK);
        }catch (Exception e)
        {
        return  new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProductById(@PathVariable int id , @RequestPart Product product , @RequestPart MultipartFile imageFile)
    {
        try {
        service.updateProductById(id, product, imageFile);
        return new ResponseEntity<>(HttpStatus.OK);
        }catch (Exception e){
        return new ResponseEntity<>(e.getMessage() , HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProdutsByValue(@RequestParam String keyword ){
        return  new ResponseEntity<>(service.searchProductsByValue(keyword),HttpStatus.OK);

    }
    @PostMapping("/product/ask/{id}")
    public ResponseEntity<?> askAIAboutProduct(@PathVariable int id , @RequestBody Map<String,String> body){
       String question = body.get("question");
        try{
        return new ResponseEntity<>(service.askAIAboutProduct(id , question) , HttpStatus.OK);
       }catch (Exception e){
        return new ResponseEntity<>( e.getMessage() , HttpStatus.NOT_FOUND);
       }
    }
}
