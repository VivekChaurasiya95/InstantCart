package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z9 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26843a;

    public z9(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.Header.HeaderStyle", syntax, (Object) null, "swiggy/gandalf/widgets/v2/card.proto");
        this.f26843a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(13));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ImageInfoLayoutCard.ItemStyle itemStyle;
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Alignment.ALIGNMENT_INVALID alignment_invalid = Alignment.ALIGNMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        FontName fontNameDecode = font_name_invalid;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        GradientStyle gradientStyleDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        boolean zBooleanValue = false;
        String strDecode = "";
        String strDecode2 = strDecode;
        FontName fontNameDecode2 = fontNameDecode;
        Alignment alignmentDecode = alignment_invalid;
        Padding paddingDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Header.HeaderStyle(paddingDecode, iIntValue, iIntValue2, strDecode, strDecode2, fontNameDecode, iIntValue3, itemStyleDecode, zBooleanValue, fontNameDecode2, linkedHashMap, gradientStyleDecode, alignmentDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    fontNameDecode2 = fontNameDecode2;
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    fontNameDecode2 = fontNameDecode2;
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 3:
                    fontNameDecode2 = fontNameDecode2;
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    fontNameDecode2 = fontNameDecode2;
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    fontNameDecode2 = fontNameDecode2;
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    fontNameDecode2 = fontNameDecode2;
                    alignmentDecode = alignmentDecode;
                    paddingDecode = paddingDecode;
                    itemStyle = itemStyleDecode;
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    paddingDecode = paddingDecode;
                    alignmentDecode = alignmentDecode;
                    itemStyleDecode = itemStyle;
                    break;
                case 7:
                    fontNameDecode2 = fontNameDecode2;
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 8:
                    fontNameDecode2 = fontNameDecode2;
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    fontNameDecode2 = fontNameDecode2;
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 10:
                    fontNameDecode2 = fontNameDecode2;
                    alignmentDecode = alignmentDecode;
                    paddingDecode = paddingDecode;
                    try {
                        fontNameDecode2 = FontName.ADAPTER.decode(protoReader);
                        paddingDecode = paddingDecode;
                        alignmentDecode = alignmentDecode;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        itemStyle = itemStyleDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        paddingDecode = paddingDecode;
                        alignmentDecode = alignmentDecode;
                        itemStyleDecode = itemStyle;
                    }
                    break;
                case 11:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26843a.getF87262a()).decode(protoReader));
                    itemStyle = itemStyleDecode;
                    paddingDecode = paddingDecode;
                    alignmentDecode = alignmentDecode;
                    itemStyleDecode = itemStyle;
                    break;
                case 12:
                    fontNameDecode2 = fontNameDecode2;
                    gradientStyleDecode = GradientStyle.ADAPTER.decode(protoReader);
                    break;
                case 13:
                    try {
                        alignmentDecode = Alignment.ADAPTER.decode(protoReader);
                        fontNameDecode2 = fontNameDecode2;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        itemStyle = itemStyleDecode;
                        paddingDecode = paddingDecode;
                        alignmentDecode = alignmentDecode;
                        itemStyleDecode = itemStyle;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    fontNameDecode2 = fontNameDecode2;
                    alignmentDecode = alignmentDecode;
                    paddingDecode = paddingDecode;
                    itemStyle = itemStyleDecode;
                    paddingDecode = paddingDecode;
                    alignmentDecode = alignmentDecode;
                    itemStyleDecode = itemStyle;
                    break;
            }
            fontNameDecode2 = fontNameDecode2;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Header.HeaderStyle headerStyle = (Header.HeaderStyle) obj;
        if (headerStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 1, headerStyle.getPadding());
        }
        if (headerStyle.getTitle_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(headerStyle.getTitle_size()));
        }
        if (headerStyle.getSubtitle_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(headerStyle.getSubtitle_size()));
        }
        if (!Intrinsics.e(headerStyle.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, headerStyle.getTitle_color());
        }
        if (!Intrinsics.e(headerStyle.getSubtitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, headerStyle.getSubtitle_color());
        }
        FontName title_font_name = headerStyle.getTitle_font_name();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(title_font_name, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 6, headerStyle.getTitle_font_name());
        }
        if (headerStyle.getSubtitle_top_padding() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(headerStyle.getSubtitle_top_padding()));
        }
        if (headerStyle.getImage_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 8, headerStyle.getImage_style());
        }
        if (headerStyle.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(headerStyle.getShow_separator()));
        }
        if (!Intrinsics.e(headerStyle.getSubtitle_font_name(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 10, headerStyle.getSubtitle_font_name());
        }
        ((ProtoAdapter) this.f26843a.getF87262a()).encodeWithTag(protoWriter, 11, headerStyle.getColor_map());
        if (headerStyle.getGradient_style() != null) {
            GradientStyle.ADAPTER.encodeWithTag(protoWriter, 12, headerStyle.getGradient_style());
        }
        if (!Intrinsics.e(headerStyle.getAlignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Alignment.ADAPTER.encodeWithTag(protoWriter, 13, headerStyle.getAlignment());
        }
        protoWriter.writeBytes(headerStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Header.HeaderStyle headerStyle = (Header.HeaderStyle) obj;
        int iE = headerStyle.unknownFields().e();
        if (headerStyle.getPadding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(1, headerStyle.getPadding());
        }
        if (headerStyle.getTitle_size() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(headerStyle.getTitle_size()));
        }
        if (headerStyle.getSubtitle_size() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(headerStyle.getSubtitle_size()));
        }
        if (!Intrinsics.e(headerStyle.getTitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, headerStyle.getTitle_color());
        }
        if (!Intrinsics.e(headerStyle.getSubtitle_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, headerStyle.getSubtitle_color());
        }
        FontName title_font_name = headerStyle.getTitle_font_name();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(title_font_name, font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(6, headerStyle.getTitle_font_name());
        }
        if (headerStyle.getSubtitle_top_padding() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(headerStyle.getSubtitle_top_padding()));
        }
        if (headerStyle.getImage_style() != null) {
            iE += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(8, headerStyle.getImage_style());
        }
        if (headerStyle.getShow_separator()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(headerStyle.getShow_separator()));
        }
        if (!Intrinsics.e(headerStyle.getSubtitle_font_name(), font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(10, headerStyle.getSubtitle_font_name());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f26843a.getF87262a()).encodedSizeWithTag(11, headerStyle.getColor_map()) + iE;
        if (headerStyle.getGradient_style() != null) {
            iEncodedSizeWithTag += GradientStyle.ADAPTER.encodedSizeWithTag(12, headerStyle.getGradient_style());
        }
        return !Intrinsics.e(headerStyle.getAlignment(), Alignment.ALIGNMENT_INVALID.INSTANCE) ? Alignment.ADAPTER.encodedSizeWithTag(13, headerStyle.getAlignment()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Header.HeaderStyle headerStyle = (Header.HeaderStyle) obj;
        Padding padding = headerStyle.getPadding();
        Padding paddingRedact = padding != null ? Padding.ADAPTER.redact(padding) : null;
        ImageInfoLayoutCard.ItemStyle image_style = headerStyle.getImage_style();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = image_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(image_style) : null;
        GradientStyle gradient_style = headerStyle.getGradient_style();
        return Header.HeaderStyle.a(headerStyle, paddingRedact, itemStyleRedact, gradient_style != null ? GradientStyle.ADAPTER.redact(gradient_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Header.HeaderStyle headerStyle = (Header.HeaderStyle) obj;
        reverseProtoWriter.writeBytes(headerStyle.unknownFields());
        if (!Intrinsics.e(headerStyle.getAlignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Alignment.ADAPTER.encodeWithTag(reverseProtoWriter, 13, headerStyle.getAlignment());
        }
        if (headerStyle.getGradient_style() != null) {
            GradientStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 12, headerStyle.getGradient_style());
        }
        ((ProtoAdapter) this.f26843a.getF87262a()).encodeWithTag(reverseProtoWriter, 11, headerStyle.getColor_map());
        FontName subtitle_font_name = headerStyle.getSubtitle_font_name();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(subtitle_font_name, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 10, headerStyle.getSubtitle_font_name());
        }
        if (headerStyle.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 9, Boolean.valueOf(headerStyle.getShow_separator()));
        }
        if (headerStyle.getImage_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 8, headerStyle.getImage_style());
        }
        if (headerStyle.getSubtitle_top_padding() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(headerStyle.getSubtitle_top_padding()));
        }
        if (!Intrinsics.e(headerStyle.getTitle_font_name(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 6, headerStyle.getTitle_font_name());
        }
        if (!Intrinsics.e(headerStyle.getSubtitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, headerStyle.getSubtitle_color());
        }
        if (!Intrinsics.e(headerStyle.getTitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, headerStyle.getTitle_color());
        }
        if (headerStyle.getSubtitle_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(headerStyle.getSubtitle_size()));
        }
        if (headerStyle.getTitle_size() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(headerStyle.getTitle_size()));
        }
        if (headerStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 1, headerStyle.getPadding());
        }
    }
}
