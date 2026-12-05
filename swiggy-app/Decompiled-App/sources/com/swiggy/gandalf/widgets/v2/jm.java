package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class jm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        float fFloatValue = 0.0f;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        TooltipInfo tooltipInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StatusCard.ChestOfDrawerItem(strDecode, strDecode2, strDecode3, zBooleanValue, tooltipInfoDecode, ctaDecode, analyticsDecode, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    tooltipInfoDecode = TooltipInfo.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard.ChestOfDrawerItem chestOfDrawerItem = (StatusCard.ChestOfDrawerItem) obj;
        if (!Intrinsics.e(chestOfDrawerItem.getItem_start_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, chestOfDrawerItem.getItem_start_image_id());
        }
        if (!Intrinsics.e(chestOfDrawerItem.getItem_end_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, chestOfDrawerItem.getItem_end_image_id());
        }
        if (!Intrinsics.e(chestOfDrawerItem.getItem_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, chestOfDrawerItem.getItem_text());
        }
        if (chestOfDrawerItem.getItem_state_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(chestOfDrawerItem.getItem_state_disabled()));
        }
        if (chestOfDrawerItem.getItem_tooltip_info() != null) {
            TooltipInfo.ADAPTER.encodeWithTag(protoWriter, 5, chestOfDrawerItem.getItem_tooltip_info());
        }
        if (chestOfDrawerItem.getItem_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 6, chestOfDrawerItem.getItem_cta());
        }
        if (chestOfDrawerItem.getItem_analytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 7, chestOfDrawerItem.getItem_analytics());
        }
        if (!Float.valueOf(chestOfDrawerItem.getItem_weight()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 8, Float.valueOf(chestOfDrawerItem.getItem_weight()));
        }
        protoWriter.writeBytes(chestOfDrawerItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.ChestOfDrawerItem chestOfDrawerItem = (StatusCard.ChestOfDrawerItem) obj;
        int iE = chestOfDrawerItem.unknownFields().e();
        if (!Intrinsics.e(chestOfDrawerItem.getItem_start_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, chestOfDrawerItem.getItem_start_image_id());
        }
        if (!Intrinsics.e(chestOfDrawerItem.getItem_end_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, chestOfDrawerItem.getItem_end_image_id());
        }
        if (!Intrinsics.e(chestOfDrawerItem.getItem_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, chestOfDrawerItem.getItem_text());
        }
        if (chestOfDrawerItem.getItem_state_disabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(chestOfDrawerItem.getItem_state_disabled()));
        }
        if (chestOfDrawerItem.getItem_tooltip_info() != null) {
            iE += TooltipInfo.ADAPTER.encodedSizeWithTag(5, chestOfDrawerItem.getItem_tooltip_info());
        }
        if (chestOfDrawerItem.getItem_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(6, chestOfDrawerItem.getItem_cta());
        }
        if (chestOfDrawerItem.getItem_analytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(7, chestOfDrawerItem.getItem_analytics());
        }
        return !Float.valueOf(chestOfDrawerItem.getItem_weight()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(8, Float.valueOf(chestOfDrawerItem.getItem_weight())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard.ChestOfDrawerItem chestOfDrawerItem = (StatusCard.ChestOfDrawerItem) obj;
        TooltipInfo item_tooltip_info = chestOfDrawerItem.getItem_tooltip_info();
        TooltipInfo tooltipInfoRedact = item_tooltip_info != null ? TooltipInfo.ADAPTER.redact(item_tooltip_info) : null;
        Cta item_cta = chestOfDrawerItem.getItem_cta();
        Cta ctaRedact = item_cta != null ? Cta.ADAPTER.redact(item_cta) : null;
        Analytics item_analytics = chestOfDrawerItem.getItem_analytics();
        return StatusCard.ChestOfDrawerItem.a(chestOfDrawerItem, tooltipInfoRedact, ctaRedact, item_analytics != null ? Analytics.ADAPTER.redact(item_analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.ChestOfDrawerItem chestOfDrawerItem = (StatusCard.ChestOfDrawerItem) obj;
        reverseProtoWriter.writeBytes(chestOfDrawerItem.unknownFields());
        if (!Float.valueOf(chestOfDrawerItem.getItem_weight()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 8, Float.valueOf(chestOfDrawerItem.getItem_weight()));
        }
        if (chestOfDrawerItem.getItem_analytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 7, chestOfDrawerItem.getItem_analytics());
        }
        if (chestOfDrawerItem.getItem_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, chestOfDrawerItem.getItem_cta());
        }
        if (chestOfDrawerItem.getItem_tooltip_info() != null) {
            TooltipInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, chestOfDrawerItem.getItem_tooltip_info());
        }
        if (chestOfDrawerItem.getItem_state_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(chestOfDrawerItem.getItem_state_disabled()));
        }
        if (!Intrinsics.e(chestOfDrawerItem.getItem_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, chestOfDrawerItem.getItem_text());
        }
        if (!Intrinsics.e(chestOfDrawerItem.getItem_end_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, chestOfDrawerItem.getItem_end_image_id());
        }
        if (Intrinsics.e(chestOfDrawerItem.getItem_start_image_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, chestOfDrawerItem.getItem_start_image_id());
    }
}
