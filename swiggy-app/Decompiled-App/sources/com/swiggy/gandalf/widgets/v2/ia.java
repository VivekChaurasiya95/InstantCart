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
public final class ia extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HeadingText(strDecode, strDecode2, strDecode3, fontNameDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                try {
                    fontNameDecode = FontName.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HeadingText headingText = (HeadingText) obj;
        if (!Intrinsics.e(headingText.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, headingText.getText());
        }
        if (!Intrinsics.e(headingText.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, headingText.getColor());
        }
        if (!Intrinsics.e(headingText.getVariant(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, headingText.getVariant());
        }
        if (!Intrinsics.e(headingText.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 4, headingText.getFont());
        }
        protoWriter.writeBytes(headingText.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HeadingText headingText = (HeadingText) obj;
        int iE = headingText.unknownFields().e();
        if (!Intrinsics.e(headingText.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, headingText.getText());
        }
        if (!Intrinsics.e(headingText.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, headingText.getColor());
        }
        if (!Intrinsics.e(headingText.getVariant(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, headingText.getVariant());
        }
        return !Intrinsics.e(headingText.getFont(), FontName.FONT_NAME_INVALID.INSTANCE) ? FontName.ADAPTER.encodedSizeWithTag(4, headingText.getFont()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return HeadingText.a((HeadingText) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HeadingText headingText = (HeadingText) obj;
        reverseProtoWriter.writeBytes(headingText.unknownFields());
        if (!Intrinsics.e(headingText.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 4, headingText.getFont());
        }
        if (!Intrinsics.e(headingText.getVariant(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, headingText.getVariant());
        }
        if (!Intrinsics.e(headingText.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, headingText.getColor());
        }
        if (Intrinsics.e(headingText.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, headingText.getText());
    }
}
