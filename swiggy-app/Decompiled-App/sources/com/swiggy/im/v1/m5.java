package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LinearGradient linearGradientDecode = null;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextStyleInfo(strDecode2, strDecode, fontNameDecode, linearGradientDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    fontNameDecode = FontName.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextStyleInfo textStyleInfo = (TextStyleInfo) obj;
        if (!Intrinsics.e(textStyleInfo.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, textStyleInfo.getText());
        }
        if (!Intrinsics.e(textStyleInfo.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, textStyleInfo.getColor());
        }
        if (!Intrinsics.e(textStyleInfo.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 3, textStyleInfo.getFont());
        }
        if (textStyleInfo.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 4, textStyleInfo.getGradient());
        }
        protoWriter.writeBytes(textStyleInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextStyleInfo textStyleInfo = (TextStyleInfo) obj;
        int iE = textStyleInfo.unknownFields().e();
        if (!Intrinsics.e(textStyleInfo.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, textStyleInfo.getText());
        }
        if (!Intrinsics.e(textStyleInfo.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, textStyleInfo.getColor());
        }
        if (!Intrinsics.e(textStyleInfo.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(3, textStyleInfo.getFont());
        }
        return textStyleInfo.getGradient() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(4, textStyleInfo.getGradient()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TextStyleInfo textStyleInfo = (TextStyleInfo) obj;
        LinearGradient gradient = textStyleInfo.getGradient();
        return TextStyleInfo.a(textStyleInfo, gradient != null ? LinearGradient.ADAPTER.redact(gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextStyleInfo textStyleInfo = (TextStyleInfo) obj;
        reverseProtoWriter.writeBytes(textStyleInfo.unknownFields());
        if (textStyleInfo.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 4, textStyleInfo.getGradient());
        }
        if (!Intrinsics.e(textStyleInfo.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 3, textStyleInfo.getFont());
        }
        if (!Intrinsics.e(textStyleInfo.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, textStyleInfo.getColor());
        }
        if (Intrinsics.e(textStyleInfo.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, textStyleInfo.getText());
    }
}
