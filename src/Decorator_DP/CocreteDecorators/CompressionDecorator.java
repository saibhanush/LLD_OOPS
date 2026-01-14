package Decorator_DP.CocreteDecorators;

import Decorator_DP.Interfaces.Database;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CompressionDecorator implements Database {
    private Database database;



    @Override
    public String read() {
        String value = database.read();
        return decompress(value);
    }
    private String decompress(String value) {
        return value+"-Decompressed";
    }

    @Override
    public void write(String value) {
        String compressed = compress(value);
        database.write(compressed);
    }
    private String compress(String value) {
        return "Compressed";
    }
}
