package com.fincore.fincore;
import java.math.BigDecimal;
import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
 private final JdbcTemplate jdbc;
 public TransactionController(JdbcTemplate jdbc) { this.jdbc=jdbc; }
 public record TransactionInput(String title, BigDecimal amount, String category, String type) {}
 @GetMapping public List<Map<String,Object>> list() {
  return jdbc.query("SELECT * FROM transactions ORDER BY id DESC", (r,n)->Map.of("id",r.getLong("id"),"title",r.getString("title"),"amount",r.getBigDecimal("amount"),"category",r.getString("category"),"type",r.getString("type"),"created_at",r.getTimestamp("created_at").toString()));
 }
 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 public Map<String,String> add(@RequestBody TransactionInput t) {
  if(t.title()==null || t.title().isBlank() || t.title().length()>150 || t.category()==null || t.category().isBlank() || t.category().length()>50 || t.amount()==null || t.amount().signum()<=0 || t.amount().scale()>2 || t.amount().compareTo(new BigDecimal("999999999999.99"))>0 || !("income".equals(t.type()) || "expense".equals(t.type()))) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid transaction details");
  jdbc.update("INSERT INTO transactions(title,amount,category,type) VALUES(?,?,?,?)",t.title().trim(),t.amount(),t.category().trim(),t.type());
  return Map.of("message","Transaction added");
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
 public void delete(@PathVariable long id) { if(jdbc.update("DELETE FROM transactions WHERE id=?",id)==0) throw new ResponseStatusException(HttpStatus.NOT_FOUND); }
 @GetMapping("/summary") public Map<String,Object> summary() {
  BigDecimal income=jdbc.queryForObject("SELECT COALESCE(SUM(amount),0) FROM transactions WHERE type='income'",BigDecimal.class);
  BigDecimal expenses=jdbc.queryForObject("SELECT COALESCE(SUM(amount),0) FROM transactions WHERE type='expense'",BigDecimal.class);
  return Map.of("income",income,"expenses",expenses,"balance",income.subtract(expenses));
 }
}
