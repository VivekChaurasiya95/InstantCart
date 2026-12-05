package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        BusinessLine businessLine;
        String str;
        IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID floaty_type_invalid = IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID.INSTANCE;
        BusinessLine.BUSINESS_LINE_INVALID business_line_invalid = BusinessLine.BUSINESS_LINE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Cta ctaDecode = null;
        PopupConfig popupConfigDecode = null;
        PollConfig pollConfigDecode = null;
        FrequencyCapping frequencyCappingDecode = null;
        long jLongValue = 0;
        boolean zBooleanValue = false;
        BusinessLine businessLineDecode = business_line_invalid;
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        IplFloatyWidget.FloatyType floatyTypeDecode = floaty_type_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new IplFloatyWidget(strDecode2, ctaDecode, strDecode3, popupConfigDecode, pollConfigDecode, jLongValue, strDecode4, floatyTypeDecode, businessLineDecode, zBooleanValue, strDecode5, strDecode, frequencyCappingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    popupConfigDecode = PopupConfig.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    pollConfigDecode = PollConfig.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    businessLine = businessLineDecode;
                    str = strDecode2;
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode2 = str;
                    businessLineDecode = businessLine;
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    businessLine = businessLineDecode;
                    str = strDecode2;
                    try {
                        floatyTypeDecode = IplFloatyWidget.FloatyType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        floatyTypeDecode = floatyTypeDecode;
                    }
                    strDecode2 = str;
                    businessLineDecode = businessLine;
                    break;
                case 9:
                    try {
                        businessLineDecode = BusinessLine.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        businessLine = businessLineDecode;
                        str = strDecode2;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        floatyTypeDecode = floatyTypeDecode;
                        strDecode2 = str;
                        businessLineDecode = businessLine;
                    }
                    break;
                case 10:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 11:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 12:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 13:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    businessLine = businessLineDecode;
                    str = strDecode2;
                    floatyTypeDecode = floatyTypeDecode;
                    strDecode2 = str;
                    businessLineDecode = businessLine;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        IplFloatyWidget iplFloatyWidget = (IplFloatyWidget) obj;
        if (!Intrinsics.e(iplFloatyWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, iplFloatyWidget.getWidget_id());
        }
        if (iplFloatyWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, iplFloatyWidget.getAction());
        }
        if (!Intrinsics.e(iplFloatyWidget.getOffer_callout(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, iplFloatyWidget.getOffer_callout());
        }
        if (iplFloatyWidget.getPopup_config() != null) {
            PopupConfig.ADAPTER.encodeWithTag(protoWriter, 4, iplFloatyWidget.getPopup_config());
        }
        if (iplFloatyWidget.getPoll_config() != null) {
            PollConfig.ADAPTER.encodeWithTag(protoWriter, 5, iplFloatyWidget.getPoll_config());
        }
        if (iplFloatyWidget.getOffer_end_timestamp() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(iplFloatyWidget.getOffer_end_timestamp()));
        }
        if (!Intrinsics.e(iplFloatyWidget.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, iplFloatyWidget.getBanner_id());
        }
        if (!Intrinsics.e(iplFloatyWidget.getFloaty_type(), IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID.INSTANCE)) {
            IplFloatyWidget.FloatyType.ADAPTER.encodeWithTag(protoWriter, 8, iplFloatyWidget.getFloaty_type());
        }
        if (!Intrinsics.e(iplFloatyWidget.getBusiness_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            BusinessLine.ADAPTER.encodeWithTag(protoWriter, 9, iplFloatyWidget.getBusiness_line());
        }
        if (iplFloatyWidget.getHide_timer()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(iplFloatyWidget.getHide_timer()));
        }
        if (!Intrinsics.e(iplFloatyWidget.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, iplFloatyWidget.getEntity_id());
        }
        if (!Intrinsics.e(iplFloatyWidget.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, iplFloatyWidget.getEntity_type());
        }
        if (iplFloatyWidget.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 13, iplFloatyWidget.getFrequency_capping());
        }
        protoWriter.writeBytes(iplFloatyWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        IplFloatyWidget iplFloatyWidget = (IplFloatyWidget) obj;
        int iE = iplFloatyWidget.unknownFields().e();
        if (!Intrinsics.e(iplFloatyWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, iplFloatyWidget.getWidget_id());
        }
        if (iplFloatyWidget.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(2, iplFloatyWidget.getAction());
        }
        if (!Intrinsics.e(iplFloatyWidget.getOffer_callout(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, iplFloatyWidget.getOffer_callout());
        }
        if (iplFloatyWidget.getPopup_config() != null) {
            iE += PopupConfig.ADAPTER.encodedSizeWithTag(4, iplFloatyWidget.getPopup_config());
        }
        if (iplFloatyWidget.getPoll_config() != null) {
            iE += PollConfig.ADAPTER.encodedSizeWithTag(5, iplFloatyWidget.getPoll_config());
        }
        if (iplFloatyWidget.getOffer_end_timestamp() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(iplFloatyWidget.getOffer_end_timestamp()));
        }
        if (!Intrinsics.e(iplFloatyWidget.getBanner_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, iplFloatyWidget.getBanner_id());
        }
        if (!Intrinsics.e(iplFloatyWidget.getFloaty_type(), IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID.INSTANCE)) {
            iE += IplFloatyWidget.FloatyType.ADAPTER.encodedSizeWithTag(8, iplFloatyWidget.getFloaty_type());
        }
        if (!Intrinsics.e(iplFloatyWidget.getBusiness_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            iE += BusinessLine.ADAPTER.encodedSizeWithTag(9, iplFloatyWidget.getBusiness_line());
        }
        if (iplFloatyWidget.getHide_timer()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(iplFloatyWidget.getHide_timer()));
        }
        if (!Intrinsics.e(iplFloatyWidget.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, iplFloatyWidget.getEntity_id());
        }
        if (!Intrinsics.e(iplFloatyWidget.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, iplFloatyWidget.getEntity_type());
        }
        return iplFloatyWidget.getFrequency_capping() != null ? FrequencyCapping.ADAPTER.encodedSizeWithTag(13, iplFloatyWidget.getFrequency_capping()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        IplFloatyWidget iplFloatyWidget = (IplFloatyWidget) obj;
        Cta action = iplFloatyWidget.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        PopupConfig popup_config = iplFloatyWidget.getPopup_config();
        PopupConfig popupConfigRedact = popup_config != null ? PopupConfig.ADAPTER.redact(popup_config) : null;
        PollConfig poll_config = iplFloatyWidget.getPoll_config();
        PollConfig pollConfigRedact = poll_config != null ? PollConfig.ADAPTER.redact(poll_config) : null;
        FrequencyCapping frequency_capping = iplFloatyWidget.getFrequency_capping();
        return IplFloatyWidget.a(iplFloatyWidget, ctaRedact, popupConfigRedact, pollConfigRedact, frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        IplFloatyWidget iplFloatyWidget = (IplFloatyWidget) obj;
        reverseProtoWriter.writeBytes(iplFloatyWidget.unknownFields());
        if (iplFloatyWidget.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 13, iplFloatyWidget.getFrequency_capping());
        }
        if (!Intrinsics.e(iplFloatyWidget.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, iplFloatyWidget.getEntity_type());
        }
        if (!Intrinsics.e(iplFloatyWidget.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, iplFloatyWidget.getEntity_id());
        }
        if (iplFloatyWidget.getHide_timer()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(iplFloatyWidget.getHide_timer()));
        }
        if (!Intrinsics.e(iplFloatyWidget.getBusiness_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            BusinessLine.ADAPTER.encodeWithTag(reverseProtoWriter, 9, iplFloatyWidget.getBusiness_line());
        }
        if (!Intrinsics.e(iplFloatyWidget.getFloaty_type(), IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID.INSTANCE)) {
            IplFloatyWidget.FloatyType.ADAPTER.encodeWithTag(reverseProtoWriter, 8, iplFloatyWidget.getFloaty_type());
        }
        if (!Intrinsics.e(iplFloatyWidget.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, iplFloatyWidget.getBanner_id());
        }
        if (iplFloatyWidget.getOffer_end_timestamp() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 6, Long.valueOf(iplFloatyWidget.getOffer_end_timestamp()));
        }
        if (iplFloatyWidget.getPoll_config() != null) {
            PollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, iplFloatyWidget.getPoll_config());
        }
        if (iplFloatyWidget.getPopup_config() != null) {
            PopupConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, iplFloatyWidget.getPopup_config());
        }
        if (!Intrinsics.e(iplFloatyWidget.getOffer_callout(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, iplFloatyWidget.getOffer_callout());
        }
        if (iplFloatyWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, iplFloatyWidget.getAction());
        }
        if (Intrinsics.e(iplFloatyWidget.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, iplFloatyWidget.getWidget_id());
    }
}
