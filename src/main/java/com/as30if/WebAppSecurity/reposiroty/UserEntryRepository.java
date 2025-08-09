package com.as30if.WebAppSecurity.reposiroty;

import com.as30if.WebAppSecurity.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserEntryRepository extends MongoRepository<User, ObjectId> {
    User findByUserName(String userName);

    void deleteByUserName(String name);
}
