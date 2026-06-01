package com.spring.gemini.service;

import com.spring.gemini.entity.Tutorial;
import jdk.dynalink.linker.support.TypeUtilities;

import java.util.List;

public interface ChatService {
     String chat(String query);
     public String chatTemplate();
}
