package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ii extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        CreativeType creativeTypeDecode = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        ArrayList arrayList5 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        long jLongValue = 0;
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        while (true) {
            CreativeType creativeType = creativeTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PopupConfig(strDecode6, arrayList, arrayList2, arrayList3, arrayList4, jLongValue, strDecode7, strDecode8, strDecode, strDecode2, textInfoDecode, textInfoDecode2, creativeType, strDecode3, strDecode4, strDecode5, arrayList5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 2:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    creativeTypeDecode = creativeType;
                    strDecode6 = strDecode6;
                    strDecode7 = strDecode7;
                    break;
                case 3:
                    arrayList2.add(ProtoAdapter.STRING.decode(protoReader));
                    creativeTypeDecode = creativeType;
                    strDecode6 = strDecode6;
                    strDecode7 = strDecode7;
                    break;
                case 4:
                    arrayList3.add(ProtoAdapter.STRING.decode(protoReader));
                    creativeTypeDecode = creativeType;
                    strDecode6 = strDecode6;
                    strDecode7 = strDecode7;
                    break;
                case 5:
                    arrayList4.add(ProtoAdapter.STRING.decode(protoReader));
                    creativeTypeDecode = creativeType;
                    strDecode6 = strDecode6;
                    strDecode7 = strDecode7;
                    break;
                case 6:
                    arrayList5 = arrayList5;
                    creativeTypeDecode = creativeType;
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode6 = strDecode6;
                    break;
                case 7:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 8:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 9:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 10:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 11:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 12:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 13:
                    try {
                        creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                        arrayList5 = arrayList5;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        creativeTypeDecode = creativeType;
                        strDecode6 = strDecode6;
                        strDecode7 = strDecode7;
                    }
                    break;
                case 14:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 15:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 16:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    creativeTypeDecode = creativeType;
                    break;
                case 17:
                    arrayList5.add(DynamicInfoV2.ADAPTER.decode(protoReader));
                    creativeTypeDecode = creativeType;
                    strDecode6 = strDecode6;
                    strDecode7 = strDecode7;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    creativeTypeDecode = creativeType;
                    strDecode6 = strDecode6;
                    strDecode7 = strDecode7;
                    break;
            }
            arrayList5 = arrayList5;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PopupConfig popupConfig = (PopupConfig) obj;
        reverseProtoWriter.writeBytes(popupConfig.unknownFields());
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 17, popupConfig.getDynamic_info_v2());
        if (!Intrinsics.e(popupConfig.getTimer_text_shadow_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, popupConfig.getTimer_text_shadow_color());
        }
        if (!Intrinsics.e(popupConfig.getTimer_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 15, popupConfig.getTimer_text_color());
        }
        if (!Intrinsics.e(popupConfig.getOverlay_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, popupConfig.getOverlay_image_id());
        }
        if (!Intrinsics.e(popupConfig.getAnchor_asset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 13, popupConfig.getAnchor_asset_media_type());
        }
        if (popupConfig.getCollapse_text_style() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 12, popupConfig.getCollapse_text_style());
        }
        if (popupConfig.getExpanded_text_style() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 11, popupConfig.getExpanded_text_style());
        }
        if (!Intrinsics.e(popupConfig.getClose_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, popupConfig.getClose_icon_id());
        }
        if (!Intrinsics.e(popupConfig.getSlide_out_strip_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, popupConfig.getSlide_out_strip_asset_id());
        }
        if (!Intrinsics.e(popupConfig.getBottom_strip_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, popupConfig.getBottom_strip_asset_id());
        }
        if (!Intrinsics.e(popupConfig.getAnchor_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, popupConfig.getAnchor_asset_id());
        }
        if (popupConfig.getAnimation_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 6, Long.valueOf(popupConfig.getAnimation_duration()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 5, popupConfig.getTime_up_expand_text());
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 4, popupConfig.getMatch_hours_expand_text());
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 3, popupConfig.getConsecutive_six_hit_expand_text());
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, popupConfig.getSix_expand_text());
        if (Intrinsics.e(popupConfig.getCollapse_text(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, popupConfig.getCollapse_text());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PopupConfig popupConfig = (PopupConfig) obj;
        int iE = popupConfig.unknownFields().e();
        if (!Intrinsics.e(popupConfig.getCollapse_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, popupConfig.getCollapse_text());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(5, popupConfig.getTime_up_expand_text()) + protoAdapter.asRepeated().encodedSizeWithTag(4, popupConfig.getMatch_hours_expand_text()) + protoAdapter.asRepeated().encodedSizeWithTag(3, popupConfig.getConsecutive_six_hit_expand_text()) + protoAdapter.asRepeated().encodedSizeWithTag(2, popupConfig.getSix_expand_text()) + iE;
        if (popupConfig.getAnimation_duration() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(popupConfig.getAnimation_duration()));
        }
        if (!Intrinsics.e(popupConfig.getAnchor_asset_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(7, popupConfig.getAnchor_asset_id());
        }
        if (!Intrinsics.e(popupConfig.getBottom_strip_asset_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(8, popupConfig.getBottom_strip_asset_id());
        }
        if (!Intrinsics.e(popupConfig.getSlide_out_strip_asset_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(9, popupConfig.getSlide_out_strip_asset_id());
        }
        if (!Intrinsics.e(popupConfig.getClose_icon_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(10, popupConfig.getClose_icon_id());
        }
        if (popupConfig.getExpanded_text_style() != null) {
            iEncodedSizeWithTag += TextInfo.ADAPTER.encodedSizeWithTag(11, popupConfig.getExpanded_text_style());
        }
        if (popupConfig.getCollapse_text_style() != null) {
            iEncodedSizeWithTag += TextInfo.ADAPTER.encodedSizeWithTag(12, popupConfig.getCollapse_text_style());
        }
        if (!Intrinsics.e(popupConfig.getAnchor_asset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += CreativeType.ADAPTER.encodedSizeWithTag(13, popupConfig.getAnchor_asset_media_type());
        }
        if (!Intrinsics.e(popupConfig.getOverlay_image_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(14, popupConfig.getOverlay_image_id());
        }
        if (!Intrinsics.e(popupConfig.getTimer_text_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(15, popupConfig.getTimer_text_color());
        }
        if (!Intrinsics.e(popupConfig.getTimer_text_shadow_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(16, popupConfig.getTimer_text_shadow_color());
        }
        return DynamicInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(17, popupConfig.getDynamic_info_v2()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PopupConfig popupConfig = (PopupConfig) obj;
        TextInfo expanded_text_style = popupConfig.getExpanded_text_style();
        TextInfo textInfoRedact = expanded_text_style != null ? TextInfo.ADAPTER.redact(expanded_text_style) : null;
        TextInfo collapse_text_style = popupConfig.getCollapse_text_style();
        return PopupConfig.a(popupConfig, textInfoRedact, collapse_text_style != null ? TextInfo.ADAPTER.redact(collapse_text_style) : null, Internal.m256redactElements(popupConfig.getDynamic_info_v2(), DynamicInfoV2.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PopupConfig popupConfig = (PopupConfig) obj;
        if (!Intrinsics.e(popupConfig.getCollapse_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, popupConfig.getCollapse_text());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, popupConfig.getSix_expand_text());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, popupConfig.getConsecutive_six_hit_expand_text());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, popupConfig.getMatch_hours_expand_text());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 5, popupConfig.getTime_up_expand_text());
        if (popupConfig.getAnimation_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(popupConfig.getAnimation_duration()));
        }
        if (!Intrinsics.e(popupConfig.getAnchor_asset_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 7, popupConfig.getAnchor_asset_id());
        }
        if (!Intrinsics.e(popupConfig.getBottom_strip_asset_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 8, popupConfig.getBottom_strip_asset_id());
        }
        if (!Intrinsics.e(popupConfig.getSlide_out_strip_asset_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 9, popupConfig.getSlide_out_strip_asset_id());
        }
        if (!Intrinsics.e(popupConfig.getClose_icon_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 10, popupConfig.getClose_icon_id());
        }
        if (popupConfig.getExpanded_text_style() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 11, popupConfig.getExpanded_text_style());
        }
        if (popupConfig.getCollapse_text_style() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 12, popupConfig.getCollapse_text_style());
        }
        if (!Intrinsics.e(popupConfig.getAnchor_asset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 13, popupConfig.getAnchor_asset_media_type());
        }
        if (!Intrinsics.e(popupConfig.getOverlay_image_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 14, popupConfig.getOverlay_image_id());
        }
        if (!Intrinsics.e(popupConfig.getTimer_text_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 15, popupConfig.getTimer_text_color());
        }
        if (!Intrinsics.e(popupConfig.getTimer_text_shadow_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 16, popupConfig.getTimer_text_shadow_color());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 17, popupConfig.getDynamic_info_v2());
        protoWriter.writeBytes(popupConfig.unknownFields());
    }
}
