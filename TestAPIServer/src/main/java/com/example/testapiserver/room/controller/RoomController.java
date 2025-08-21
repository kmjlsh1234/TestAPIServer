package com.example.testapiserver.room.controller;

import com.example.testapiserver.room.param.RoomAddParam;
import com.example.testapiserver.room.service.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @GetMapping("/v1/room/list")
    public ResponseEntity<?> getRooms() {
        return ResponseEntity.ok(roomService.getRooms());
    }

    @PostMapping("/v1/room")
    public ResponseEntity<?> addRoom(@RequestBody RoomAddParam roomAddParam) {
        roomService.addRoom(roomAddParam);
        return ResponseEntity.ok().build();
    }
}
