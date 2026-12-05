package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        EntityType entityTypeDecode = EntityType.ENTITY_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityCtx(entityTypeDecode, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    entityTypeDecode = EntityType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityCtx entityCtx = (EntityCtx) obj;
        if (!Intrinsics.e(entityCtx.getType(), EntityType.ENTITY_TYPE_INVALID.INSTANCE)) {
            EntityType.ADAPTER.encodeWithTag(protoWriter, 1, entityCtx.getType());
        }
        if (!Intrinsics.e(entityCtx.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, entityCtx.getId());
        }
        if (!Intrinsics.e(entityCtx.getSource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, entityCtx.getSource());
        }
        protoWriter.writeBytes(entityCtx.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityCtx entityCtx = (EntityCtx) obj;
        int iE = entityCtx.unknownFields().e();
        if (!Intrinsics.e(entityCtx.getType(), EntityType.ENTITY_TYPE_INVALID.INSTANCE)) {
            iE += EntityType.ADAPTER.encodedSizeWithTag(1, entityCtx.getType());
        }
        if (!Intrinsics.e(entityCtx.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, entityCtx.getId());
        }
        return !Intrinsics.e(entityCtx.getSource(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, entityCtx.getSource()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return EntityCtx.a((EntityCtx) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityCtx entityCtx = (EntityCtx) obj;
        reverseProtoWriter.writeBytes(entityCtx.unknownFields());
        if (!Intrinsics.e(entityCtx.getSource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, entityCtx.getSource());
        }
        if (!Intrinsics.e(entityCtx.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, entityCtx.getId());
        }
        if (Intrinsics.e(entityCtx.getType(), EntityType.ENTITY_TYPE_INVALID.INSTANCE)) {
            return;
        }
        EntityType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, entityCtx.getType());
    }
}
