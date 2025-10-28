package com.andrey.mainbackend.mapper;

import com.andrey.mainbackend.config.MapstructConfig;
import com.andrey.mainbackend.dto.auth.SignInRq;
import com.andrey.mainbackend.dto.auth.SignUpRq;
import com.andrey.mainbackend.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapstructConfig.class)
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    User map(SignUpRq signUpRq);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    User map(SignInRq signUpRq);
}
