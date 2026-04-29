package com.microgpt.messenger.device;
import com.microgpt.messenger.security.AuthSupport;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/devices") public class DeviceController {
 private final DeviceRepo repo; private final AuthSupport auth; public DeviceController(DeviceRepo repo,AuthSupport auth){this.repo=repo;this.auth=auth;}
 @PostMapping public Map<String,Object> register(@RequestHeader("Authorization") String h,@RequestBody Map<String,String> b){var u=auth.current(h); Device d=new Device(); d.user=u; d.deviceId=b.get("deviceId"); d.identityKey=b.get("identityKey"); d.signedPreKey=b.get("signedPreKey"); d.oneTimePreKey=b.get("oneTimePreKey"); repo.save(d); return Map.of("id",d.id);}
 @GetMapping("/{userId}") public List<Device> list(@PathVariable Long userId){ return repo.findByUserId(userId);}
}
