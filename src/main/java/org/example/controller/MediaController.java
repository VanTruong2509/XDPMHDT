package org.example.controller;

import org.example.factory.ContentFactory;
import org.example.factory.FactoryProducer;
import org.example.model.MediaProgram;

public class MediaController {
    public void createMediaProgram(String type) {
        ContentFactory factory = FactoryProducer.getFactory("media");
        MediaProgram program = (MediaProgram) factory.createContent(type);
        System.out.println("Tạo chương trình truyền thông: " + program);
    }
}
