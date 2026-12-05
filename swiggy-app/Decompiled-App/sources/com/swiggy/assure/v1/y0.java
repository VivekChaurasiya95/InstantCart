package com.swiggy.assure.v1;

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

/* JADX INFO: loaded from: classes4.dex */
public final class y0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        LinearGradient linearGradientDecode = null;
        FontName fontNameDecode = font_name_invalid;
        FontName fontNameDecode2 = fontNameDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.Rating(strDecode, strDecode2, strDecode3, strDecode4, linearGradientDecode, strDecode5, strDecode6, fontNameDecode, fontNameDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    fontNameDecode = fontNameDecode;
                    fontNameDecode2 = fontNameDecode2;
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        fontNameDecode = fontNameDecode;
                        strDecode = strDecode;
                    }
                    fontNameDecode2 = fontNameDecode2;
                    break;
                case 9:
                    try {
                        fontNameDecode2 = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        fontNameDecode = fontNameDecode;
                        strDecode = strDecode;
                        fontNameDecode2 = fontNameDecode2;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    fontNameDecode = fontNameDecode;
                    strDecode = strDecode;
                    fontNameDecode2 = fontNameDecode2;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.Rating rating = (Variation.Rating) obj;
        if (!Intrinsics.e(rating.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, rating.getValue_());
        }
        if (!Intrinsics.e(rating.getValue_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, rating.getValue_color());
        }
        if (!Intrinsics.e(rating.getCount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, rating.getCount());
        }
        if (!Intrinsics.e(rating.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, rating.getBackground_color());
        }
        if (rating.getBg_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 5, rating.getBg_gradient());
        }
        if (!Intrinsics.e(rating.getRating_icon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, rating.getRating_icon_color());
        }
        if (!Intrinsics.e(rating.getRating_count_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, rating.getRating_count_text_color());
        }
        FontName rating_font_name = rating.getRating_font_name();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(rating_font_name, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 8, rating.getRating_font_name());
        }
        if (!Intrinsics.e(rating.getRating_count_font_name(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 9, rating.getRating_count_font_name());
        }
        protoWriter.writeBytes(rating.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.Rating rating = (Variation.Rating) obj;
        int iE = rating.unknownFields().e();
        if (!Intrinsics.e(rating.getValue_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, rating.getValue_());
        }
        if (!Intrinsics.e(rating.getValue_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, rating.getValue_color());
        }
        if (!Intrinsics.e(rating.getCount(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, rating.getCount());
        }
        if (!Intrinsics.e(rating.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, rating.getBackground_color());
        }
        if (rating.getBg_gradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(5, rating.getBg_gradient());
        }
        if (!Intrinsics.e(rating.getRating_icon_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, rating.getRating_icon_color());
        }
        if (!Intrinsics.e(rating.getRating_count_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, rating.getRating_count_text_color());
        }
        FontName rating_font_name = rating.getRating_font_name();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(rating_font_name, font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(8, rating.getRating_font_name());
        }
        return !Intrinsics.e(rating.getRating_count_font_name(), font_name_invalid) ? FontName.ADAPTER.encodedSizeWithTag(9, rating.getRating_count_font_name()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.Rating rating = (Variation.Rating) obj;
        LinearGradient bg_gradient = rating.getBg_gradient();
        return Variation.Rating.a(rating, bg_gradient != null ? LinearGradient.ADAPTER.redact(bg_gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.Rating rating = (Variation.Rating) obj;
        reverseProtoWriter.writeBytes(rating.unknownFields());
        FontName rating_count_font_name = rating.getRating_count_font_name();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(rating_count_font_name, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 9, rating.getRating_count_font_name());
        }
        if (!Intrinsics.e(rating.getRating_font_name(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 8, rating.getRating_font_name());
        }
        if (!Intrinsics.e(rating.getRating_count_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, rating.getRating_count_text_color());
        }
        if (!Intrinsics.e(rating.getRating_icon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, rating.getRating_icon_color());
        }
        if (rating.getBg_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 5, rating.getBg_gradient());
        }
        if (!Intrinsics.e(rating.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, rating.getBackground_color());
        }
        if (!Intrinsics.e(rating.getCount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, rating.getCount());
        }
        if (!Intrinsics.e(rating.getValue_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, rating.getValue_color());
        }
        if (Intrinsics.e(rating.getValue_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, rating.getValue_());
    }
}
