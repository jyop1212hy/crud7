package com.crud7;


import org.hibernate.sql.Update;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users")
    public ResponseEntity<ApiResponse<CreateUserResponse>> createUser(@RequestBody CreateUserRequest request) {
        ApiResponse apiResponse = new ApiResponse("성공", 200, userService.create(request));
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<FindUserResponse>> findUser(@PathVariable Long userId) {
        ApiResponse apiResponse = new ApiResponse("성공", 200, userService.find(userId));
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<FindUserPageResponse>>>findUserPage(@RequestParam(defaultValue = "0") int page,
                                                                               @RequestParam(defaultValue = "10") int size) {
        ApiResponse<Page<FindUserPageResponse>> apiResponse = new ApiResponse("성공", 200, userService.findUserPage(page,size));
        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UpdateUserPageResponse>> updateUser(@PathVariable Long userId,
                                                                          @RequestBody UpdateUserRequest request) {
        ApiResponse<UpdateUserPageResponse> apiResponse = new ApiResponse("성공", 200, userService.update(userId, request));
        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Void>>deleteUser(@PathVariable Long userId) {
        ApiResponse<Void> apiResponse = new ApiResponse("성공", 200, userService.delete(userId));
        return ResponseEntity.ok(null);
    }

}
