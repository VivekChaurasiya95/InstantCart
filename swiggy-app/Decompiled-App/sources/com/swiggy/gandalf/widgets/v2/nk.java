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
public final class nk extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        LinearGradient linearGradientDecode = null;
        ReviewSummary.Icon iconDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        FontName fontNameDecode = font_name_invalid;
        FontName fontNameDecode2 = fontNameDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReviewSummary.RatingsPresentationConfig(linearGradientDecode, strDecode, strDecode2, strDecode3, fontNameDecode, fontNameDecode2, iconDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 6:
                    try {
                        fontNameDecode2 = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                    break;
                case 7:
                    iconDecode = ReviewSummary.Icon.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReviewSummary.RatingsPresentationConfig ratingsPresentationConfig = (ReviewSummary.RatingsPresentationConfig) obj;
        if (ratingsPresentationConfig.getBg_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 1, ratingsPresentationConfig.getBg_gradient());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getIcon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, ratingsPresentationConfig.getIcon_color());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, ratingsPresentationConfig.getText_color());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getCount_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, ratingsPresentationConfig.getCount_text_color());
        }
        FontName font_name = ratingsPresentationConfig.getFont_name();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(font_name, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 5, ratingsPresentationConfig.getFont_name());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getCount_font_name(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 6, ratingsPresentationConfig.getCount_font_name());
        }
        if (ratingsPresentationConfig.getIcon() != null) {
            ReviewSummary.Icon.ADAPTER.encodeWithTag(protoWriter, 7, ratingsPresentationConfig.getIcon());
        }
        protoWriter.writeBytes(ratingsPresentationConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReviewSummary.RatingsPresentationConfig ratingsPresentationConfig = (ReviewSummary.RatingsPresentationConfig) obj;
        int iE = ratingsPresentationConfig.unknownFields().e();
        if (ratingsPresentationConfig.getBg_gradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(1, ratingsPresentationConfig.getBg_gradient());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getIcon_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, ratingsPresentationConfig.getIcon_color());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, ratingsPresentationConfig.getText_color());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getCount_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, ratingsPresentationConfig.getCount_text_color());
        }
        FontName font_name = ratingsPresentationConfig.getFont_name();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(font_name, font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(5, ratingsPresentationConfig.getFont_name());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getCount_font_name(), font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(6, ratingsPresentationConfig.getCount_font_name());
        }
        return ratingsPresentationConfig.getIcon() != null ? ReviewSummary.Icon.ADAPTER.encodedSizeWithTag(7, ratingsPresentationConfig.getIcon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReviewSummary.RatingsPresentationConfig ratingsPresentationConfig = (ReviewSummary.RatingsPresentationConfig) obj;
        LinearGradient bg_gradient = ratingsPresentationConfig.getBg_gradient();
        LinearGradient linearGradientRedact = bg_gradient != null ? LinearGradient.ADAPTER.redact(bg_gradient) : null;
        ReviewSummary.Icon icon = ratingsPresentationConfig.getIcon();
        return ReviewSummary.RatingsPresentationConfig.a(ratingsPresentationConfig, linearGradientRedact, icon != null ? ReviewSummary.Icon.ADAPTER.redact(icon) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReviewSummary.RatingsPresentationConfig ratingsPresentationConfig = (ReviewSummary.RatingsPresentationConfig) obj;
        reverseProtoWriter.writeBytes(ratingsPresentationConfig.unknownFields());
        if (ratingsPresentationConfig.getIcon() != null) {
            ReviewSummary.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 7, ratingsPresentationConfig.getIcon());
        }
        FontName count_font_name = ratingsPresentationConfig.getCount_font_name();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(count_font_name, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 6, ratingsPresentationConfig.getCount_font_name());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getFont_name(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 5, ratingsPresentationConfig.getFont_name());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getCount_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, ratingsPresentationConfig.getCount_text_color());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, ratingsPresentationConfig.getText_color());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getIcon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, ratingsPresentationConfig.getIcon_color());
        }
        if (ratingsPresentationConfig.getBg_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 1, ratingsPresentationConfig.getBg_gradient());
        }
    }
}
