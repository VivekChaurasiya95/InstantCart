package com.swiggy.platform.shared.marketplace.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BusinessLine(strDecode, arrayList, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BusinessLine businessLine = (BusinessLine) obj;
        if (!Intrinsics.e(businessLine.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, businessLine.getId());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, businessLine.getActive_market_place_ids());
        if (!Intrinsics.e(businessLine.getDescription(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 3, businessLine.getDescription());
        }
        protoWriter.writeBytes(businessLine.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BusinessLine businessLine = (BusinessLine) obj;
        int iE = businessLine.unknownFields().e();
        if (!Intrinsics.e(businessLine.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, businessLine.getId());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(2, businessLine.getActive_market_place_ids()) + iE;
        return !Intrinsics.e(businessLine.getDescription(), "") ? protoAdapter.encodedSizeWithTag(3, businessLine.getDescription()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return BusinessLine.a((BusinessLine) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BusinessLine businessLine = (BusinessLine) obj;
        reverseProtoWriter.writeBytes(businessLine.unknownFields());
        if (!Intrinsics.e(businessLine.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, businessLine.getDescription());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, businessLine.getActive_market_place_ids());
        if (Intrinsics.e(businessLine.getId(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, businessLine.getId());
    }
}
