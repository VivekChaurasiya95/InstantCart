package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        BackgroundDetails backgroundDetailsDecode = null;
        BottomBar.StrokeDetails strokeDetailsDecode = null;
        BottomBar.StrokeDetails strokeDetailsDecode2 = null;
        LinearGradient linearGradientDecode = null;
        BottomBar.IconOpacity iconOpacityDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        BackgroundDetails backgroundDetailsDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BottomBar.ThemeConfig(backgroundDetailsDecode, backgroundDetailsDecode2, strokeDetailsDecode, strokeDetailsDecode2, strDecode, strDecode2, strDecode3, strDecode4, linearGradientDecode, strDecode5, iconOpacityDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    backgroundDetailsDecode = BackgroundDetails.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    backgroundDetailsDecode2 = BackgroundDetails.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strokeDetailsDecode = BottomBar.StrokeDetails.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strokeDetailsDecode2 = BottomBar.StrokeDetails.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    iconOpacityDecode = BottomBar.IconOpacity.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BottomBar.ThemeConfig themeConfig = (BottomBar.ThemeConfig) obj;
        if (themeConfig.getSelected_background_details() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(protoWriter, 1, themeConfig.getSelected_background_details());
        }
        if (themeConfig.getUnselected_background_details() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(protoWriter, 2, themeConfig.getUnselected_background_details());
        }
        if (themeConfig.getSelected_stroke_details() != null) {
            BottomBar.StrokeDetails.ADAPTER.encodeWithTag(protoWriter, 3, themeConfig.getSelected_stroke_details());
        }
        if (themeConfig.getUnselected_stroke_details() != null) {
            BottomBar.StrokeDetails.ADAPTER.encodeWithTag(protoWriter, 4, themeConfig.getUnselected_stroke_details());
        }
        if (!Intrinsics.e(themeConfig.getSelected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, themeConfig.getSelected_text_color());
        }
        if (!Intrinsics.e(themeConfig.getUnselected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, themeConfig.getUnselected_text_color());
        }
        if (!Intrinsics.e(themeConfig.getSelected_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, themeConfig.getSelected_asset_id());
        }
        if (!Intrinsics.e(themeConfig.getUnselected_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, themeConfig.getUnselected_asset_id());
        }
        if (themeConfig.getTop_linear_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 9, themeConfig.getTop_linear_gradient());
        }
        if (!Intrinsics.e(themeConfig.getBackground_overlay_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, themeConfig.getBackground_overlay_color());
        }
        if (themeConfig.getSelected_icon_opacity() != null) {
            BottomBar.IconOpacity.ADAPTER.encodeWithTag(protoWriter, 11, themeConfig.getSelected_icon_opacity());
        }
        protoWriter.writeBytes(themeConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BottomBar.ThemeConfig themeConfig = (BottomBar.ThemeConfig) obj;
        int iE = themeConfig.unknownFields().e();
        if (themeConfig.getSelected_background_details() != null) {
            iE += BackgroundDetails.ADAPTER.encodedSizeWithTag(1, themeConfig.getSelected_background_details());
        }
        if (themeConfig.getUnselected_background_details() != null) {
            iE += BackgroundDetails.ADAPTER.encodedSizeWithTag(2, themeConfig.getUnselected_background_details());
        }
        if (themeConfig.getSelected_stroke_details() != null) {
            iE += BottomBar.StrokeDetails.ADAPTER.encodedSizeWithTag(3, themeConfig.getSelected_stroke_details());
        }
        if (themeConfig.getUnselected_stroke_details() != null) {
            iE += BottomBar.StrokeDetails.ADAPTER.encodedSizeWithTag(4, themeConfig.getUnselected_stroke_details());
        }
        if (!Intrinsics.e(themeConfig.getSelected_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, themeConfig.getSelected_text_color());
        }
        if (!Intrinsics.e(themeConfig.getUnselected_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, themeConfig.getUnselected_text_color());
        }
        if (!Intrinsics.e(themeConfig.getSelected_asset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, themeConfig.getSelected_asset_id());
        }
        if (!Intrinsics.e(themeConfig.getUnselected_asset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, themeConfig.getUnselected_asset_id());
        }
        if (themeConfig.getTop_linear_gradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(9, themeConfig.getTop_linear_gradient());
        }
        if (!Intrinsics.e(themeConfig.getBackground_overlay_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, themeConfig.getBackground_overlay_color());
        }
        return themeConfig.getSelected_icon_opacity() != null ? BottomBar.IconOpacity.ADAPTER.encodedSizeWithTag(11, themeConfig.getSelected_icon_opacity()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BottomBar.ThemeConfig themeConfig = (BottomBar.ThemeConfig) obj;
        BackgroundDetails selected_background_details = themeConfig.getSelected_background_details();
        BackgroundDetails backgroundDetailsRedact = selected_background_details != null ? BackgroundDetails.ADAPTER.redact(selected_background_details) : null;
        BackgroundDetails unselected_background_details = themeConfig.getUnselected_background_details();
        BackgroundDetails backgroundDetailsRedact2 = unselected_background_details != null ? BackgroundDetails.ADAPTER.redact(unselected_background_details) : null;
        BottomBar.StrokeDetails selected_stroke_details = themeConfig.getSelected_stroke_details();
        BottomBar.StrokeDetails strokeDetailsRedact = selected_stroke_details != null ? BottomBar.StrokeDetails.ADAPTER.redact(selected_stroke_details) : null;
        BottomBar.StrokeDetails unselected_stroke_details = themeConfig.getUnselected_stroke_details();
        BottomBar.StrokeDetails strokeDetailsRedact2 = unselected_stroke_details != null ? BottomBar.StrokeDetails.ADAPTER.redact(unselected_stroke_details) : null;
        LinearGradient top_linear_gradient = themeConfig.getTop_linear_gradient();
        LinearGradient linearGradientRedact = top_linear_gradient != null ? LinearGradient.ADAPTER.redact(top_linear_gradient) : null;
        BottomBar.IconOpacity selected_icon_opacity = themeConfig.getSelected_icon_opacity();
        return BottomBar.ThemeConfig.a(themeConfig, backgroundDetailsRedact, backgroundDetailsRedact2, strokeDetailsRedact, strokeDetailsRedact2, linearGradientRedact, selected_icon_opacity != null ? BottomBar.IconOpacity.ADAPTER.redact(selected_icon_opacity) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BottomBar.ThemeConfig themeConfig = (BottomBar.ThemeConfig) obj;
        reverseProtoWriter.writeBytes(themeConfig.unknownFields());
        if (themeConfig.getSelected_icon_opacity() != null) {
            BottomBar.IconOpacity.ADAPTER.encodeWithTag(reverseProtoWriter, 11, themeConfig.getSelected_icon_opacity());
        }
        if (!Intrinsics.e(themeConfig.getBackground_overlay_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, themeConfig.getBackground_overlay_color());
        }
        if (themeConfig.getTop_linear_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 9, themeConfig.getTop_linear_gradient());
        }
        if (!Intrinsics.e(themeConfig.getUnselected_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, themeConfig.getUnselected_asset_id());
        }
        if (!Intrinsics.e(themeConfig.getSelected_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, themeConfig.getSelected_asset_id());
        }
        if (!Intrinsics.e(themeConfig.getUnselected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, themeConfig.getUnselected_text_color());
        }
        if (!Intrinsics.e(themeConfig.getSelected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, themeConfig.getSelected_text_color());
        }
        if (themeConfig.getUnselected_stroke_details() != null) {
            BottomBar.StrokeDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 4, themeConfig.getUnselected_stroke_details());
        }
        if (themeConfig.getSelected_stroke_details() != null) {
            BottomBar.StrokeDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 3, themeConfig.getSelected_stroke_details());
        }
        if (themeConfig.getUnselected_background_details() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 2, themeConfig.getUnselected_background_details());
        }
        if (themeConfig.getSelected_background_details() != null) {
            BackgroundDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 1, themeConfig.getSelected_background_details());
        }
    }
}
