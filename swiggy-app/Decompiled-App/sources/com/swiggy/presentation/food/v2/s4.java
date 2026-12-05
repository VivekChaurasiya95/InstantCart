package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        GeneralPurposeInnerInfo generalPurposeInnerInfoDecode = null;
        Cta ctaDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GeneralPurposeInfo(strDecode, strDecode3, strDecode2, generalPurposeInnerInfoDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                generalPurposeInnerInfoDecode = GeneralPurposeInnerInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GeneralPurposeInfo generalPurposeInfo = (GeneralPurposeInfo) obj;
        if (!Intrinsics.e(generalPurposeInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, generalPurposeInfo.getText());
        }
        if (!Intrinsics.e(generalPurposeInfo.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, generalPurposeInfo.getFont_color());
        }
        if (!Intrinsics.e(generalPurposeInfo.getLink_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, generalPurposeInfo.getLink_type());
        }
        if (generalPurposeInfo.getInfo() != null) {
            GeneralPurposeInnerInfo.ADAPTER.encodeWithTag(protoWriter, 4, generalPurposeInfo.getInfo());
        }
        if (generalPurposeInfo.getLink_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, generalPurposeInfo.getLink_cta());
        }
        protoWriter.writeBytes(generalPurposeInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GeneralPurposeInfo generalPurposeInfo = (GeneralPurposeInfo) obj;
        int iE = generalPurposeInfo.unknownFields().e();
        if (!Intrinsics.e(generalPurposeInfo.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, generalPurposeInfo.getText());
        }
        if (!Intrinsics.e(generalPurposeInfo.getFont_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, generalPurposeInfo.getFont_color());
        }
        if (!Intrinsics.e(generalPurposeInfo.getLink_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, generalPurposeInfo.getLink_type());
        }
        if (generalPurposeInfo.getInfo() != null) {
            iE += GeneralPurposeInnerInfo.ADAPTER.encodedSizeWithTag(4, generalPurposeInfo.getInfo());
        }
        return generalPurposeInfo.getLink_cta() != null ? Cta.ADAPTER.encodedSizeWithTag(5, generalPurposeInfo.getLink_cta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GeneralPurposeInfo generalPurposeInfo = (GeneralPurposeInfo) obj;
        GeneralPurposeInnerInfo info = generalPurposeInfo.getInfo();
        GeneralPurposeInnerInfo generalPurposeInnerInfoRedact = info != null ? GeneralPurposeInnerInfo.ADAPTER.redact(info) : null;
        Cta link_cta = generalPurposeInfo.getLink_cta();
        return GeneralPurposeInfo.a(generalPurposeInfo, generalPurposeInnerInfoRedact, link_cta != null ? Cta.ADAPTER.redact(link_cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GeneralPurposeInfo generalPurposeInfo = (GeneralPurposeInfo) obj;
        reverseProtoWriter.writeBytes(generalPurposeInfo.unknownFields());
        if (generalPurposeInfo.getLink_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, generalPurposeInfo.getLink_cta());
        }
        if (generalPurposeInfo.getInfo() != null) {
            GeneralPurposeInnerInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, generalPurposeInfo.getInfo());
        }
        if (!Intrinsics.e(generalPurposeInfo.getLink_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, generalPurposeInfo.getLink_type());
        }
        if (!Intrinsics.e(generalPurposeInfo.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, generalPurposeInfo.getFont_color());
        }
        if (Intrinsics.e(generalPurposeInfo.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, generalPurposeInfo.getText());
    }
}
