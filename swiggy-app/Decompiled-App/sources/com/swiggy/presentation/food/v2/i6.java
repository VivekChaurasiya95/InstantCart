package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        PreorderMeta preorderMetaDecode = null;
        LootMetaInfo.Offer offerDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LootMetaInfo(preorderMetaDecode, offerDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                preorderMetaDecode = PreorderMeta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                offerDecode = LootMetaInfo.Offer.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LootMetaInfo lootMetaInfo = (LootMetaInfo) obj;
        if (lootMetaInfo.getPreorder_meta() != null) {
            PreorderMeta.ADAPTER.encodeWithTag(protoWriter, 1, lootMetaInfo.getPreorder_meta());
        }
        if (lootMetaInfo.getOffer() != null) {
            LootMetaInfo.Offer.ADAPTER.encodeWithTag(protoWriter, 2, lootMetaInfo.getOffer());
        }
        protoWriter.writeBytes(lootMetaInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LootMetaInfo lootMetaInfo = (LootMetaInfo) obj;
        int iE = lootMetaInfo.unknownFields().e();
        if (lootMetaInfo.getPreorder_meta() != null) {
            iE += PreorderMeta.ADAPTER.encodedSizeWithTag(1, lootMetaInfo.getPreorder_meta());
        }
        return lootMetaInfo.getOffer() != null ? LootMetaInfo.Offer.ADAPTER.encodedSizeWithTag(2, lootMetaInfo.getOffer()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LootMetaInfo lootMetaInfo = (LootMetaInfo) obj;
        PreorderMeta preorder_meta = lootMetaInfo.getPreorder_meta();
        PreorderMeta preorderMetaRedact = preorder_meta != null ? PreorderMeta.ADAPTER.redact(preorder_meta) : null;
        LootMetaInfo.Offer offer = lootMetaInfo.getOffer();
        return new LootMetaInfo(preorderMetaRedact, offer != null ? LootMetaInfo.Offer.ADAPTER.redact(offer) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LootMetaInfo lootMetaInfo = (LootMetaInfo) obj;
        reverseProtoWriter.writeBytes(lootMetaInfo.unknownFields());
        if (lootMetaInfo.getOffer() != null) {
            LootMetaInfo.Offer.ADAPTER.encodeWithTag(reverseProtoWriter, 2, lootMetaInfo.getOffer());
        }
        if (lootMetaInfo.getPreorder_meta() != null) {
            PreorderMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, lootMetaInfo.getPreorder_meta());
        }
    }
}
