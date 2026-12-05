package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CreativeType creativeTypeDecode = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LotteInfoLayoutCard.LotteStyle lotteStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AssetConfig(strDecode, creativeTypeDecode, lotteStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                lotteStyleDecode = LotteInfoLayoutCard.LotteStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AssetConfig assetConfig = (AssetConfig) obj;
        if (!Intrinsics.e(assetConfig.getAsset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, assetConfig.getAsset_id());
        }
        if (!Intrinsics.e(assetConfig.getAsset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 2, assetConfig.getAsset_media_type());
        }
        if (assetConfig.getLotte_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(protoWriter, 3, assetConfig.getLotte_style());
        }
        protoWriter.writeBytes(assetConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AssetConfig assetConfig = (AssetConfig) obj;
        int iE = assetConfig.unknownFields().e();
        if (!Intrinsics.e(assetConfig.getAsset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, assetConfig.getAsset_id());
        }
        if (!Intrinsics.e(assetConfig.getAsset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += CreativeType.ADAPTER.encodedSizeWithTag(2, assetConfig.getAsset_media_type());
        }
        return assetConfig.getLotte_style() != null ? LotteInfoLayoutCard.LotteStyle.ADAPTER.encodedSizeWithTag(3, assetConfig.getLotte_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AssetConfig assetConfig = (AssetConfig) obj;
        LotteInfoLayoutCard.LotteStyle lotte_style = assetConfig.getLotte_style();
        return AssetConfig.a(assetConfig, lotte_style != null ? LotteInfoLayoutCard.LotteStyle.ADAPTER.redact(lotte_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AssetConfig assetConfig = (AssetConfig) obj;
        reverseProtoWriter.writeBytes(assetConfig.unknownFields());
        if (assetConfig.getLotte_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, assetConfig.getLotte_style());
        }
        if (!Intrinsics.e(assetConfig.getAsset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, assetConfig.getAsset_media_type());
        }
        if (Intrinsics.e(assetConfig.getAsset_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, assetConfig.getAsset_id());
    }
}
