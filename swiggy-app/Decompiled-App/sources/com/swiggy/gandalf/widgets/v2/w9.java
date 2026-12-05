package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HalfCardSectionInfo(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        HalfCardSectionInfo halfCardSectionInfo = (HalfCardSectionInfo) obj;
        if (!Intrinsics.e(halfCardSectionInfo.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, halfCardSectionInfo.getMessage());
        }
        if (!Intrinsics.e(halfCardSectionInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, halfCardSectionInfo.getImage_id());
        }
        if (!Intrinsics.e(halfCardSectionInfo.getTrailing_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, halfCardSectionInfo.getTrailing_icon());
        }
        protoWriter.writeBytes(halfCardSectionInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HalfCardSectionInfo halfCardSectionInfo = (HalfCardSectionInfo) obj;
        int iE = halfCardSectionInfo.unknownFields().e();
        if (!Intrinsics.e(halfCardSectionInfo.getMessage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, halfCardSectionInfo.getMessage());
        }
        if (!Intrinsics.e(halfCardSectionInfo.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, halfCardSectionInfo.getImage_id());
        }
        return !Intrinsics.e(halfCardSectionInfo.getTrailing_icon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, halfCardSectionInfo.getTrailing_icon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return HalfCardSectionInfo.a((HalfCardSectionInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HalfCardSectionInfo halfCardSectionInfo = (HalfCardSectionInfo) obj;
        reverseProtoWriter.writeBytes(halfCardSectionInfo.unknownFields());
        if (!Intrinsics.e(halfCardSectionInfo.getTrailing_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, halfCardSectionInfo.getTrailing_icon());
        }
        if (!Intrinsics.e(halfCardSectionInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, halfCardSectionInfo.getImage_id());
        }
        if (Intrinsics.e(halfCardSectionInfo.getMessage(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, halfCardSectionInfo.getMessage());
    }
}
