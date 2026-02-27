package be.uantwerpen.fti.distsyslab2;

import org.springframework.web.bind.annotation.*;

@RestController
// @RequestMapping("/api/bank") Tells Spring that any web request (from a browser, Postman,
// or a client app) that starts with /api/bank should be handled by this specific controller
@RequestMapping("/api/bank")
public class BankController {
    private BankAccount account = new BankAccount(100.0);

    @GetMapping("/balance")
    public double getBalance() { return account.getBalance(); }

    @PostMapping("/deposit/{amount}")
    public String deposit(@PathVariable double amount) {
        account.deposit(amount);
        return "Added €" + amount + ". New balance: €" + account.getBalance();
    }

    @PostMapping("/withdraw/{amount}")
    public String withdraw(@PathVariable double amount) {
        try {
            account.withdraw(amount);
            return "Removed €" + amount + ". New balance: €" + account.getBalance();
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }
}
