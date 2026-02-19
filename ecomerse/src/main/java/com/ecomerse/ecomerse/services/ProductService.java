package com.ecomerse.ecomerse.services;

import com.ecomerse.ecomerse.model.Product;
import com.ecomerse.ecomerse.repo.ProductRepo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.hibernate.internal.util.compare.ComparableComparator;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
@AllArgsConstructor
public class ProductService {

    private ProductRepo repo;
    AiServiceTextGen aiServiceTextGen;
    WebSearchService webSearchService;



    public List<Product> getAllProducts() {
       return repo.findAll();
    }

    public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
        product.setFiledata(imageFile.getBytes());
        product.setFilename(imageFile.getOriginalFilename());
        product.setFiletype(imageFile.getContentType());
        return repo.save(product);
    }

    public Product getImage(int productId) {
        return repo.findById(productId).orElse(new Product());
    }

    public Product getProductByProductId(int id) {
        return repo.findById(id).orElse(new Product());
    }

    public void deleteProductById(int id) throws IOException {
        repo.deleteById(id);
    }

    @Transactional
    public void updateProductById(int id, Product pd, MultipartFile file) throws IOException{
            Product p = repo.findById(id).orElseThrow(()->new RuntimeException("Product Not Found"));
            p.setName(pd.getName());
            p.setBrand(pd.getBrand());
            p.setDescription(pd.getDescription());
            p.setCategory(pd.getCategory());
            p.setReleasedate(pd.getReleasedate());
            p.setProductAvailable(pd.isProductAvailable());
            p.setStockQuantity(pd.getStockQuantity());
            p.setPrice(pd.getPrice());
            p.setFilename(file.getOriginalFilename());
            p.setFiletype(file.getContentType());
            p.setFiledata(file.getBytes());
            repo.save(p);

    }

    public List<Product> searchProductsByValue(String keyword) {
       return  repo.searchProducts(keyword);
    }



    public String askAIAboutProduct(int id, String question) throws Exception {
        Product product = repo.findById(id).orElseThrow(()->new RuntimeException("Product Not found")) ;

        CompletableFuture<String> aiFuture = aiServiceTextGen.askAIUsingProduct(product , question);
        CompletableFuture<String> webFuture = webSearchService.fetchWebInfo(question);

        String aiAnswer = aiFuture.join();
        String webAnswer = webFuture.join();
        System.out.println("AI says : " + aiAnswer);
        System.out.println("web says : " + webAnswer);
        String prompt = product.toString() + "\n replay by AI "+ aiAnswer+ "\nweb scrap answer " +webAnswer+" \n"+question + "\n Summarize all above stuff give give very short chat answer to user and dont make feels like talking to AI";
        return aiServiceTextGen.promptInoutForAi(prompt);
    }
}
