package vn.iostar.springsecurity.web;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    // dữ liệu mẫu
    private final List<Map<String, String>> customers = List.of(
            Map.of("id", "001", "name", "Nguyễn Hữu Trung",
                    "phoneNumber", "0908617108", "email", "trunghspkt@gmail.com"),
            Map.of("id", "002", "name", "Hữu Trung",
                    "phoneNumber", "", "email", "trunghuu@gmail.com")
    );

    @GetMapping("/all")
    public List<Map<String, String>> getAll() {
        return customers;
    }

    @GetMapping("/{id}")
    public Map<String, String> getOne(@PathVariable String id) {
        return customers.stream()
                .filter(c -> c.get("id").equals(id))
                .findFirst()
                .orElse(Map.of("error", "Customer not found"));
    }
}
