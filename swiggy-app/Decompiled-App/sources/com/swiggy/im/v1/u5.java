package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TopPicksCard.Tag(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode5 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TopPicksCard.Tag tag = (TopPicksCard.Tag) obj;
        if (!Intrinsics.e(tag.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tag.getText());
        }
        if (!Intrinsics.e(tag.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tag.getText_color());
        }
        if (!Intrinsics.e(tag.getText_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tag.getText_style());
        }
        if (!Intrinsics.e(tag.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, tag.getBackground_color());
        }
        if (!Intrinsics.e(tag.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, tag.getBorder_color());
        }
        protoWriter.writeBytes(tag.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TopPicksCard.Tag tag = (TopPicksCard.Tag) obj;
        int iE = tag.unknownFields().e();
        if (!Intrinsics.e(tag.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tag.getText());
        }
        if (!Intrinsics.e(tag.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tag.getText_color());
        }
        if (!Intrinsics.e(tag.getText_style(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tag.getText_style());
        }
        if (!Intrinsics.e(tag.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, tag.getBackground_color());
        }
        return !Intrinsics.e(tag.getBorder_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, tag.getBorder_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TopPicksCard.Tag.a((TopPicksCard.Tag) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TopPicksCard.Tag tag = (TopPicksCard.Tag) obj;
        reverseProtoWriter.writeBytes(tag.unknownFields());
        if (!Intrinsics.e(tag.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, tag.getBorder_color());
        }
        if (!Intrinsics.e(tag.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, tag.getBackground_color());
        }
        if (!Intrinsics.e(tag.getText_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tag.getText_style());
        }
        if (!Intrinsics.e(tag.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, tag.getText_color());
        }
        if (Intrinsics.e(tag.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tag.getText());
    }
}
