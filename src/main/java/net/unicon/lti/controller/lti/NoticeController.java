/**
 * Copyright 2026 Unicon (R)
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.unicon.lti.controller.lti;

import lombok.RequiredArgsConstructor;
import net.unicon.lti.model.NoticeResult;
import net.unicon.lti.service.lti.NoticeService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The notice handler platforms send LTI Platform Notification Service notices to. It has to be
 * public: the platform doesn't authenticate, and each notice is a JWT signed with the platform's
 * keys instead, which NoticeService checks.
 */
@RestController
@RequestMapping("/notices")
@RequiredArgsConstructor
public class NoticeController {

    private final NoticeService noticeService;

    // the platform posts a batch: {"notices": [{"jwt": "..."}, ...]}
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Map<String, List<NoticeResult>>> receive(@RequestBody Map<String, Object> body) {
        if (!(body.get("notices") instanceof List<?> notices)) {
            return ResponseEntity.badRequest().build();
        }

        List<NoticeResult> results = notices.stream()
            .map(notice -> notice instanceof Map<?, ?> map ? Objects.toString(map.get("jwt"), null) : null)
            .map(noticeService::processNotice)
            .toList();

        return ResponseEntity.ok(Map.of("notices", results));
    }

}
