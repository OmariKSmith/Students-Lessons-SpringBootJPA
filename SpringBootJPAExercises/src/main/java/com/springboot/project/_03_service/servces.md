# ⚙️ Spring Data JPA: Services in JPA

## 🔹 Purpose of the Service Layer
- Encapsulates business logic.
- Acts as a bridge between controllers and repositories.
- Ensures transactional integrity and modular separation of concerns.

## 🔹 Key Annotations

- <span style="color:#FEE854;">@Service</span> — Marks the class as a Spring-managed service component.
- <span style="color:#FEE854;">@Transactional</span> — Ensures atomic operations across repository calls.
- <span style="color:#FEE854;">@Autowired</span> — Injects repository dependencies into the service.

## 🔹 Typical Structure

```java
@Service
public class AccountService {

  private final AccountRepository accountRepository;

  public AccountService(AccountRepository accountRepository) {
    this.accountRepository = accountRepository;
  }

  @Transactional
  public Account createAccount(String username, String password) {
    Account account = new Account();
    account.setUsername(username);
    account.setPassword(password);
    return accountRepository.save(account);
  }

  public Optional<Account> findById(Long id) {
    return accountRepository.findById(id);
  }

  public List<Account> findAll() {
    return accountRepository.findAll();
  }

  @Transactional
  public void deleteById(Long id) {
    accountRepository.deleteById(id);
  }
}
