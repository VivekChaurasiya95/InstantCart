package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        GeneralPurposeInfo generalPurposeInfoDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GeneralPurposeOuterInfo(strDecode, strDecode3, strDecode2, generalPurposeInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                generalPurposeInfoDecode = GeneralPurposeInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GeneralPurposeOuterInfo generalPurposeOuterInfo = (GeneralPurposeOuterInfo) obj;
        if (!Intrinsics.e(generalPurposeOuterInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, generalPurposeOuterInfo.getText());
        }
        if (!Intrinsics.e(generalPurposeOuterInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, generalPurposeOuterInfo.getImage_id());
        }
        if (!Intrinsics.e(generalPurposeOuterInfo.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, generalPurposeOuterInfo.getFont_color());
        }
        if (generalPurposeOuterInfo.getCta() != null) {
            GeneralPurposeInfo.ADAPTER.encodeWithTag(protoWriter, 4, generalPurposeOuterInfo.getCta());
        }
        protoWriter.writeBytes(generalPurposeOuterInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GeneralPurposeOuterInfo generalPurposeOuterInfo = (GeneralPurposeOuterInfo) obj;
        int iE = generalPurposeOuterInfo.unknownFields().e();
        if (!Intrinsics.e(generalPurposeOuterInfo.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, generalPurposeOuterInfo.getText());
        }
        if (!Intrinsics.e(generalPurposeOuterInfo.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, generalPurposeOuterInfo.getImage_id());
        }
        if (!Intrinsics.e(generalPurposeOuterInfo.getFont_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, generalPurposeOuterInfo.getFont_color());
        }
        return generalPurposeOuterInfo.getCta() != null ? GeneralPurposeInfo.ADAPTER.encodedSizeWithTag(4, generalPurposeOuterInfo.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GeneralPurposeOuterInfo generalPurposeOuterInfo = (GeneralPurposeOuterInfo) obj;
        GeneralPurposeInfo cta = generalPurposeOuterInfo.getCta();
        return GeneralPurposeOuterInfo.a(generalPurposeOuterInfo, cta != null ? GeneralPurposeInfo.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GeneralPurposeOuterInfo generalPurposeOuterInfo = (GeneralPurposeOuterInfo) obj;
        reverseProtoWriter.writeBytes(generalPurposeOuterInfo.unknownFields());
        if (generalPurposeOuterInfo.getCta() != null) {
            GeneralPurposeInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, generalPurposeOuterInfo.getCta());
        }
        if (!Intrinsics.e(generalPurposeOuterInfo.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, generalPurposeOuterInfo.getFont_color());
        }
        if (!Intrinsics.e(generalPurposeOuterInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, generalPurposeOuterInfo.getImage_id());
        }
        if (Intrinsics.e(generalPurposeOuterInfo.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, generalPurposeOuterInfo.getText());
    }
}
