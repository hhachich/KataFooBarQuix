package fr.open.KataFooBarQuix.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;
@SpringBootTest
public class TransformationServiceTests {
    @Autowired
    private TransformationService transformationService;

    @Test
    public void testTransformBy1() {
        assertEquals("1", transformationService.transform(1));
    }
    @Test
    public void testTransformBy3() {
        assertEquals("FOOFOO", transformationService.transform(3));
    }
    @Test
    public void testTransformBy5() {
        assertEquals("BARBAR", transformationService.transform(5));
    }
    @Test
    public void testTransformBy7() {
        assertEquals("QUIX", transformationService.transform(7));
    }
    @Test
    public void testTransformBy9() {
        assertEquals("FOO", transformationService.transform(9));
    }
    @Test
    public void testTransformBy51() {
        assertEquals("FOOBAR", transformationService.transform(51));
    }
    @Test
    public void testTransformBy53() {
        assertEquals("BARFOO", transformationService.transform(53));
    }
    @Test
    public void testTransformBy33() {
        assertEquals("FOOFOOFOO", transformationService.transform(33));
    }
    @Test
    public void testTransformBy15() {
        assertEquals("FOOBARBAR", transformationService.transform(15));
    }

}
