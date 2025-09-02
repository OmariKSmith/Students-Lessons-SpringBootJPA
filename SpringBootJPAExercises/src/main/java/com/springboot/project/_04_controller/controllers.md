# 🧭 Spring Data JPA: Controllers

## 🔹 Purpose of the Controller Layer
- Handles incoming HTTP requests.
- Delegates logic to service layer.
- Returns structured responses (JSON, XML, etc.).
- Acts as the entry point to the application.

## 🔹 Key Annotations

- <span style="color:#FEE854;">@RestController</span> — Combines <span style="color:#FEE854;">@Controller</span> and <span style="color:#FEE854;">@ResponseBody</span> for REST APIs.
- <span style="color:#FEE854;">@RequestMapping</span> — Maps HTTP paths to controller methods.
- <span style="color:#FEE854;">@GetMapping</span>, <span style="color:#FEE854;">@PostMapping</span>, <span style="color:#FEE854;">@PutMapping</span>, <span style="color:#FEE854;">@DeleteMapping</span> — Shortcut annotations for HTTP verbs.
- <span style="color:#FEE854;">@PathVariable</span> — Binds URI path segments to method parameters.
- <span style="color:#FEE854;">@RequestBody</span> — Binds request payload to Java objects.
- <span style="color:#FEE854;">@ResponseStatus</span> — Sets HTTP status codes explicitly.

## 🔹 Typical Structure

```java
@RestController
@RequestMapping("/api/accounts")
public class AccountController {

  private final AccountService accountService;

  @Autowired
  public AccountController(AccountService accountService) {
    this.accountService = accountService;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Account createAccount(@RequestBody AccountDto dto) {
    return accountService.createAccount(dto.getUsername(), dto.getPassword());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Account> getAccount(@PathVariable Long id) {
    return accountService.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @GetMapping
  public List<Account> getAllAccounts() {
    return accountService.findAll();
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteAccount(@PathVariable Long id) {
    accountService.deleteById(id);
  }
}
