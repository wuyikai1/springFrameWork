package com.xzit.dao;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

public class BeanFacory {
    public static Object getBean(String fileName, String key) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchFieldException {
        File file = new File(fileName);
        SAXReader reader = new SAXReader();

        try {
            Document read = reader.read(file);
            Element rootElement = read.getRootElement();
            List<Element> beans = rootElement.elements("bean");
            for (Element bean : beans) {
                if(key.contentEquals(bean.attributeValue("id"))){
                    String clazz = bean.attributeValue("class");
                    Class<?> aClass = Class.forName(clazz);
                    Object o = aClass.getConstructor().newInstance();
                    List<Element> properties = bean.elements("property");
                    for (Element property : properties) {
                        String propertyName = property.attributeValue("name");
                        Field field = aClass.getDeclaredField(propertyName);
                        field.setAccessible(true);
                        field.set(o,property.attributeValue("value"));
                    }
                    return o;
                }
            }
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public static void main(String[] args) throws NoSuchFieldException, ClassNotFoundException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        Boy boy =(Boy) getBean("D:\\学习代码\\spring\\springFrameWoek\\day_01_spring_1\\src\\main\\resources\\bean.xml","boy");
        System.out.println(boy);
    }
}
