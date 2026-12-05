package com.swiggy.ugc.rnr.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Entity.EntityType.ENTITY_TYPE_INVALID entity_type_invalid = Entity.EntityType.ENTITY_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        Entity.InstamartInfo instamartInfoDecode = null;
        RatingDisposition ratingDispositionDecode = null;
        Entity.EntityType entityTypeDecode = entity_type_invalid;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Entity(strDecode3, entityTypeDecode, strDecode, strDecode2, instamartInfoDecode, ratingDispositionDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    try {
                        entityTypeDecode = Entity.EntityType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    instamartInfoDecode = Entity.InstamartInfo.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    ratingDispositionDecode = RatingDisposition.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Entity entity = (Entity) obj;
        if (!Intrinsics.e(entity.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, entity.getEntity_id());
        }
        if (!Intrinsics.e(entity.getEntity_type(), Entity.EntityType.ENTITY_TYPE_INVALID.INSTANCE)) {
            Entity.EntityType.ADAPTER.encodeWithTag(protoWriter, 2, entity.getEntity_type());
        }
        if (!Intrinsics.e(entity.getEntity_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, entity.getEntity_name());
        }
        if (!Intrinsics.e(entity.getEntity_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, entity.getEntity_icon());
        }
        if (entity.getInstamart_info() != null) {
            Entity.InstamartInfo.ADAPTER.encodeWithTag(protoWriter, 5, entity.getInstamart_info());
        }
        if (entity.getRating_disposition() != null) {
            RatingDisposition.ADAPTER.encodeWithTag(protoWriter, 6, entity.getRating_disposition());
        }
        protoWriter.writeBytes(entity.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Entity entity = (Entity) obj;
        int iE = entity.unknownFields().e();
        if (!Intrinsics.e(entity.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, entity.getEntity_id());
        }
        if (!Intrinsics.e(entity.getEntity_type(), Entity.EntityType.ENTITY_TYPE_INVALID.INSTANCE)) {
            iE += Entity.EntityType.ADAPTER.encodedSizeWithTag(2, entity.getEntity_type());
        }
        if (!Intrinsics.e(entity.getEntity_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, entity.getEntity_name());
        }
        if (!Intrinsics.e(entity.getEntity_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, entity.getEntity_icon());
        }
        if (entity.getInstamart_info() != null) {
            iE += Entity.InstamartInfo.ADAPTER.encodedSizeWithTag(5, entity.getInstamart_info());
        }
        return entity.getRating_disposition() != null ? RatingDisposition.ADAPTER.encodedSizeWithTag(6, entity.getRating_disposition()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Entity entity = (Entity) obj;
        Entity.InstamartInfo instamart_info = entity.getInstamart_info();
        Entity.InstamartInfo instamartInfoRedact = instamart_info != null ? Entity.InstamartInfo.ADAPTER.redact(instamart_info) : null;
        RatingDisposition rating_disposition = entity.getRating_disposition();
        return Entity.a(entity, instamartInfoRedact, rating_disposition != null ? RatingDisposition.ADAPTER.redact(rating_disposition) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Entity entity = (Entity) obj;
        reverseProtoWriter.writeBytes(entity.unknownFields());
        if (entity.getRating_disposition() != null) {
            RatingDisposition.ADAPTER.encodeWithTag(reverseProtoWriter, 6, entity.getRating_disposition());
        }
        if (entity.getInstamart_info() != null) {
            Entity.InstamartInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, entity.getInstamart_info());
        }
        if (!Intrinsics.e(entity.getEntity_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, entity.getEntity_icon());
        }
        if (!Intrinsics.e(entity.getEntity_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, entity.getEntity_name());
        }
        if (!Intrinsics.e(entity.getEntity_type(), Entity.EntityType.ENTITY_TYPE_INVALID.INSTANCE)) {
            Entity.EntityType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, entity.getEntity_type());
        }
        if (Intrinsics.e(entity.getEntity_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, entity.getEntity_id());
    }
}
