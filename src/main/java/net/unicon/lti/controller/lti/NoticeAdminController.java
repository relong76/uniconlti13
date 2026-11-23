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
import net.unicon.lti.model.ContextCopyNotice;
import net.unicon.lti.repository.ContextCopyNoticeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Lists the course copy notices received, newest first. Under /config, so it takes the admin login.
 */
@RestController
@RequestMapping("/config/notices")
@RequiredArgsConstructor
public class NoticeAdminController {

    private final ContextCopyNoticeRepository contextCopyNoticeRepository;

    @GetMapping(value = "/context-copy", produces = MediaType.APPLICATION_JSON_VALUE)
    public Page<ContextCopyNotice> contextCopyNotices(@RequestParam(defaultValue = "0") Integer page, @RequestParam(defaultValue = "20") Integer size) {
        return contextCopyNoticeRepository.findAll(PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "contextCopyNoticeId")));
    }

}
