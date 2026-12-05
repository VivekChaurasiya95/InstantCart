package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.ugc.rnr.v1.Entity;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Entity entityDecode = null;
        ReviewInfo reviewInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MetaEntity(entityDecode, reviewInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                entityDecode = Entity.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                reviewInfoDecode = ReviewInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MetaEntity metaEntity = (MetaEntity) obj;
        if (metaEntity.getEntity_info() != null) {
            Entity.ADAPTER.encodeWithTag(protoWriter, 1, metaEntity.getEntity_info());
        }
        if (metaEntity.getReview_info() != null) {
            ReviewInfo.ADAPTER.encodeWithTag(protoWriter, 2, metaEntity.getReview_info());
        }
        protoWriter.writeBytes(metaEntity.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MetaEntity metaEntity = (MetaEntity) obj;
        int iE = metaEntity.unknownFields().e();
        if (metaEntity.getEntity_info() != null) {
            iE += Entity.ADAPTER.encodedSizeWithTag(1, metaEntity.getEntity_info());
        }
        return metaEntity.getReview_info() != null ? ReviewInfo.ADAPTER.encodedSizeWithTag(2, metaEntity.getReview_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MetaEntity metaEntity = (MetaEntity) obj;
        Entity entity_info = metaEntity.getEntity_info();
        Entity entityRedact = entity_info != null ? Entity.ADAPTER.redact(entity_info) : null;
        ReviewInfo review_info = metaEntity.getReview_info();
        return new MetaEntity(entityRedact, review_info != null ? ReviewInfo.ADAPTER.redact(review_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MetaEntity metaEntity = (MetaEntity) obj;
        reverseProtoWriter.writeBytes(metaEntity.unknownFields());
        if (metaEntity.getReview_info() != null) {
            ReviewInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, metaEntity.getReview_info());
        }
        if (metaEntity.getEntity_info() != null) {
            Entity.ADAPTER.encodeWithTag(reverseProtoWriter, 1, metaEntity.getEntity_info());
        }
    }
}
