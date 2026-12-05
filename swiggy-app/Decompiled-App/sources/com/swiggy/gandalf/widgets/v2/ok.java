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
public final class ok extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        ReviewSummary.Icon iconDecode = null;
        FontName fontNameDecode = font_name_invalid;
        FontName fontNameDecode2 = fontNameDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReviewSummary.SummaryContent(strDecode, iconDecode, strDecode2, fontNameDecode, strDecode3, strDecode4, fontNameDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    iconDecode = ReviewSummary.Icon.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    try {
                        fontNameDecode2 = FontName.ADAPTER.decode(protoReader);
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
        ReviewSummary.SummaryContent summaryContent = (ReviewSummary.SummaryContent) obj;
        if (!Intrinsics.e(summaryContent.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, summaryContent.getTitle());
        }
        if (summaryContent.getTitle_icon() != null) {
            ReviewSummary.Icon.ADAPTER.encodeWithTag(protoWriter, 2, summaryContent.getTitle_icon());
        }
        if (!Intrinsics.e(summaryContent.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, summaryContent.getTitle_color());
        }
        FontName title_font = summaryContent.getTitle_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(title_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 4, summaryContent.getTitle_font());
        }
        if (!Intrinsics.e(summaryContent.getContent(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, summaryContent.getContent());
        }
        if (!Intrinsics.e(summaryContent.getContent_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, summaryContent.getContent_color());
        }
        if (!Intrinsics.e(summaryContent.getContent_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 7, summaryContent.getContent_font());
        }
        protoWriter.writeBytes(summaryContent.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReviewSummary.SummaryContent summaryContent = (ReviewSummary.SummaryContent) obj;
        int iE = summaryContent.unknownFields().e();
        if (!Intrinsics.e(summaryContent.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, summaryContent.getTitle());
        }
        if (summaryContent.getTitle_icon() != null) {
            iE += ReviewSummary.Icon.ADAPTER.encodedSizeWithTag(2, summaryContent.getTitle_icon());
        }
        if (!Intrinsics.e(summaryContent.getTitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, summaryContent.getTitle_color());
        }
        FontName title_font = summaryContent.getTitle_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(title_font, font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(4, summaryContent.getTitle_font());
        }
        if (!Intrinsics.e(summaryContent.getContent(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, summaryContent.getContent());
        }
        if (!Intrinsics.e(summaryContent.getContent_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, summaryContent.getContent_color());
        }
        return !Intrinsics.e(summaryContent.getContent_font(), font_name_invalid) ? FontName.ADAPTER.encodedSizeWithTag(7, summaryContent.getContent_font()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReviewSummary.SummaryContent summaryContent = (ReviewSummary.SummaryContent) obj;
        ReviewSummary.Icon title_icon = summaryContent.getTitle_icon();
        return ReviewSummary.SummaryContent.a(summaryContent, title_icon != null ? ReviewSummary.Icon.ADAPTER.redact(title_icon) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReviewSummary.SummaryContent summaryContent = (ReviewSummary.SummaryContent) obj;
        reverseProtoWriter.writeBytes(summaryContent.unknownFields());
        FontName content_font = summaryContent.getContent_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(content_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 7, summaryContent.getContent_font());
        }
        if (!Intrinsics.e(summaryContent.getContent_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, summaryContent.getContent_color());
        }
        if (!Intrinsics.e(summaryContent.getContent(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, summaryContent.getContent());
        }
        if (!Intrinsics.e(summaryContent.getTitle_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 4, summaryContent.getTitle_font());
        }
        if (!Intrinsics.e(summaryContent.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, summaryContent.getTitle_color());
        }
        if (summaryContent.getTitle_icon() != null) {
            ReviewSummary.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 2, summaryContent.getTitle_icon());
        }
        if (Intrinsics.e(summaryContent.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, summaryContent.getTitle());
    }
}
