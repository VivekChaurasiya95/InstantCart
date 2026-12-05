package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SouchalayaMeta(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(OperationalHours.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SouchalayaMeta souchalayaMeta = (SouchalayaMeta) obj;
        OperationalHours.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, souchalayaMeta.getOperational_hours());
        protoWriter.writeBytes(souchalayaMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SouchalayaMeta souchalayaMeta = (SouchalayaMeta) obj;
        return OperationalHours.ADAPTER.asRepeated().encodedSizeWithTag(1, souchalayaMeta.getOperational_hours()) + souchalayaMeta.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new SouchalayaMeta(Internal.m256redactElements(((SouchalayaMeta) obj).getOperational_hours(), OperationalHours.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SouchalayaMeta souchalayaMeta = (SouchalayaMeta) obj;
        reverseProtoWriter.writeBytes(souchalayaMeta.unknownFields());
        OperationalHours.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, souchalayaMeta.getOperational_hours());
    }
}
