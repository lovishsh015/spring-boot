package com.venom.http_request_demo.mapper;

import com.venom.http_request_demo.model.User;
import com.venom.http_request_demo.dto.UserRequest;
import com.venom.http_request_demo.dto.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    User toUser(UserRequest request);

    UserResponse toResponse(User user);
}
