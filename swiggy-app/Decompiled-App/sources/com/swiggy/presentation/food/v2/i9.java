package com.swiggy.presentation.food.v2;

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
public final class i9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        LinearGradient linearGradientDecode = null;
        BrandLabelPresentationConfig brandLabelPresentationConfigDecode = null;
        LinearGradient linearGradientDecode2 = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        FontName fontNameDecode = font_name_invalid;
        FontName fontNameDecode2 = fontNameDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RatingsPresentationConfig(linearGradientDecode, strDecode, strDecode2, strDecode3, fontNameDecode, fontNameDecode2, brandLabelPresentationConfigDecode, linearGradientDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    brandLabelPresentationConfigDecode = BrandLabelPresentationConfig.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    linearGradientDecode2 = LinearGradient.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RatingsPresentationConfig ratingsPresentationConfig = (RatingsPresentationConfig) obj;
        if (ratingsPresentationConfig.getBg_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 1, ratingsPresentationConfig.getBg_gradient());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getRating_icon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, ratingsPresentationConfig.getRating_icon_color());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getRating_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, ratingsPresentationConfig.getRating_text_color());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getRating_count_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, ratingsPresentationConfig.getRating_count_text_color());
        }
        FontName rating_font_name = ratingsPresentationConfig.getRating_font_name();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(rating_font_name, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 5, ratingsPresentationConfig.getRating_font_name());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getRating_count_font_name(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 6, ratingsPresentationConfig.getRating_count_font_name());
        }
        if (ratingsPresentationConfig.getBrand_label_presentation_config() != null) {
            BrandLabelPresentationConfig.ADAPTER.encodeWithTag(protoWriter, 7, ratingsPresentationConfig.getBrand_label_presentation_config());
        }
        if (ratingsPresentationConfig.getStroke_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 8, ratingsPresentationConfig.getStroke_gradient());
        }
        protoWriter.writeBytes(ratingsPresentationConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RatingsPresentationConfig ratingsPresentationConfig = (RatingsPresentationConfig) obj;
        int iE = ratingsPresentationConfig.unknownFields().e();
        if (ratingsPresentationConfig.getBg_gradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(1, ratingsPresentationConfig.getBg_gradient());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getRating_icon_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, ratingsPresentationConfig.getRating_icon_color());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getRating_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, ratingsPresentationConfig.getRating_text_color());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getRating_count_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, ratingsPresentationConfig.getRating_count_text_color());
        }
        FontName rating_font_name = ratingsPresentationConfig.getRating_font_name();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(rating_font_name, font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(5, ratingsPresentationConfig.getRating_font_name());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getRating_count_font_name(), font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(6, ratingsPresentationConfig.getRating_count_font_name());
        }
        if (ratingsPresentationConfig.getBrand_label_presentation_config() != null) {
            iE += BrandLabelPresentationConfig.ADAPTER.encodedSizeWithTag(7, ratingsPresentationConfig.getBrand_label_presentation_config());
        }
        return ratingsPresentationConfig.getStroke_gradient() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(8, ratingsPresentationConfig.getStroke_gradient()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RatingsPresentationConfig ratingsPresentationConfig = (RatingsPresentationConfig) obj;
        LinearGradient bg_gradient = ratingsPresentationConfig.getBg_gradient();
        LinearGradient linearGradientRedact = bg_gradient != null ? LinearGradient.ADAPTER.redact(bg_gradient) : null;
        BrandLabelPresentationConfig brand_label_presentation_config = ratingsPresentationConfig.getBrand_label_presentation_config();
        BrandLabelPresentationConfig brandLabelPresentationConfigRedact = brand_label_presentation_config != null ? BrandLabelPresentationConfig.ADAPTER.redact(brand_label_presentation_config) : null;
        LinearGradient stroke_gradient = ratingsPresentationConfig.getStroke_gradient();
        return RatingsPresentationConfig.a(ratingsPresentationConfig, linearGradientRedact, brandLabelPresentationConfigRedact, stroke_gradient != null ? LinearGradient.ADAPTER.redact(stroke_gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RatingsPresentationConfig ratingsPresentationConfig = (RatingsPresentationConfig) obj;
        reverseProtoWriter.writeBytes(ratingsPresentationConfig.unknownFields());
        if (ratingsPresentationConfig.getStroke_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 8, ratingsPresentationConfig.getStroke_gradient());
        }
        if (ratingsPresentationConfig.getBrand_label_presentation_config() != null) {
            BrandLabelPresentationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 7, ratingsPresentationConfig.getBrand_label_presentation_config());
        }
        FontName rating_count_font_name = ratingsPresentationConfig.getRating_count_font_name();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(rating_count_font_name, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 6, ratingsPresentationConfig.getRating_count_font_name());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getRating_font_name(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 5, ratingsPresentationConfig.getRating_font_name());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getRating_count_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, ratingsPresentationConfig.getRating_count_text_color());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getRating_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, ratingsPresentationConfig.getRating_text_color());
        }
        if (!Intrinsics.e(ratingsPresentationConfig.getRating_icon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, ratingsPresentationConfig.getRating_icon_color());
        }
        if (ratingsPresentationConfig.getBg_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 1, ratingsPresentationConfig.getBg_gradient());
        }
    }
}
