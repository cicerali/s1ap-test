package com.c2rl;

import generated.s1ap.S1AP_PDU;
import tr.com.cicerali.aper.BitStreamReader;

import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamWriter;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Paths;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        byte[] expected = Files.readAllBytes(Paths.get("src/main/resources/S1SetupRequest.bin"));
        S1AP_PDU decodedPDU = S1AP_PDU.decodeAPER(new BitStreamReader(expected));

        StringWriter xerWriter = new StringWriter();
        XMLStreamWriter xmlWriter = XMLOutputFactory.newInstance().createXMLStreamWriter(xerWriter);
        decodedPDU.encodeXER(xmlWriter);

        System.out.println("\nEncoded XER (S1AP-PDU):\n" + XMLHelper.prettyPrintXML(xerWriter.toString()));
    }
}