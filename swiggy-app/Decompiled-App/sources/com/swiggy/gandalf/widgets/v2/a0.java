package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Asset.AssetStyle assetStyleDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        Analytics analyticsDecode = null;
        Asset.Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Asset(strDecode, iIntValue, iIntValue2, assetStyleDecode, analyticsDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 3:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    assetStyleDecode = Asset.AssetStyle.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    ctaDecode = Asset.Cta.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Asset asset = (Asset) obj;
        if (!Intrinsics.e(asset.getAsset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, asset.getAsset_id());
        }
        if (asset.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(asset.getWidth()));
        }
        if (asset.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(asset.getHeight()));
        }
        if (asset.getStyle() != null) {
            Asset.AssetStyle.ADAPTER.encodeWithTag(protoWriter, 4, asset.getStyle());
        }
        if (asset.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, asset.getAnalytics());
        }
        if (asset.getCta() != null) {
            Asset.Cta.ADAPTER.encodeWithTag(protoWriter, 6, asset.getCta());
        }
        protoWriter.writeBytes(asset.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Asset asset = (Asset) obj;
        int iE = asset.unknownFields().e();
        if (!Intrinsics.e(asset.getAsset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, asset.getAsset_id());
        }
        if (asset.getWidth() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(asset.getWidth()));
        }
        if (asset.getHeight() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(asset.getHeight()));
        }
        if (asset.getStyle() != null) {
            iE += Asset.AssetStyle.ADAPTER.encodedSizeWithTag(4, asset.getStyle());
        }
        if (asset.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(5, asset.getAnalytics());
        }
        return asset.getCta() != null ? Asset.Cta.ADAPTER.encodedSizeWithTag(6, asset.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Asset asset = (Asset) obj;
        Asset.AssetStyle style = asset.getStyle();
        Asset.AssetStyle assetStyleRedact = style != null ? Asset.AssetStyle.ADAPTER.redact(style) : null;
        Analytics analytics = asset.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Asset.Cta cta = asset.getCta();
        return Asset.a(asset, assetStyleRedact, analyticsRedact, cta != null ? Asset.Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Asset asset = (Asset) obj;
        reverseProtoWriter.writeBytes(asset.unknownFields());
        if (asset.getCta() != null) {
            Asset.Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, asset.getCta());
        }
        if (asset.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, asset.getAnalytics());
        }
        if (asset.getStyle() != null) {
            Asset.AssetStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, asset.getStyle());
        }
        if (asset.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(asset.getHeight()));
        }
        if (asset.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(asset.getWidth()));
        }
        if (Intrinsics.e(asset.getAsset_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, asset.getAsset_id());
    }
}
