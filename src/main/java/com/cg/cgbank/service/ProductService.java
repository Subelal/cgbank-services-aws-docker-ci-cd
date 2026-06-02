package com.cg.cgbank.service;

import com.cg.cgbank.data.ProductData;
import com.cg.cgbank.model.Product;
import com.cg.cgbank.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductData productData;

    // Get Product By Name
    public List<Product> getProductByName(String productName) {
       return   productData.listOfProducts()
                .stream()
                .filter(product -> product.getName().equals(productName))
                .collect(Collectors.toList());
    }

    public Map<String, List<?>>  getRewardWith(Integer percent,String productA, String productB, Double discountPercent) {
        Map<String, List<?>> mapBased = new HashMap<>();
        mapBased.put("Percent Based ::"+percent, getStudentGreaterThan60Percentage(percent));
        System.out.println("=================================================================");
        System.out.println(get20PercentDiscount( discountPercent));
        System.out.println("=================================================================");
        mapBased.put("Discount Product ",getAandBwith20PercentDiscount(productA, productB, discountPercent));

        return mapBased;
    }

    public Map<String, List<?>> getStudentAndProduct(String productId, String studentId) {
        Map<String, List<?>> mapBased = new HashMap<>();
        List<Student> studentList = productData.getListOfStudent()
                .stream()
                .filter(stu -> stu.getId() == Integer.valueOf(studentId))
                .collect(Collectors.toList());

        List<Product> productList = productData.listOfProducts()
                .stream()
                .filter(product -> product.getId().equalsIgnoreCase(productId))
                .collect(Collectors.toList());
        mapBased.put("Student List::",studentList);
        mapBased.put("Product List::",productList);

        return mapBased;
    }

    public Map<String, List<?>> getAllStudentAndProduct() {
        Map<String, List<?>> mapBased = new HashMap<>();
        List<Product> products = productData.listOfProducts();
        List<Student> listOfStudent = productData.getListOfStudent();
        mapBased.put("List Of All Product:::",products);
        mapBased.put("List of All Student:::",listOfStudent);
        return mapBased;
    }
    private List<Student> getStudentGreaterThan60Percentage(Integer percent) {
      return   productData.getListOfStudent()
                .stream()
                .filter(student -> student.getPercentage()>percent)
                .collect(Collectors.toList());
    }
    // get the product wise price and the product A and D with 20% Discount

    private List<Product> get20PercentDiscount( Double discountPercent) {

        return productData.listOfProducts()
                .stream()
//                .filter(product -> product.getName().equalsIgnoreCase(productA) &&
//                        product.getName().equalsIgnoreCase(productB))
                // .filter(product-> product.getName().equalsIgnoreCase(productB))
                .map(product -> {
                    //   double discountPrice;
                    //  discountPrice = product.getPrice() - getDiscount(product.getPrice(), discountPercent);
                    product.setPrice(product.getPrice() - getDiscount(Double.valueOf(product.getPrice()), discountPercent));
                    return product;
                })
                .collect(Collectors.toList());
    }

    private List<Product> getAandBwith20PercentDiscount(String productA, String productB, Double discountPercent) {

        return productData.listOfProducts()
                .stream()
                .filter(product -> product.getName().equalsIgnoreCase(productA) ||
                        product.getName().equalsIgnoreCase(productB))
                // .filter(product-> product.getName().equalsIgnoreCase(productB))
                .map(product -> {
                    //   double discountPrice;
                    //  discountPrice = product.getPrice() - getDiscount(product.getPrice(), discountPercent);
                    product.setPrice(product.getPrice() - getDiscount(Double.valueOf(product.getPrice()), discountPercent));
                    return product;
                })
                .collect(Collectors.toList());
    }


    private Double getDiscount(Double price, Double percentage) {
        return (Double) ((percentage/100)*price);
    }

}
