package com.c2rl;

import generated.s1ap.*;
import tr.com.cicerali.aper.BitStreamReader;
import tr.com.cicerali.aper.BitStreamWriter;
import tr.com.cicerali.aper.BitString;

import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamWriter;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        decodeS1AP();
        encodeS1AP();
    }

    private static void encodeS1AP() throws Exception {
        S1AP_PDU s1APPDU = new S1AP_PDU();
        InitiatingMessage initiatingMessage = new InitiatingMessage();
        ProcedureCode procedureCode = new ProcedureCode();
        procedureCode.setValue(17L);
        initiatingMessage.setProcedureCode(procedureCode);
        Criticality criticality = new Criticality();
        criticality.setValue(Criticality.Value.reject);
        initiatingMessage.setCriticality(criticality);

        S1SetupRequest s1SetupRequest = new S1SetupRequest();
        ProtocolIE_Container protocolIEContainer = new ProtocolIE_Container();

        List<ProtocolIE_Field> items = new ArrayList<>();

        ProtocolIE_Field protocolIEField = new ProtocolIE_Field();
        ProtocolIE_ID protocolIEID = new ProtocolIE_ID();
        protocolIEID.setValue(59L);
        protocolIEField.setId(protocolIEID);
        criticality = new Criticality();
        criticality.setValue(Criticality.Value.reject);
        protocolIEField.setCriticality(criticality);

        Global_ENB_ID globalENBID = new Global_ENB_ID();
        PLMNidentity pLMNidentity = new PLMNidentity();
        pLMNidentity.setValue("00F110");
        globalENBID.setPLMNidentity(pLMNidentity);
        ENB_ID eNBID = new ENB_ID();
        BitSet bs = BitSet.valueOf(new long[]{0b00000111000010000000L});
        BitString bitString = new BitString(bs, 20);
        eNBID.setMacroENB_ID(bitString);
        globalENBID.setENB_ID(eNBID);

        protocolIEField.setValue(globalENBID);
        items.add(protocolIEField);

        protocolIEField = new ProtocolIE_Field();
        protocolIEID = new ProtocolIE_ID();
        protocolIEID.setValue(60L);
        protocolIEField.setId(protocolIEID);
        criticality = new Criticality();
        criticality.setValue(Criticality.Value.ignore);
        protocolIEField.setCriticality(criticality);

        ENBname enBname = new ENBname();
        enBname.setValue("aric-eNB");

        protocolIEField.setValue(enBname);
        items.add(protocolIEField);

        protocolIEField = new ProtocolIE_Field();
        protocolIEID = new ProtocolIE_ID();
        protocolIEID.setValue(64L);
        protocolIEField.setId(protocolIEID);
        criticality = new Criticality();
        criticality.setValue(Criticality.Value.reject);
        protocolIEField.setCriticality(criticality);

        SupportedTAs supportedTAs = new SupportedTAs();
        SupportedTAs_Item supportedTAsItem = new SupportedTAs_Item();
        TAC tAC = new TAC();
        tAC.setValue("000C");
        supportedTAsItem.setTAC(tAC);
        BPLMNs broadcastPLMNs = new BPLMNs();
        PLMNidentity plmNidentity = new PLMNidentity();
        plmNidentity.setValue("00F110");
        broadcastPLMNs.setItems(List.of(plmNidentity));
        supportedTAsItem.setBroadcastPLMNs(broadcastPLMNs);
        supportedTAs.getItems().add(supportedTAsItem);

        supportedTAsItem = new SupportedTAs_Item();
        tAC = new TAC();
        tAC.setValue("000B");
        supportedTAsItem.setTAC(tAC);
        broadcastPLMNs = new BPLMNs();
        broadcastPLMNs.setItems(List.of(plmNidentity));
        supportedTAsItem.setBroadcastPLMNs(broadcastPLMNs);
        supportedTAs.getItems().add(supportedTAsItem);

        supportedTAsItem = new SupportedTAs_Item();
        tAC = new TAC();
        tAC.setValue("000A");
        supportedTAsItem.setTAC(tAC);
        broadcastPLMNs = new BPLMNs();
        broadcastPLMNs.setItems(List.of(plmNidentity));
        supportedTAsItem.setBroadcastPLMNs(broadcastPLMNs);
        supportedTAs.getItems().add(supportedTAsItem);

        supportedTAsItem = new SupportedTAs_Item();
        tAC = new TAC();
        tAC.setValue("0009");
        supportedTAsItem.setTAC(tAC);
        broadcastPLMNs = new BPLMNs();
        broadcastPLMNs.setItems(List.of(plmNidentity));
        supportedTAsItem.setBroadcastPLMNs(broadcastPLMNs);
        supportedTAs.getItems().add(supportedTAsItem);

        protocolIEField.setValue(supportedTAs);
        items.add(protocolIEField);


        protocolIEField = new ProtocolIE_Field();
        protocolIEID = new ProtocolIE_ID();
        protocolIEID.setValue(137L);
        protocolIEField.setId(protocolIEID);
        criticality = new Criticality();
        criticality.setValue(Criticality.Value.reject);
        protocolIEField.setCriticality(criticality);

        PagingDRX pagingDRX = new PagingDRX();
        pagingDRX.setValue(PagingDRX.Value.v32);

        protocolIEField.setValue(pagingDRX);
        items.add(protocolIEField);

        protocolIEContainer.setItems(items);
        s1SetupRequest.setProtocolIEs(protocolIEContainer);
        initiatingMessage.setValue(s1SetupRequest);
        s1APPDU.setInitiatingMessage(initiatingMessage);

        // XER
        StringWriter xerWriter = new StringWriter();
        XMLStreamWriter xmlWriter = XMLOutputFactory.newInstance().createXMLStreamWriter(xerWriter);
        s1APPDU.encodeXER(xmlWriter);
        xmlWriter.flush();
        String xerOutput = xerWriter.toString();
        System.out.println("\nEncoded XER (S1AP-PDU):\n" + XMLHelper.prettyPrintXML(xerOutput));

        BitStreamWriter bitStreamWriter = new BitStreamWriter();
        s1APPDU.encodeAPER(bitStreamWriter);
        byte[] bytes = bitStreamWriter.toByteArray();
    }

    private static void decodeS1AP() throws Exception {
        byte[] expected = Files.readAllBytes(Paths.get("src/main/resources/S1SetupRequest.bin"));
        S1AP_PDU decodedPDU = S1AP_PDU.decodeAPER(new BitStreamReader(expected));

        StringWriter xerWriter = new StringWriter();
        XMLStreamWriter xmlWriter = XMLOutputFactory.newInstance().createXMLStreamWriter(xerWriter);
        decodedPDU.encodeXER(xmlWriter);

        System.out.println("\nEncoded XER (S1AP-PDU):\n" + XMLHelper.prettyPrintXML(xerWriter.toString()));
    }
}