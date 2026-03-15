package com.Aws.LambdaDeploy.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

import com.Aws.LambdaDeploy.Dto.UserRequest;
import com.Aws.LambdaDeploy.Dto.UserResponse;
import com.Aws.LambdaDeploy.Entity.User;
import com.Aws.LambdaDeploy.Entity.UserStatus;

@Mapper(componentModel = "spring")
public interface UserMapper {
	
	
	
	
	@Mapping(source = "status" , target = "status", qualifiedByName = "statusToString")
	UserResponse toResponse(User user);
	
	@Mapping(target = "id" , ignore = true)
	@Mapping(target = "createdAt" , ignore = true)
	@Mapping(target = "updatedAt" , ignore = true)
	@Mapping(target = "status" , constant = "ACTIVE")
	User toEntity(UserRequest userRequest);
	
	
	
	@Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "status", ignore = true)
    void updateEntityFromRequest(UserRequest request, @MappingTarget User user);
	
	@Named("statusToString")
    default String statusToString(UserStatus status) {
        return status != null ? status.name() : null;
    }
	
	

}
