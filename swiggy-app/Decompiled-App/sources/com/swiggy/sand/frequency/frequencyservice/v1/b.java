package com.swiggy.sand.frequency.frequencyservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        int iIntValue = 0;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityCounterInfo(strDecode, strDecode3, iIntValue, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityCounterInfo entityCounterInfo = (EntityCounterInfo) obj;
        if (!Intrinsics.e(entityCounterInfo.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, entityCounterInfo.getEntity_id());
        }
        if (!Intrinsics.e(entityCounterInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, entityCounterInfo.getEntity_type());
        }
        if (entityCounterInfo.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(entityCounterInfo.getCount()));
        }
        if (!Intrinsics.e(entityCounterInfo.getLast_seen_uj_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, entityCounterInfo.getLast_seen_uj_id());
        }
        protoWriter.writeBytes(entityCounterInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityCounterInfo entityCounterInfo = (EntityCounterInfo) obj;
        int iE = entityCounterInfo.unknownFields().e();
        if (!Intrinsics.e(entityCounterInfo.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, entityCounterInfo.getEntity_id());
        }
        if (!Intrinsics.e(entityCounterInfo.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, entityCounterInfo.getEntity_type());
        }
        if (entityCounterInfo.getCount() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(entityCounterInfo.getCount()));
        }
        return !Intrinsics.e(entityCounterInfo.getLast_seen_uj_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, entityCounterInfo.getLast_seen_uj_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return EntityCounterInfo.a((EntityCounterInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityCounterInfo entityCounterInfo = (EntityCounterInfo) obj;
        reverseProtoWriter.writeBytes(entityCounterInfo.unknownFields());
        if (!Intrinsics.e(entityCounterInfo.getLast_seen_uj_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, entityCounterInfo.getLast_seen_uj_id());
        }
        if (entityCounterInfo.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(entityCounterInfo.getCount()));
        }
        if (!Intrinsics.e(entityCounterInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, entityCounterInfo.getEntity_type());
        }
        if (Intrinsics.e(entityCounterInfo.getEntity_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, entityCounterInfo.getEntity_id());
    }
}
