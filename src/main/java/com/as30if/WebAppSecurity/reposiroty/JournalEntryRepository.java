package com.as30if.WebAppSecurity.reposiroty;

import com.as30if.WebAppSecurity.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> {
}
