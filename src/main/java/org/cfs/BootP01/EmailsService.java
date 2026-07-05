package org.cfs.BootP01;

import org.springframework.stereotype.Service;

@Service
public class EmailsService implements MessageService {
    @Override
    public String getMessage() {
        return "Email: you have got a new message";
    }
}
