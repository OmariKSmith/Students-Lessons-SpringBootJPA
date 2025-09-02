# 🌐 Spring Web: Key Annotations

## 🔹 Controller Layer
- <span style="color:#FEE854;">@Controller</span> — Marks a class as a Spring MVC controller.
- <span style="color:#FEE854;">@RestController</span> — Combines `@Controller` and `@ResponseBody` for REST APIs.
- <span style="color:#FEE854;">@RequestMapping</span> — Maps HTTP requests to handler methods.
- <span style="color:#FEE854;">@GetMapping</span> — Shortcut for `@RequestMapping(method = RequestMethod.GET)`.
- <span style="color:#FEE854;">@PostMapping</span> — Shortcut for HTTP POST requests.
- <span style="color:#FEE854;">@PutMapping</span> — Shortcut for HTTP PUT requests.
- <span style="color:#FEE854;">@DeleteMapping</span> — Shortcut for HTTP DELETE requests.
- <span style="color:#FEE854;">@PatchMapping</span> — Shortcut for HTTP PATCH requests.

## 🔹 Parameter Binding
- <span style="color:#FEE854;">@RequestParam</span> — Binds query parameters to method arguments.
- <span style="color:#FEE854;">@PathVariable</span> — Binds URI template variables.
- <span style="color:#FEE854;">@RequestBody</span> — Maps the HTTP request body to a Java object.
- <span style="color:#FEE854;">@ResponseBody</span> — Serializes return values directly to the HTTP response.

## 🔹 Validation & Exception Handling
- <span style="color:#FEE854;">@Valid</span> — Triggers validation on method parameters.
- <span style="color:#FEE854;">@ExceptionHandler</span> — Handles exceptions thrown in controller methods.
- <span style="color:#FEE854;">@ControllerAdvice</span> — Global exception and model handler for controllers.

## 🔹 Cross-Cutting Concerns
- <span style="color:#FEE854;">@CrossOrigin</span> — Enables CORS for controller methods or classes.
- <span style="color:#FEE854;">@SessionAttributes</span> — Stores model attributes in session scope.
- <span style="color:#FEE854;">@ModelAttribute</span> — Binds method parameters or prepares model data.

