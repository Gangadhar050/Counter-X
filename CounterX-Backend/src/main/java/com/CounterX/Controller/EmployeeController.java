package com.CounterX.Controller;

public class EmployeeController {
   @Autowired
    private EmployeeRepository employeeRepository;


    // -------------------------------------------------------------
    // EMPLOYEES & STAFF API
    // -------------------------------------------------------------
    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @PostMapping("/employees")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        Employee saved = employeeRepository.save(employee);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/employees/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employeeDetails) {
        return employeeRepository.findById(id).map(emp -> {
            emp.setName(employeeDetails.getName());
            emp.setRole(employeeDetails.getRole());
            emp.setPhone(employeeDetails.getPhone());
            emp.setShift(employeeDetails.getShift());
            emp.setStatus(employeeDetails.getStatus());
            emp.setSalary(employeeDetails.getSalary());
            Employee saved = employeeRepository.save(emp);
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        return employeeRepository.findById(id).map(emp -> {
            employeeRepository.delete(emp);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
