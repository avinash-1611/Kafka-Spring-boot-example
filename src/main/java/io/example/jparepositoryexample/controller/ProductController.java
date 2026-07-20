package io.example.jparepositoryexample.controller;

import io.example.jparepositoryexample.dto.Product;
import io.example.jparepositoryexample.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// is used in Spring boot
// is used t create Restful Web Services (REST API)
// it tell to spring that class handles HTTP requests and responses
// internally it combine @Controller and @ResponseBody
// @Controller - this annotation is used to define a controller class in Spring MVC.
// It indicates that the class is responsible for handling HTTP requests and returning responses.
// The @Controller annotation is typically used in traditional web applications where the controller returns views (HTML pages) to the client.
// @ResponseBody - returns the response directly as the body of the HTTP response, rather than rendering a view.
@RestController
@RequestMapping("/API")
// used to map on http request URL to controller or specific controller method
// this is class level. it defines a base URL for all method in the controller
public class ProductController {

    @Autowired
    ProductService productService;

    // Method level RequestMapping
    @RequestMapping(value="/check" , method = RequestMethod.GET)
    public String check() {
        return "Product API is working!";
    }

    @RequestMapping(value = "/display" ,method=RequestMethod.GET)
    public  String display(){
        return "Displaying product information!";
    }

    @RequestMapping(value = "/product" ,method=RequestMethod.POST)
    public String save(@RequestBody Product product) {
        productService.saveData(product);
        return "Product saved successfully!";
    }

    @RequestMapping(value = "/product" ,method=RequestMethod.GET)
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }
}
