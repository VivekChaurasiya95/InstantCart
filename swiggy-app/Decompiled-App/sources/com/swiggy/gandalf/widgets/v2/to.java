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
public final class to extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        TextBoxV2.TextStyle.FontName fontNameDecode = TextBoxV2.TextStyle.FontName.FONT_NAME_INVALID.INSTANCE;
        TextBoxV2.TextStyle.Alignment alignmentDecode = TextBoxV2.TextStyle.Alignment.ALIGNMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        boolean zBooleanValue = false;
        String strDecode2 = "";
        while (true) {
            TextBoxV2.TextStyle.Alignment alignment = alignmentDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new TextBoxV2.TextStyle(iIntValue, strDecode, fontNameDecode, iIntValue2, strDecode2, alignment, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                        break;
                    case 2:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        try {
                            fontNameDecode = TextBoxV2.TextStyle.FontName.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 4:
                        iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                        break;
                    case 5:
                        strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        try {
                            alignmentDecode = TextBoxV2.TextStyle.Alignment.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        }
                        break;
                    case 7:
                        zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextBoxV2.TextStyle textStyle = (TextBoxV2.TextStyle) obj;
        if (textStyle.getText_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(textStyle.getText_size()));
        }
        if (!Intrinsics.e(textStyle.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, textStyle.getText_color());
        }
        if (!Intrinsics.e(textStyle.getText_font_name(), TextBoxV2.TextStyle.FontName.FONT_NAME_INVALID.INSTANCE)) {
            TextBoxV2.TextStyle.FontName.ADAPTER.encodeWithTag(protoWriter, 3, textStyle.getText_font_name());
        }
        if (textStyle.getMax_lines() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(textStyle.getMax_lines()));
        }
        if (!Intrinsics.e(textStyle.getText_variant(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, textStyle.getText_variant());
        }
        if (!Intrinsics.e(textStyle.getAlignment(), TextBoxV2.TextStyle.Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            TextBoxV2.TextStyle.Alignment.ADAPTER.encodeWithTag(protoWriter, 6, textStyle.getAlignment());
        }
        if (textStyle.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(textStyle.getShow_separator()));
        }
        protoWriter.writeBytes(textStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextBoxV2.TextStyle textStyle = (TextBoxV2.TextStyle) obj;
        int iE = textStyle.unknownFields().e();
        if (textStyle.getText_size() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(textStyle.getText_size()));
        }
        if (!Intrinsics.e(textStyle.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, textStyle.getText_color());
        }
        if (!Intrinsics.e(textStyle.getText_font_name(), TextBoxV2.TextStyle.FontName.FONT_NAME_INVALID.INSTANCE)) {
            iE += TextBoxV2.TextStyle.FontName.ADAPTER.encodedSizeWithTag(3, textStyle.getText_font_name());
        }
        if (textStyle.getMax_lines() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(textStyle.getMax_lines()));
        }
        if (!Intrinsics.e(textStyle.getText_variant(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, textStyle.getText_variant());
        }
        if (!Intrinsics.e(textStyle.getAlignment(), TextBoxV2.TextStyle.Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            iE += TextBoxV2.TextStyle.Alignment.ADAPTER.encodedSizeWithTag(6, textStyle.getAlignment());
        }
        return textStyle.getShow_separator() ? ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(textStyle.getShow_separator())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TextBoxV2.TextStyle.a((TextBoxV2.TextStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextBoxV2.TextStyle textStyle = (TextBoxV2.TextStyle) obj;
        reverseProtoWriter.writeBytes(textStyle.unknownFields());
        if (textStyle.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(textStyle.getShow_separator()));
        }
        if (!Intrinsics.e(textStyle.getAlignment(), TextBoxV2.TextStyle.Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            TextBoxV2.TextStyle.Alignment.ADAPTER.encodeWithTag(reverseProtoWriter, 6, textStyle.getAlignment());
        }
        if (!Intrinsics.e(textStyle.getText_variant(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, textStyle.getText_variant());
        }
        if (textStyle.getMax_lines() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(textStyle.getMax_lines()));
        }
        if (!Intrinsics.e(textStyle.getText_font_name(), TextBoxV2.TextStyle.FontName.FONT_NAME_INVALID.INSTANCE)) {
            TextBoxV2.TextStyle.FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 3, textStyle.getText_font_name());
        }
        if (!Intrinsics.e(textStyle.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, textStyle.getText_color());
        }
        if (textStyle.getText_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(textStyle.getText_size()));
        }
    }
}
