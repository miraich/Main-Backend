package com.andrey.mainbackend.mapper;

import com.andrey.mainbackend.config.MapstructConfig;
import com.andrey.mainbackend.dto.auth.AccessTokenRs;
import com.andrey.mainbackend.dto.auth.SignInRs;
import com.andrey.mainbackend.dto.auth.SignUpRs;
import com.andrey.mainbackend.model.AccessToken;
import com.andrey.mainbackend.model.UserPrincipal;
import org.mapstruct.Mapper;

@Mapper(config = MapstructConfig.class)
public interface AuthMapper {
    SignUpRs mapToSignUpRs(UserPrincipal user, String accessToken);

    SignInRs mapToSignInRs(UserPrincipal user, String accessToken);

    AccessTokenRs map(AccessToken accessToken);
}
