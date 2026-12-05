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
public final class s9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        SocialMarkerType socialMarkerTypeDecode = SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE;
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LinearGradient linearGradientDecode = null;
        FontName fontNameDecode = font_name_invalid;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Restaurant.DishStyle.SocialMarkerStyle(socialMarkerTypeDecode, strDecode2, linearGradientDecode, fontNameDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    socialMarkerTypeDecode = SocialMarkerType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                try {
                    fontNameDecode = FontName.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                }
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Restaurant.DishStyle.SocialMarkerStyle socialMarkerStyle = (Restaurant.DishStyle.SocialMarkerStyle) obj;
        if (!Intrinsics.e(socialMarkerStyle.getSocial_marker_type(), SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE)) {
            SocialMarkerType.ADAPTER.encodeWithTag(protoWriter, 1, socialMarkerStyle.getSocial_marker_type());
        }
        if (!Intrinsics.e(socialMarkerStyle.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, socialMarkerStyle.getTitle());
        }
        if (socialMarkerStyle.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 3, socialMarkerStyle.getGradient());
        }
        if (!Intrinsics.e(socialMarkerStyle.getText_style(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 4, socialMarkerStyle.getText_style());
        }
        if (!Intrinsics.e(socialMarkerStyle.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, socialMarkerStyle.getText_color());
        }
        protoWriter.writeBytes(socialMarkerStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Restaurant.DishStyle.SocialMarkerStyle socialMarkerStyle = (Restaurant.DishStyle.SocialMarkerStyle) obj;
        int iE = socialMarkerStyle.unknownFields().e();
        if (!Intrinsics.e(socialMarkerStyle.getSocial_marker_type(), SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE)) {
            iE += SocialMarkerType.ADAPTER.encodedSizeWithTag(1, socialMarkerStyle.getSocial_marker_type());
        }
        if (!Intrinsics.e(socialMarkerStyle.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, socialMarkerStyle.getTitle());
        }
        if (socialMarkerStyle.getGradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(3, socialMarkerStyle.getGradient());
        }
        if (!Intrinsics.e(socialMarkerStyle.getText_style(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(4, socialMarkerStyle.getText_style());
        }
        return !Intrinsics.e(socialMarkerStyle.getText_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, socialMarkerStyle.getText_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Restaurant.DishStyle.SocialMarkerStyle socialMarkerStyle = (Restaurant.DishStyle.SocialMarkerStyle) obj;
        LinearGradient gradient = socialMarkerStyle.getGradient();
        return Restaurant.DishStyle.SocialMarkerStyle.a(socialMarkerStyle, gradient != null ? LinearGradient.ADAPTER.redact(gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Restaurant.DishStyle.SocialMarkerStyle socialMarkerStyle = (Restaurant.DishStyle.SocialMarkerStyle) obj;
        reverseProtoWriter.writeBytes(socialMarkerStyle.unknownFields());
        if (!Intrinsics.e(socialMarkerStyle.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, socialMarkerStyle.getText_color());
        }
        if (!Intrinsics.e(socialMarkerStyle.getText_style(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 4, socialMarkerStyle.getText_style());
        }
        if (socialMarkerStyle.getGradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 3, socialMarkerStyle.getGradient());
        }
        if (!Intrinsics.e(socialMarkerStyle.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, socialMarkerStyle.getTitle());
        }
        if (Intrinsics.e(socialMarkerStyle.getSocial_marker_type(), SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE)) {
            return;
        }
        SocialMarkerType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, socialMarkerStyle.getSocial_marker_type());
    }
}
