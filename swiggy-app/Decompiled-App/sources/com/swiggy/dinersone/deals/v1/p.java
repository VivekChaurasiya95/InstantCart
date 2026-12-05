package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NoCostEmiInfo(zBooleanValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NoCostEmiInfo noCostEmiInfo = (NoCostEmiInfo) obj;
        if (noCostEmiInfo.getIs_eligible()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(noCostEmiInfo.getIs_eligible()));
        }
        if (!Intrinsics.e(noCostEmiInfo.getProvider(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, noCostEmiInfo.getProvider());
        }
        protoWriter.writeBytes(noCostEmiInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NoCostEmiInfo noCostEmiInfo = (NoCostEmiInfo) obj;
        int iE = noCostEmiInfo.unknownFields().e();
        if (noCostEmiInfo.getIs_eligible()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(noCostEmiInfo.getIs_eligible()));
        }
        return !Intrinsics.e(noCostEmiInfo.getProvider(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, noCostEmiInfo.getProvider()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return NoCostEmiInfo.a((NoCostEmiInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NoCostEmiInfo noCostEmiInfo = (NoCostEmiInfo) obj;
        reverseProtoWriter.writeBytes(noCostEmiInfo.unknownFields());
        if (!Intrinsics.e(noCostEmiInfo.getProvider(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, noCostEmiInfo.getProvider());
        }
        if (noCostEmiInfo.getIs_eligible()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(noCostEmiInfo.getIs_eligible()));
        }
    }
}
