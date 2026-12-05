package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        StealDealStatus stealDealStatusDecode = StealDealStatus.STEAL_DEAL_STATUS_INVALID.INSTANCE;
        PreselectStatus.PRESELECT_STATUS_INVALID preselect_status_invalid = PreselectStatus.PRESELECT_STATUS_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        ProgressBarStyle progressBarStyleDecode = null;
        StealDealComm stealDealCommDecode = null;
        long jLongValue = 0;
        long jLongValue2 = 0;
        boolean zBooleanValue = false;
        String strDecode = "";
        StealDealComm stealDealCommDecode2 = null;
        StealDealComm stealDealCommDecode3 = null;
        StealDealComm stealDealCommDecode4 = null;
        PreselectStatus preselectStatusDecode = preselect_status_invalid;
        while (true) {
            StealDealStatus stealDealStatus = stealDealStatusDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new StealDealInfo(strDecode, stealDealStatus, stealDealCommDecode2, stealDealCommDecode3, stealDealCommDecode4, progressBarStyleDecode, stealDealCommDecode, preselectStatusDecode, jLongValue, jLongValue2, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        try {
                            stealDealStatusDecode = StealDealStatus.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 3:
                        stealDealCommDecode2 = StealDealComm.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        stealDealCommDecode3 = StealDealComm.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        stealDealCommDecode4 = StealDealComm.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        progressBarStyleDecode = ProgressBarStyle.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        stealDealCommDecode = StealDealComm.ADAPTER.decode(protoReader);
                        break;
                    case 8:
                        try {
                            preselectStatusDecode = PreselectStatus.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        }
                        break;
                    case 9:
                        jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                        break;
                    case 10:
                        jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
                        break;
                    case 11:
                        zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StealDealInfo stealDealInfo = (StealDealInfo) obj;
        if (!Intrinsics.e(stealDealInfo.getOffer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stealDealInfo.getOffer_id());
        }
        if (!Intrinsics.e(stealDealInfo.getStatus(), StealDealStatus.STEAL_DEAL_STATUS_INVALID.INSTANCE)) {
            StealDealStatus.ADAPTER.encodeWithTag(protoWriter, 2, stealDealInfo.getStatus());
        }
        if (stealDealInfo.getDisabled_toast_msg() != null) {
            StealDealComm.ADAPTER.encodeWithTag(protoWriter, 3, stealDealInfo.getDisabled_toast_msg());
        }
        if (stealDealInfo.getStatus_comm() != null) {
            StealDealComm.ADAPTER.encodeWithTag(protoWriter, 4, stealDealInfo.getStatus_comm());
        }
        if (stealDealInfo.getLimit_breach_toast_msg() != null) {
            StealDealComm.ADAPTER.encodeWithTag(protoWriter, 5, stealDealInfo.getLimit_breach_toast_msg());
        }
        if (stealDealInfo.getProgress_bar_style() != null) {
            ProgressBarStyle.ADAPTER.encodeWithTag(protoWriter, 6, stealDealInfo.getProgress_bar_style());
        }
        if (stealDealInfo.getReady_to_order_toast_msg() != null) {
            StealDealComm.ADAPTER.encodeWithTag(protoWriter, 7, stealDealInfo.getReady_to_order_toast_msg());
        }
        if (!Intrinsics.e(stealDealInfo.getPreselect_status(), PreselectStatus.PRESELECT_STATUS_INVALID.INSTANCE)) {
            PreselectStatus.ADAPTER.encodeWithTag(protoWriter, 8, stealDealInfo.getPreselect_status());
        }
        if (stealDealInfo.getMax_allowed_campaign_quantity() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 9, Long.valueOf(stealDealInfo.getMax_allowed_campaign_quantity()));
        }
        if (stealDealInfo.getCampaign_mov() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 10, Long.valueOf(stealDealInfo.getCampaign_mov()));
        }
        if (stealDealInfo.getRating_threshold_crossed()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(stealDealInfo.getRating_threshold_crossed()));
        }
        protoWriter.writeBytes(stealDealInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StealDealInfo stealDealInfo = (StealDealInfo) obj;
        int iE = stealDealInfo.unknownFields().e();
        if (!Intrinsics.e(stealDealInfo.getOffer_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stealDealInfo.getOffer_id());
        }
        if (!Intrinsics.e(stealDealInfo.getStatus(), StealDealStatus.STEAL_DEAL_STATUS_INVALID.INSTANCE)) {
            iE += StealDealStatus.ADAPTER.encodedSizeWithTag(2, stealDealInfo.getStatus());
        }
        if (stealDealInfo.getDisabled_toast_msg() != null) {
            iE += StealDealComm.ADAPTER.encodedSizeWithTag(3, stealDealInfo.getDisabled_toast_msg());
        }
        if (stealDealInfo.getStatus_comm() != null) {
            iE += StealDealComm.ADAPTER.encodedSizeWithTag(4, stealDealInfo.getStatus_comm());
        }
        if (stealDealInfo.getLimit_breach_toast_msg() != null) {
            iE += StealDealComm.ADAPTER.encodedSizeWithTag(5, stealDealInfo.getLimit_breach_toast_msg());
        }
        if (stealDealInfo.getProgress_bar_style() != null) {
            iE += ProgressBarStyle.ADAPTER.encodedSizeWithTag(6, stealDealInfo.getProgress_bar_style());
        }
        if (stealDealInfo.getReady_to_order_toast_msg() != null) {
            iE += StealDealComm.ADAPTER.encodedSizeWithTag(7, stealDealInfo.getReady_to_order_toast_msg());
        }
        if (!Intrinsics.e(stealDealInfo.getPreselect_status(), PreselectStatus.PRESELECT_STATUS_INVALID.INSTANCE)) {
            iE += PreselectStatus.ADAPTER.encodedSizeWithTag(8, stealDealInfo.getPreselect_status());
        }
        if (stealDealInfo.getMax_allowed_campaign_quantity() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(9, Long.valueOf(stealDealInfo.getMax_allowed_campaign_quantity()));
        }
        if (stealDealInfo.getCampaign_mov() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(10, Long.valueOf(stealDealInfo.getCampaign_mov()));
        }
        return stealDealInfo.getRating_threshold_crossed() ? ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(stealDealInfo.getRating_threshold_crossed())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StealDealInfo stealDealInfo = (StealDealInfo) obj;
        StealDealComm disabled_toast_msg = stealDealInfo.getDisabled_toast_msg();
        StealDealComm stealDealCommRedact = disabled_toast_msg != null ? StealDealComm.ADAPTER.redact(disabled_toast_msg) : null;
        StealDealComm status_comm = stealDealInfo.getStatus_comm();
        StealDealComm stealDealCommRedact2 = status_comm != null ? StealDealComm.ADAPTER.redact(status_comm) : null;
        StealDealComm limit_breach_toast_msg = stealDealInfo.getLimit_breach_toast_msg();
        StealDealComm stealDealCommRedact3 = limit_breach_toast_msg != null ? StealDealComm.ADAPTER.redact(limit_breach_toast_msg) : null;
        ProgressBarStyle progress_bar_style = stealDealInfo.getProgress_bar_style();
        ProgressBarStyle progressBarStyleRedact = progress_bar_style != null ? ProgressBarStyle.ADAPTER.redact(progress_bar_style) : null;
        StealDealComm ready_to_order_toast_msg = stealDealInfo.getReady_to_order_toast_msg();
        return StealDealInfo.a(stealDealInfo, stealDealCommRedact, stealDealCommRedact2, stealDealCommRedact3, progressBarStyleRedact, ready_to_order_toast_msg != null ? StealDealComm.ADAPTER.redact(ready_to_order_toast_msg) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StealDealInfo stealDealInfo = (StealDealInfo) obj;
        reverseProtoWriter.writeBytes(stealDealInfo.unknownFields());
        if (stealDealInfo.getRating_threshold_crossed()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 11, Boolean.valueOf(stealDealInfo.getRating_threshold_crossed()));
        }
        if (stealDealInfo.getCampaign_mov() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 10, Long.valueOf(stealDealInfo.getCampaign_mov()));
        }
        if (stealDealInfo.getMax_allowed_campaign_quantity() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 9, Long.valueOf(stealDealInfo.getMax_allowed_campaign_quantity()));
        }
        if (!Intrinsics.e(stealDealInfo.getPreselect_status(), PreselectStatus.PRESELECT_STATUS_INVALID.INSTANCE)) {
            PreselectStatus.ADAPTER.encodeWithTag(reverseProtoWriter, 8, stealDealInfo.getPreselect_status());
        }
        if (stealDealInfo.getReady_to_order_toast_msg() != null) {
            StealDealComm.ADAPTER.encodeWithTag(reverseProtoWriter, 7, stealDealInfo.getReady_to_order_toast_msg());
        }
        if (stealDealInfo.getProgress_bar_style() != null) {
            ProgressBarStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 6, stealDealInfo.getProgress_bar_style());
        }
        if (stealDealInfo.getLimit_breach_toast_msg() != null) {
            StealDealComm.ADAPTER.encodeWithTag(reverseProtoWriter, 5, stealDealInfo.getLimit_breach_toast_msg());
        }
        if (stealDealInfo.getStatus_comm() != null) {
            StealDealComm.ADAPTER.encodeWithTag(reverseProtoWriter, 4, stealDealInfo.getStatus_comm());
        }
        if (stealDealInfo.getDisabled_toast_msg() != null) {
            StealDealComm.ADAPTER.encodeWithTag(reverseProtoWriter, 3, stealDealInfo.getDisabled_toast_msg());
        }
        if (!Intrinsics.e(stealDealInfo.getStatus(), StealDealStatus.STEAL_DEAL_STATUS_INVALID.INSTANCE)) {
            StealDealStatus.ADAPTER.encodeWithTag(reverseProtoWriter, 2, stealDealInfo.getStatus());
        }
        if (Intrinsics.e(stealDealInfo.getOffer_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stealDealInfo.getOffer_id());
    }
}
