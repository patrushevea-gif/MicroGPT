package com.microgpt.messenger.chat;
import com.microgpt.messenger.security.AuthSupport;import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/api/chats") public class ChatController {
 private final ChatRepo repo; private final AuthSupport auth; public ChatController(ChatRepo repo,AuthSupport auth){this.repo=repo;this.auth=auth;}
 @PostMapping("/direct") public DirectChat create(@RequestHeader("Authorization") String h,@RequestBody Map<String,Long> b){var me=auth.current(h); Long other=b.get("otherUserId"); return repo.findByUserAAndUserB(me.id,other).orElseGet(()->{DirectChat c=new DirectChat(); c.userA=me.id; c.userB=other; return repo.save(c);});}
}
