
package kh.edu.istad.springrestapi.service;

import kh.edu.istad.springrestapi.dto.UserCreateRequest;
import kh.edu.istad.springrestapi.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    UserResponse create(UserCreateRequest userCreateRequest);

    List<UserResponse> getAll();

    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);

    UserResponse getById(UUID id);

    void delete(UUID id);
}