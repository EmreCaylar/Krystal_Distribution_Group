package be.kdg.prog6.invoicing.adapters.in;

import be.kdg.prog6.invoicing.domain.Invoice;
import be.kdg.prog6.invoicing.ports.in.CalculateDailyAmountUseCase;
import be.kdg.prog6.invoicing.ports.in.FetchInvoiceUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/invoicing")
public class InvoicingController {
    private final Logger log = LoggerFactory.getLogger(this.getClass());
    private final CalculateDailyAmountUseCase calculateDailyAmountUseCase;
    private final FetchInvoiceUseCase fetchInvoiceUseCase;
    public InvoicingController(CalculateDailyAmountUseCase calculateDailyAmountUseCase, FetchInvoiceUseCase fetchInvoiceUseCase) {

        this.calculateDailyAmountUseCase = calculateDailyAmountUseCase;
        this.fetchInvoiceUseCase = fetchInvoiceUseCase;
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


    @GetMapping("{sellerId}")
    public ResponseEntity<String> getTotal(@PathVariable String sellerId) {
        UUID shippingOrderUUID;
        try {
            shippingOrderUUID = UUID.fromString(sellerId); // Validate UUID format
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid seller ID format.");
        }
        Optional<Invoice> invoice = fetchInvoiceUseCase.fetchInvoiceBySellerId(shippingOrderUUID);
        return invoice.map(value -> ResponseEntity.status(HttpStatus.FOUND).body("Invoice " + value + " found with total: " + value.getTotal() + ".")).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Invoice fetched unsuccessfully, but something went wrong."));
    }
}
