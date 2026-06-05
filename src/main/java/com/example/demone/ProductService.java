package com.example.demone;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
@Service
public class ProductService {
 @Autowired
 ProductRepo repo;
 public List<Product> showData()
 {
 return repo.findAll();
 }
 public Product saveMyData(Product p)
 {
 return repo.save(p);
 }
}