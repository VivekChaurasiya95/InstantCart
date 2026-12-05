package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Eatlists(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Eatlist.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Eatlists eatlists = (Eatlists) obj;
        Eatlist.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, eatlists.getEatlists());
        protoWriter.writeBytes(eatlists.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Eatlists eatlists = (Eatlists) obj;
        return Eatlist.ADAPTER.asRepeated().encodedSizeWithTag(1, eatlists.getEatlists()) + eatlists.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new Eatlists(Internal.m256redactElements(((Eatlists) obj).getEatlists(), Eatlist.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Eatlists eatlists = (Eatlists) obj;
        reverseProtoWriter.writeBytes(eatlists.unknownFields());
        Eatlist.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, eatlists.getEatlists());
    }
}
