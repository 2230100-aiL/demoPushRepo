package com.example.finalpracticeausec1_2024;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;


public class AppendableObjectOutputstream extends ObjectOutputStream {
    public AppendableObjectOutputstream(OutputStream out) throws IOException{
        super(out);

    }

    @Override
    protected void writeStreamHeader(){

    }
}
