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
public final class fb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
        ImageInfoLayoutCard.TextDecoration textDecorationDecode = ImageInfoLayoutCard.TextDecoration.TEXT_DECORATION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Padding paddingDecode = null;
        String strDecode = "";
        while (true) {
            ImageInfoLayoutCard.TextDecoration textDecoration = textDecorationDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new ImageInfoLayoutCard.TextStyle(strDecode, fontNameDecode, paddingDecode, textDecoration, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                } else if (iNextTag == 2) {
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag == 4) {
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                } else if (iNextTag != 5) {
                    protoReader.readUnknownField(iNextTag);
                } else {
                    try {
                        textDecorationDecode = ImageInfoLayoutCard.TextDecoration.ADAPTER.decode(protoReader);
                        break;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ImageInfoLayoutCard.TextStyle textStyle = (ImageInfoLayoutCard.TextStyle) obj;
        if (!Intrinsics.e(textStyle.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, textStyle.getText_color());
        }
        if (!Intrinsics.e(textStyle.getFont_name(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 2, textStyle.getFont_name());
        }
        if (textStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 4, textStyle.getPadding());
        }
        if (!Intrinsics.e(textStyle.getDecoration(), ImageInfoLayoutCard.TextDecoration.TEXT_DECORATION_INVALID.INSTANCE)) {
            ImageInfoLayoutCard.TextDecoration.ADAPTER.encodeWithTag(protoWriter, 5, textStyle.getDecoration());
        }
        protoWriter.writeBytes(textStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ImageInfoLayoutCard.TextStyle textStyle = (ImageInfoLayoutCard.TextStyle) obj;
        int iE = textStyle.unknownFields().e();
        if (!Intrinsics.e(textStyle.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, textStyle.getText_color());
        }
        if (!Intrinsics.e(textStyle.getFont_name(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(2, textStyle.getFont_name());
        }
        if (textStyle.getPadding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(4, textStyle.getPadding());
        }
        return !Intrinsics.e(textStyle.getDecoration(), ImageInfoLayoutCard.TextDecoration.TEXT_DECORATION_INVALID.INSTANCE) ? ImageInfoLayoutCard.TextDecoration.ADAPTER.encodedSizeWithTag(5, textStyle.getDecoration()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ImageInfoLayoutCard.TextStyle textStyle = (ImageInfoLayoutCard.TextStyle) obj;
        Padding padding = textStyle.getPadding();
        return ImageInfoLayoutCard.TextStyle.a(textStyle, padding != null ? Padding.ADAPTER.redact(padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ImageInfoLayoutCard.TextStyle textStyle = (ImageInfoLayoutCard.TextStyle) obj;
        reverseProtoWriter.writeBytes(textStyle.unknownFields());
        if (!Intrinsics.e(textStyle.getDecoration(), ImageInfoLayoutCard.TextDecoration.TEXT_DECORATION_INVALID.INSTANCE)) {
            ImageInfoLayoutCard.TextDecoration.ADAPTER.encodeWithTag(reverseProtoWriter, 5, textStyle.getDecoration());
        }
        if (textStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 4, textStyle.getPadding());
        }
        if (!Intrinsics.e(textStyle.getFont_name(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 2, textStyle.getFont_name());
        }
        if (Intrinsics.e(textStyle.getText_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, textStyle.getText_color());
    }
}
