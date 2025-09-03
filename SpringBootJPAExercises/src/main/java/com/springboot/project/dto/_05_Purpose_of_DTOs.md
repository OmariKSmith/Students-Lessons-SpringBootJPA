# 📦 Spring Data JPA: DTOs (Data Transfer Objects)

## 🔹 Purpose of DTOs
- Decouple entity structure from API responses.
- Prevent overexposing internal fields (e.g. passwords, foreign keys).
- Enable custom projections and aggregation.
- Support validation and transformation logic.

## 🔹 Key Annotations

- <span style="color:#FEE854;">@JsonProperty</span> — Maps JSON fields to DTO fields.
- <span style="color:#FEE854;">@JsonIgnore</span> — Excludes fields from serialization.
- <span style="color:#FEE854;">@Valid</span> — Triggers validation on incoming DTOs.
- <span style="color:#FEE854;">@NotNull</span>, <span style="color:#FEE854;">@Size</span>, <span style="color:#FEE854;">@Email</span> — Bean validation annotations.

## 🔹 Typical Structure

```java
public class AccountDto {

  @NotNull
  @Size(min = 4, max = 20)
  private String username;

  @NotNull
  @Size(min = 8)
  private String password;

  @JsonProperty("email_address")
  @Email
  private String email;

  // Getters and setters
}
