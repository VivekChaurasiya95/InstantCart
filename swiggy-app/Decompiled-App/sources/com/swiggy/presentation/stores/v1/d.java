package com.swiggy.presentation.stores.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StoreDocument(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StoreDocument storeDocument = (StoreDocument) obj;
        if (!Intrinsics.e(storeDocument.getFssai_license_number(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, storeDocument.getFssai_license_number());
        }
        if (!Intrinsics.e(storeDocument.getDrug_license_number(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, storeDocument.getDrug_license_number());
        }
        if (!Intrinsics.e(storeDocument.getGstin(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, storeDocument.getGstin());
        }
        protoWriter.writeBytes(storeDocument.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StoreDocument storeDocument = (StoreDocument) obj;
        int iE = storeDocument.unknownFields().e();
        if (!Intrinsics.e(storeDocument.getFssai_license_number(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, storeDocument.getFssai_license_number());
        }
        if (!Intrinsics.e(storeDocument.getDrug_license_number(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, storeDocument.getDrug_license_number());
        }
        return !Intrinsics.e(storeDocument.getGstin(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, storeDocument.getGstin()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return StoreDocument.a((StoreDocument) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StoreDocument storeDocument = (StoreDocument) obj;
        reverseProtoWriter.writeBytes(storeDocument.unknownFields());
        if (!Intrinsics.e(storeDocument.getGstin(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, storeDocument.getGstin());
        }
        if (!Intrinsics.e(storeDocument.getDrug_license_number(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, storeDocument.getDrug_license_number());
        }
        if (Intrinsics.e(storeDocument.getFssai_license_number(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, storeDocument.getFssai_license_number());
    }
}
