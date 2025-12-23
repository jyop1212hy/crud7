package com.crud7;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public CreateUserResponse create(CreateUserRequest request) {

        User user = new User(request.getName(),
                request.getNickName(),
                request.getPassword(),
                request.getEmail(),
                request.getVip(),
                request.getStaff(),
                request.getPhoneNumber(),
                request.getPayment());

        User savedUser = userRepository.save(user);

        return CreateUserResponse.of(savedUser);
    }

    @Transactional
    public FindUserResponse find(Long userId) {

        if(userId == null) {throw new IllegalArgumentException("아이디가 없습니다.");}
        User user = userRepository.findByIdAndDeletedAtIsNull(userId);

        return FindUserResponse.of(user);
    }

    @Transactional
    public Page<FindUserPageResponse> findUserPage(int page, int size) {

        PageRequest pageRequest = PageRequest.of(page, size);

        Page<User> usersPage = userRepository.findByDeletedAtIsNull(pageRequest);
        if(usersPage == null) {throw new IllegalArgumentException("조회 할 데이터가 없습니다.");}

        return usersPage.map(user -> new FindUserPageResponse(
                user.getId(),
                user.getName(),
                user.getNickName(),
                user.getEmail(),
                user.getVip(),
                user.getStaff(),
                user.getPhoneNumber()
                )
        );
    }

    @Transactional
    public UpdateUserPageResponse update(Long userId, UpdateUserRequest request) {
        if(userId == null) {throw new IllegalArgumentException("아이디가 없습니다.");}
        User user = userRepository.findByIdAndDeletedAtIsNull(userId);

        user.update(
                request.getName(),
                request.getNickName(),
                request.getPassword(),
                request.getEmail(),
                request.getVip(),
                request.getStaff(),
                request.getPhoneNumber(),
                request.getPayment()
                );

        return UpdateUserPageResponse.of(user);
    }

    @Transactional
    public Void delete(Long userId) {

        if(userId == null) {throw new IllegalArgumentException("아이디가 없습니다.");}
        User user = userRepository.findByIdAndDeletedAtIsNull(userId);
        user.softDelete();
    }


}
