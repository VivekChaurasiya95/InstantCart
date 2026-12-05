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
public final class sk extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        FontName fontNameDecode = font_name_invalid;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        FontName fontNameDecode2 = fontNameDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RichText(strDecode, strDecode2, strDecode3, strDecode4, fontNameDecode2, fontNameDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    try {
                        fontNameDecode2 = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 6:
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RichText richText = (RichText) obj;
        if (!Intrinsics.e(richText.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, richText.getTitle());
        }
        if (!Intrinsics.e(richText.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, richText.getSubtitle());
        }
        if (!Intrinsics.e(richText.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, richText.getTitle_color());
        }
        if (!Intrinsics.e(richText.getSubtitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, richText.getSubtitle_color());
        }
        FontName title_font = richText.getTitle_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(title_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 5, richText.getTitle_font());
        }
        if (!Intrinsics.e(richText.getSubtitle_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 6, richText.getSubtitle_font());
        }
        protoWriter.writeBytes(richText.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RichText richText = (RichText) obj;
        int iE = richText.unknownFields().e();
        if (!Intrinsics.e(richText.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, richText.getTitle());
        }
        if (!Intrinsics.e(richText.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, richText.getSubtitle());
        }
        if (!Intrinsics.e(richText.getTitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, richText.getTitle_color());
        }
        if (!Intrinsics.e(richText.getSubtitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, richText.getSubtitle_color());
        }
        FontName title_font = richText.getTitle_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(title_font, font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(5, richText.getTitle_font());
        }
        return !Intrinsics.e(richText.getSubtitle_font(), font_name_invalid) ? FontName.ADAPTER.encodedSizeWithTag(6, richText.getSubtitle_font()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RichText.a((RichText) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RichText richText = (RichText) obj;
        reverseProtoWriter.writeBytes(richText.unknownFields());
        FontName subtitle_font = richText.getSubtitle_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(subtitle_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 6, richText.getSubtitle_font());
        }
        if (!Intrinsics.e(richText.getTitle_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 5, richText.getTitle_font());
        }
        if (!Intrinsics.e(richText.getSubtitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, richText.getSubtitle_color());
        }
        if (!Intrinsics.e(richText.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, richText.getTitle_color());
        }
        if (!Intrinsics.e(richText.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, richText.getSubtitle());
        }
        if (Intrinsics.e(richText.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, richText.getTitle());
    }
}
