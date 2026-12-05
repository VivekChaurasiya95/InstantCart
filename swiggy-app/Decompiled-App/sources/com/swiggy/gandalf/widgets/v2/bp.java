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
public final class bp extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        boolean zBooleanValue = false;
        FontName fontNameDecode = font_name_invalid;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextInfo(strDecode4, strDecode, fontNameDecode, zBooleanValue, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextInfo textInfo = (TextInfo) obj;
        if (!Intrinsics.e(textInfo.getInfo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, textInfo.getInfo());
        }
        if (!Intrinsics.e(textInfo.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, textInfo.getColor());
        }
        if (!Intrinsics.e(textInfo.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 3, textInfo.getFont());
        }
        if (textInfo.getStrike_through()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(textInfo.getStrike_through()));
        }
        if (!Intrinsics.e(textInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, textInfo.getBackground_color());
        }
        if (!Intrinsics.e(textInfo.getText_align(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, textInfo.getText_align());
        }
        protoWriter.writeBytes(textInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextInfo textInfo = (TextInfo) obj;
        int iE = textInfo.unknownFields().e();
        if (!Intrinsics.e(textInfo.getInfo(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, textInfo.getInfo());
        }
        if (!Intrinsics.e(textInfo.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, textInfo.getColor());
        }
        if (!Intrinsics.e(textInfo.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(3, textInfo.getFont());
        }
        if (textInfo.getStrike_through()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(textInfo.getStrike_through()));
        }
        if (!Intrinsics.e(textInfo.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, textInfo.getBackground_color());
        }
        return !Intrinsics.e(textInfo.getText_align(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, textInfo.getText_align()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TextInfo.a((TextInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextInfo textInfo = (TextInfo) obj;
        reverseProtoWriter.writeBytes(textInfo.unknownFields());
        if (!Intrinsics.e(textInfo.getText_align(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, textInfo.getText_align());
        }
        if (!Intrinsics.e(textInfo.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, textInfo.getBackground_color());
        }
        if (textInfo.getStrike_through()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(textInfo.getStrike_through()));
        }
        if (!Intrinsics.e(textInfo.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 3, textInfo.getFont());
        }
        if (!Intrinsics.e(textInfo.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, textInfo.getColor());
        }
        if (Intrinsics.e(textInfo.getInfo(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, textInfo.getInfo());
    }
}
