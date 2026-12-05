package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MobileNumberInput(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MobileNumberInput mobileNumberInput = (MobileNumberInput) obj;
        if (!Intrinsics.e(mobileNumberInput.getLabel(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, mobileNumberInput.getLabel());
        }
        if (!Intrinsics.e(mobileNumberInput.getPlaceholder(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, mobileNumberInput.getPlaceholder());
        }
        protoWriter.writeBytes(mobileNumberInput.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MobileNumberInput mobileNumberInput = (MobileNumberInput) obj;
        int iE = mobileNumberInput.unknownFields().e();
        if (!Intrinsics.e(mobileNumberInput.getLabel(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, mobileNumberInput.getLabel());
        }
        return !Intrinsics.e(mobileNumberInput.getPlaceholder(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, mobileNumberInput.getPlaceholder()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return MobileNumberInput.a((MobileNumberInput) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MobileNumberInput mobileNumberInput = (MobileNumberInput) obj;
        reverseProtoWriter.writeBytes(mobileNumberInput.unknownFields());
        if (!Intrinsics.e(mobileNumberInput.getPlaceholder(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, mobileNumberInput.getPlaceholder());
        }
        if (Intrinsics.e(mobileNumberInput.getLabel(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, mobileNumberInput.getLabel());
    }
}
