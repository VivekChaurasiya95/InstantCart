package com.swiggy.sand.frequency.frequencyservice.v1;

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
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        boolean zBooleanValue = false;
        int iIntValue = 0;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityCap(strDecode, strDecode3, zBooleanValue, iIntValue, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 4) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityCap entityCap = (EntityCap) obj;
        if (!Intrinsics.e(entityCap.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, entityCap.getEntity_id());
        }
        if (!Intrinsics.e(entityCap.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, entityCap.getEntity_type());
        }
        if (entityCap.getThreshold_reached()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(entityCap.getThreshold_reached()));
        }
        if (entityCap.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(entityCap.getCount()));
        }
        if (!Intrinsics.e(entityCap.getLast_seen_timestamp(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, entityCap.getLast_seen_timestamp());
        }
        protoWriter.writeBytes(entityCap.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityCap entityCap = (EntityCap) obj;
        int iE = entityCap.unknownFields().e();
        if (!Intrinsics.e(entityCap.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, entityCap.getEntity_id());
        }
        if (!Intrinsics.e(entityCap.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, entityCap.getEntity_type());
        }
        if (entityCap.getThreshold_reached()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(entityCap.getThreshold_reached()));
        }
        if (entityCap.getCount() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(entityCap.getCount()));
        }
        return !Intrinsics.e(entityCap.getLast_seen_timestamp(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, entityCap.getLast_seen_timestamp()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return EntityCap.a((EntityCap) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityCap entityCap = (EntityCap) obj;
        reverseProtoWriter.writeBytes(entityCap.unknownFields());
        if (!Intrinsics.e(entityCap.getLast_seen_timestamp(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, entityCap.getLast_seen_timestamp());
        }
        if (entityCap.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(entityCap.getCount()));
        }
        if (entityCap.getThreshold_reached()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(entityCap.getThreshold_reached()));
        }
        if (!Intrinsics.e(entityCap.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, entityCap.getEntity_type());
        }
        if (Intrinsics.e(entityCap.getEntity_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, entityCap.getEntity_id());
    }
}
