package be.kdg.prog6.invoicing.adapters.in;

import be.kdg.prog6.invoicing.domain.Invoice;
import be.kdg.prog6.invoicing.ports.in.CalculateDailyAmountUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/invoicing")
public class InvoicingController {
    private final Logger log = LoggerFactory.getLogger(this.getClass());
    private final CalculateDailyAmountUseCase calculateDailyAmountUseCase;
    public InvoicingController(CalculateDailyAmountUseCase calculateDailyAmountUseCase) {

        this.calculateDailyAmountUseCase = calculateDailyAmountUseCase;
    }

    @GetMapping("/hello")
    @PreAuthorize("hasAuthority('user')")
    public void sayHelloA(){
        System.out.println("Hello BoundedContext Invoicing!");
    }

    @GetMapping("/calculate")
    public ResponseEntity<String> calculate(){
        calculateDailyAmountUseCase.calculateDailyAmount();
        return ResponseEntity.ok("Daily amount calculated successfully.");
    }
}
