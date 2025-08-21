package com.example.testapiserver.room.repository;

import com.example.testapiserver.room.model.Room;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRedisRepository extends CrudRepository<Room,String> {
}
