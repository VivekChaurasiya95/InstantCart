package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xa extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SectionInfo(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        SectionInfo sectionInfo = (SectionInfo) obj;
        if (!Intrinsics.e(sectionInfo.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, sectionInfo.getMessage());
        }
        if (!Intrinsics.e(sectionInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, sectionInfo.getImage_id());
        }
        protoWriter.writeBytes(sectionInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SectionInfo sectionInfo = (SectionInfo) obj;
        int iE = sectionInfo.unknownFields().e();
        if (!Intrinsics.e(sectionInfo.getMessage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, sectionInfo.getMessage());
        }
        return !Intrinsics.e(sectionInfo.getImage_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, sectionInfo.getImage_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SectionInfo.a((SectionInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SectionInfo sectionInfo = (SectionInfo) obj;
        reverseProtoWriter.writeBytes(sectionInfo.unknownFields());
        if (!Intrinsics.e(sectionInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, sectionInfo.getImage_id());
        }
        if (Intrinsics.e(sectionInfo.getMessage(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, sectionInfo.getMessage());
    }
}
