package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class pk extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        InfoStyle infoStyleDecode = null;
        CornerRadius cornerRadiusDecode = null;
        TooltipV2 tooltipV2Decode = null;
        String strDecode8 = strDecode7;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Ribbon(strDecode, strDecode8, strDecode2, strDecode3, strDecode4, strDecode5, infoStyleDecode, cornerRadiusDecode, strDecode6, strDecode7, tooltipV2Decode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    infoStyleDecode = InfoStyle.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    cornerRadiusDecode = CornerRadius.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    tooltipV2Decode = TooltipV2.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Ribbon ribbon = (Ribbon) obj;
        if (!Intrinsics.e(ribbon.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, ribbon.getText());
        }
        if (!Intrinsics.e(ribbon.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, ribbon.getText_color());
        }
        if (!Intrinsics.e(ribbon.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, ribbon.getImage_id());
        }
        if (!Intrinsics.e(ribbon.getTop_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, ribbon.getTop_background_color());
        }
        if (!Intrinsics.e(ribbon.getBottom_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, ribbon.getBottom_background_color());
        }
        if (!Intrinsics.e(ribbon.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, ribbon.getType());
        }
        if (ribbon.getStyle() != null) {
            InfoStyle.ADAPTER.encodeWithTag(protoWriter, 7, ribbon.getStyle());
        }
        if (ribbon.getOuter_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(protoWriter, 8, ribbon.getOuter_radius());
        }
        if (!Intrinsics.e(ribbon.getStroke_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, ribbon.getStroke_color());
        }
        if (!Intrinsics.e(ribbon.getStroke_width(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, ribbon.getStroke_width());
        }
        if (ribbon.getRibbon_tooltip() != null) {
            TooltipV2.ADAPTER.encodeWithTag(protoWriter, 11, ribbon.getRibbon_tooltip());
        }
        protoWriter.writeBytes(ribbon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Ribbon ribbon = (Ribbon) obj;
        int iE = ribbon.unknownFields().e();
        if (!Intrinsics.e(ribbon.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, ribbon.getText());
        }
        if (!Intrinsics.e(ribbon.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, ribbon.getText_color());
        }
        if (!Intrinsics.e(ribbon.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, ribbon.getImage_id());
        }
        if (!Intrinsics.e(ribbon.getTop_background_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, ribbon.getTop_background_color());
        }
        if (!Intrinsics.e(ribbon.getBottom_background_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, ribbon.getBottom_background_color());
        }
        if (!Intrinsics.e(ribbon.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, ribbon.getType());
        }
        if (ribbon.getStyle() != null) {
            iE += InfoStyle.ADAPTER.encodedSizeWithTag(7, ribbon.getStyle());
        }
        if (ribbon.getOuter_radius() != null) {
            iE += CornerRadius.ADAPTER.encodedSizeWithTag(8, ribbon.getOuter_radius());
        }
        if (!Intrinsics.e(ribbon.getStroke_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, ribbon.getStroke_color());
        }
        if (!Intrinsics.e(ribbon.getStroke_width(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, ribbon.getStroke_width());
        }
        return ribbon.getRibbon_tooltip() != null ? TooltipV2.ADAPTER.encodedSizeWithTag(11, ribbon.getRibbon_tooltip()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Ribbon ribbon = (Ribbon) obj;
        InfoStyle style = ribbon.getStyle();
        InfoStyle infoStyleRedact = style != null ? InfoStyle.ADAPTER.redact(style) : null;
        CornerRadius outer_radius = ribbon.getOuter_radius();
        CornerRadius cornerRadiusRedact = outer_radius != null ? CornerRadius.ADAPTER.redact(outer_radius) : null;
        TooltipV2 ribbon_tooltip = ribbon.getRibbon_tooltip();
        return Ribbon.a(ribbon, infoStyleRedact, cornerRadiusRedact, ribbon_tooltip != null ? TooltipV2.ADAPTER.redact(ribbon_tooltip) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Ribbon ribbon = (Ribbon) obj;
        reverseProtoWriter.writeBytes(ribbon.unknownFields());
        if (ribbon.getRibbon_tooltip() != null) {
            TooltipV2.ADAPTER.encodeWithTag(reverseProtoWriter, 11, ribbon.getRibbon_tooltip());
        }
        if (!Intrinsics.e(ribbon.getStroke_width(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, ribbon.getStroke_width());
        }
        if (!Intrinsics.e(ribbon.getStroke_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, ribbon.getStroke_color());
        }
        if (ribbon.getOuter_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 8, ribbon.getOuter_radius());
        }
        if (ribbon.getStyle() != null) {
            InfoStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 7, ribbon.getStyle());
        }
        if (!Intrinsics.e(ribbon.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, ribbon.getType());
        }
        if (!Intrinsics.e(ribbon.getBottom_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, ribbon.getBottom_background_color());
        }
        if (!Intrinsics.e(ribbon.getTop_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, ribbon.getTop_background_color());
        }
        if (!Intrinsics.e(ribbon.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, ribbon.getImage_id());
        }
        if (!Intrinsics.e(ribbon.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, ribbon.getText_color());
        }
        if (Intrinsics.e(ribbon.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, ribbon.getText());
    }
}
