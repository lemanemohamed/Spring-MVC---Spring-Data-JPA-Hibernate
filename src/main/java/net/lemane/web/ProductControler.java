package net.lemane.web;

import net.lemane.entities.Product;
import net.lemane.entities.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.view.RedirectView;

import java.security.PrivateKey;
import java.util.List;

@Controller
public class ProductControler {

    private ProductRepository productRepository;

    public ProductControler(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    @GetMapping("/index")
    public String index(Model model){
        List<Product> products=productRepository.findAll();
        model.addAttribute("listProduit",products);
        return "products";
    }
    @GetMapping("/deleteproduct")
    public String delete(@RequestParam(name ="id") Long id){
        productRepository.deleteById(id);
        return "redirect:/index";
    }
}
