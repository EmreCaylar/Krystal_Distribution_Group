package be.kdg.prog6.invoicing.adapters.in;

import be.kdg.prog6.invoicing.domain.Invoice;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/invoicing")
public class InvoicingController {
    private final Logger log = LoggerFactory.getLogger(this.getClass());

    public InvoicingController() {

    }

    @GetMapping("/hello")
    @PreAuthorize("hasAuthority('user')")
    public void sayHelloA(){
        System.out.println("Hello BoundedContext Invoicing!");
    }

}
