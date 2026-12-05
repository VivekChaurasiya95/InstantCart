package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ep extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextInfoWithBackground(strDecode, fontNameDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    fontNameDecode = FontName.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextInfoWithBackground textInfoWithBackground = (TextInfoWithBackground) obj;
        if (!Intrinsics.e(textInfoWithBackground.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, textInfoWithBackground.getText());
        }
        if (!Intrinsics.e(textInfoWithBackground.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 2, textInfoWithBackground.getFont());
        }
        if (!Intrinsics.e(textInfoWithBackground.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, textInfoWithBackground.getText_color());
        }
        if (!Intrinsics.e(textInfoWithBackground.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, textInfoWithBackground.getBackground_color());
        }
        if (!Intrinsics.e(textInfoWithBackground.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, textInfoWithBackground.getBorder_color());
        }
        protoWriter.writeBytes(textInfoWithBackground.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextInfoWithBackground textInfoWithBackground = (TextInfoWithBackground) obj;
        int iE = textInfoWithBackground.unknownFields().e();
        if (!Intrinsics.e(textInfoWithBackground.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, textInfoWithBackground.getText());
        }
        if (!Intrinsics.e(textInfoWithBackground.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(2, textInfoWithBackground.getFont());
        }
        if (!Intrinsics.e(textInfoWithBackground.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, textInfoWithBackground.getText_color());
        }
        if (!Intrinsics.e(textInfoWithBackground.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, textInfoWithBackground.getBackground_color());
        }
        return !Intrinsics.e(textInfoWithBackground.getBorder_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, textInfoWithBackground.getBorder_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TextInfoWithBackground.a((TextInfoWithBackground) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextInfoWithBackground textInfoWithBackground = (TextInfoWithBackground) obj;
        reverseProtoWriter.writeBytes(textInfoWithBackground.unknownFields());
        if (!Intrinsics.e(textInfoWithBackground.getBorder_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, textInfoWithBackground.getBorder_color());
        }
        if (!Intrinsics.e(textInfoWithBackground.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, textInfoWithBackground.getBackground_color());
        }
        if (!Intrinsics.e(textInfoWithBackground.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, textInfoWithBackground.getText_color());
        }
        if (!Intrinsics.e(textInfoWithBackground.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 2, textInfoWithBackground.getFont());
        }
        if (Intrinsics.e(textInfoWithBackground.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, textInfoWithBackground.getText());
    }
}
