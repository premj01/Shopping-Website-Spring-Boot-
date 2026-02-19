package com.ecomerse.ecomerse.services;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class WebSearchService {
    public String search(String squery ){
        System.out.println("Genereting in web level 1");

        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );

            Page page = browser.newPage();
//            squery = squery.replaceAll(" " , "+");
            System.out.println("Search query is " +squery);
//            page.navigate("https://www.google.com/search?q="+squery);
//            page.navigate(squery);


            String title = page.title();
            System.out.println("title : "+title);
            System.out.println("Genereting in web level 1.1");
            System.out.println( "page tostirng is : "+page.toString());


            browser.close();
            return title;
        }catch (Exception e){
            return  e.getMessage();
        }
    }
    @Async
    public CompletableFuture<String> fetchWebInfo(String query){
        return CompletableFuture.completedFuture(
            search(query)
        );
    }
}
