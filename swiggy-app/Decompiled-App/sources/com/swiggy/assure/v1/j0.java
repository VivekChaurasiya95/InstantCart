package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class j0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.EMIInfo.Tag(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.EMIInfo.Tag tag = (Variation.EMIInfo.Tag) obj;
        if (!Intrinsics.e(tag.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tag.getText());
        }
        if (!Intrinsics.e(tag.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tag.getSub_text());
        }
        if (!Intrinsics.e(tag.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tag.getText_color());
        }
        if (!Intrinsics.e(tag.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, tag.getSub_text_color());
        }
        protoWriter.writeBytes(tag.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.EMIInfo.Tag tag = (Variation.EMIInfo.Tag) obj;
        int iE = tag.unknownFields().e();
        if (!Intrinsics.e(tag.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tag.getText());
        }
        if (!Intrinsics.e(tag.getSub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tag.getSub_text());
        }
        if (!Intrinsics.e(tag.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tag.getText_color());
        }
        return !Intrinsics.e(tag.getSub_text_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, tag.getSub_text_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Variation.EMIInfo.Tag.a((Variation.EMIInfo.Tag) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.EMIInfo.Tag tag = (Variation.EMIInfo.Tag) obj;
        reverseProtoWriter.writeBytes(tag.unknownFields());
        if (!Intrinsics.e(tag.getSub_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, tag.getSub_text_color());
        }
        if (!Intrinsics.e(tag.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tag.getText_color());
        }
        if (!Intrinsics.e(tag.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, tag.getSub_text());
        }
        if (Intrinsics.e(tag.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tag.getText());
    }
}
