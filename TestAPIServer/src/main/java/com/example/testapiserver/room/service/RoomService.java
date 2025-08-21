package com.example.testapiserver.room.service;

import com.example.testapiserver.room.model.Room;
import com.example.testapiserver.room.param.RoomAddParam;
import com.example.testapiserver.room.repository.RoomRedisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRedisRepository roomRedisRepository;

    public List<Room> getRooms(){
        Iterable<Room> iterable = roomRedisRepository.findAll();
        List<Room> rooms = new ArrayList<>();
        iterable.forEach(rooms::add); // Iterable -> List
        return rooms;
    }

    public void addRoom(RoomAddParam roomAddParam) {
        roomRedisRepository.save(Room.builder()
                        .id(roomAddParam.getRoomId())
                        .roomName(roomAddParam.getRoomName())
                        .masterId(roomAddParam.getMasterId())
                .build());
    }
}
