package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class hb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        SkuInfo skuInfoDecode = null;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Sku(skuInfoDecode, ctaDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                skuInfoDecode = SkuInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Sku sku = (Sku) obj;
        if (sku.getInfo() != null) {
            SkuInfo.ADAPTER.encodeWithTag(protoWriter, 1, sku.getInfo());
        }
        if (sku.getPrimary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, sku.getPrimary_cta());
        }
        if (sku.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, sku.getAnalytics());
        }
        protoWriter.writeBytes(sku.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Sku sku = (Sku) obj;
        int iE = sku.unknownFields().e();
        if (sku.getInfo() != null) {
            iE += SkuInfo.ADAPTER.encodedSizeWithTag(1, sku.getInfo());
        }
        if (sku.getPrimary_cta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(2, sku.getPrimary_cta());
        }
        return sku.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(3, sku.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Sku sku = (Sku) obj;
        SkuInfo info = sku.getInfo();
        SkuInfo skuInfoRedact = info != null ? SkuInfo.ADAPTER.redact(info) : null;
        Cta primary_cta = sku.getPrimary_cta();
        Cta ctaRedact = primary_cta != null ? Cta.ADAPTER.redact(primary_cta) : null;
        Analytics analytics = sku.getAnalytics();
        return new Sku(skuInfoRedact, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Sku sku = (Sku) obj;
        reverseProtoWriter.writeBytes(sku.unknownFields());
        if (sku.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, sku.getAnalytics());
        }
        if (sku.getPrimary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, sku.getPrimary_cta());
        }
        if (sku.getInfo() != null) {
            SkuInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, sku.getInfo());
        }
    }
}
