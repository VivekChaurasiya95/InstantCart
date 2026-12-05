package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class vc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LayoutAlignment.LAYOUT_ALIGNMENT_INVALID layout_alignment_invalid = LayoutAlignment.LAYOUT_ALIGNMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Layout.CornerRadius cornerRadiusDecode = null;
        Padding paddingDecode = null;
        boolean zBooleanValue = false;
        String strDecode = "";
        LayoutAlignment layoutAlignmentDecode = layout_alignment_invalid;
        Dimension dimensionDecode = null;
        Dimension dimensionDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Style(dimensionDecode, dimensionDecode2, layoutAlignmentDecode, zBooleanValue, strDecode, cornerRadiusDecode, paddingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    dimensionDecode = Dimension.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    dimensionDecode2 = Dimension.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    try {
                        layoutAlignmentDecode = LayoutAlignment.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Style style = (Style) obj;
        if (style.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 1, style.getWidth());
        }
        if (style.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 2, style.getHeight());
        }
        if (!Intrinsics.e(style.getLayout_alignment(), LayoutAlignment.LAYOUT_ALIGNMENT_INVALID.INSTANCE)) {
            LayoutAlignment.ADAPTER.encodeWithTag(protoWriter, 3, style.getLayout_alignment());
        }
        if (style.getAdaptive()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(style.getAdaptive()));
        }
        if (!Intrinsics.e(style.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, style.getBackground_color());
        }
        if (style.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 6, style.getCorner_radius());
        }
        if (style.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 7, style.getPadding());
        }
        protoWriter.writeBytes(style.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Style style = (Style) obj;
        int iE = style.unknownFields().e();
        if (style.getWidth() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(1, style.getWidth());
        }
        if (style.getHeight() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(2, style.getHeight());
        }
        if (!Intrinsics.e(style.getLayout_alignment(), LayoutAlignment.LAYOUT_ALIGNMENT_INVALID.INSTANCE)) {
            iE += LayoutAlignment.ADAPTER.encodedSizeWithTag(3, style.getLayout_alignment());
        }
        if (style.getAdaptive()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(style.getAdaptive()));
        }
        if (!Intrinsics.e(style.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, style.getBackground_color());
        }
        if (style.getCorner_radius() != null) {
            iE += Layout.CornerRadius.ADAPTER.encodedSizeWithTag(6, style.getCorner_radius());
        }
        return style.getPadding() != null ? Padding.ADAPTER.encodedSizeWithTag(7, style.getPadding()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Style style = (Style) obj;
        Dimension width = style.getWidth();
        Dimension dimensionRedact = width != null ? Dimension.ADAPTER.redact(width) : null;
        Dimension height = style.getHeight();
        Dimension dimensionRedact2 = height != null ? Dimension.ADAPTER.redact(height) : null;
        Layout.CornerRadius corner_radius = style.getCorner_radius();
        Layout.CornerRadius cornerRadiusRedact = corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(corner_radius) : null;
        Padding padding = style.getPadding();
        return Style.a(style, dimensionRedact, dimensionRedact2, cornerRadiusRedact, padding != null ? Padding.ADAPTER.redact(padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Style style = (Style) obj;
        reverseProtoWriter.writeBytes(style.unknownFields());
        if (style.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 7, style.getPadding());
        }
        if (style.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 6, style.getCorner_radius());
        }
        if (!Intrinsics.e(style.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, style.getBackground_color());
        }
        if (style.getAdaptive()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(style.getAdaptive()));
        }
        if (!Intrinsics.e(style.getLayout_alignment(), LayoutAlignment.LAYOUT_ALIGNMENT_INVALID.INSTANCE)) {
            LayoutAlignment.ADAPTER.encodeWithTag(reverseProtoWriter, 3, style.getLayout_alignment());
        }
        if (style.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 2, style.getHeight());
        }
        if (style.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 1, style.getWidth());
        }
    }
}
