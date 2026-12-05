package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class rm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        TooltipInfo tooltipInfoDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StatusCard.PillItems(ctaDecode, strDecode, analyticsDecode, tooltipInfoDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                tooltipInfoDecode = TooltipInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard.PillItems pillItems = (StatusCard.PillItems) obj;
        if (pillItems.getItem_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, pillItems.getItem_cta());
        }
        if (!Intrinsics.e(pillItems.getItem_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, pillItems.getItem_image_id());
        }
        if (pillItems.getItem_analytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, pillItems.getItem_analytics());
        }
        if (pillItems.getItem_tooltip() != null) {
            TooltipInfo.ADAPTER.encodeWithTag(protoWriter, 4, pillItems.getItem_tooltip());
        }
        if (!Intrinsics.e(pillItems.getItem_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, pillItems.getItem_text());
        }
        protoWriter.writeBytes(pillItems.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.PillItems pillItems = (StatusCard.PillItems) obj;
        int iE = pillItems.unknownFields().e();
        if (pillItems.getItem_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(1, pillItems.getItem_cta());
        }
        if (!Intrinsics.e(pillItems.getItem_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, pillItems.getItem_image_id());
        }
        if (pillItems.getItem_analytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(3, pillItems.getItem_analytics());
        }
        if (pillItems.getItem_tooltip() != null) {
            iE += TooltipInfo.ADAPTER.encodedSizeWithTag(4, pillItems.getItem_tooltip());
        }
        return !Intrinsics.e(pillItems.getItem_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, pillItems.getItem_text()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard.PillItems pillItems = (StatusCard.PillItems) obj;
        Cta item_cta = pillItems.getItem_cta();
        Cta ctaRedact = item_cta != null ? Cta.ADAPTER.redact(item_cta) : null;
        Analytics item_analytics = pillItems.getItem_analytics();
        Analytics analyticsRedact = item_analytics != null ? Analytics.ADAPTER.redact(item_analytics) : null;
        TooltipInfo item_tooltip = pillItems.getItem_tooltip();
        return StatusCard.PillItems.a(pillItems, ctaRedact, analyticsRedact, item_tooltip != null ? TooltipInfo.ADAPTER.redact(item_tooltip) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.PillItems pillItems = (StatusCard.PillItems) obj;
        reverseProtoWriter.writeBytes(pillItems.unknownFields());
        if (!Intrinsics.e(pillItems.getItem_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, pillItems.getItem_text());
        }
        if (pillItems.getItem_tooltip() != null) {
            TooltipInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, pillItems.getItem_tooltip());
        }
        if (pillItems.getItem_analytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, pillItems.getItem_analytics());
        }
        if (!Intrinsics.e(pillItems.getItem_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, pillItems.getItem_image_id());
        }
        if (pillItems.getItem_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, pillItems.getItem_cta());
        }
    }
}
