package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityCharges(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityCharges entityCharges = (EntityCharges) obj;
        if (!Intrinsics.e(entityCharges.getVat(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, entityCharges.getVat());
        }
        if (!Intrinsics.e(entityCharges.getService_charge(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, entityCharges.getService_charge());
        }
        if (!Intrinsics.e(entityCharges.getService_tax(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, entityCharges.getService_tax());
        }
        if (!Intrinsics.e(entityCharges.getGst(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, entityCharges.getGst());
        }
        protoWriter.writeBytes(entityCharges.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityCharges entityCharges = (EntityCharges) obj;
        int iE = entityCharges.unknownFields().e();
        if (!Intrinsics.e(entityCharges.getVat(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, entityCharges.getVat());
        }
        if (!Intrinsics.e(entityCharges.getService_charge(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, entityCharges.getService_charge());
        }
        if (!Intrinsics.e(entityCharges.getService_tax(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, entityCharges.getService_tax());
        }
        return !Intrinsics.e(entityCharges.getGst(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, entityCharges.getGst()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return EntityCharges.a((EntityCharges) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityCharges entityCharges = (EntityCharges) obj;
        reverseProtoWriter.writeBytes(entityCharges.unknownFields());
        if (!Intrinsics.e(entityCharges.getGst(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, entityCharges.getGst());
        }
        if (!Intrinsics.e(entityCharges.getService_tax(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, entityCharges.getService_tax());
        }
        if (!Intrinsics.e(entityCharges.getService_charge(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, entityCharges.getService_charge());
        }
        if (Intrinsics.e(entityCharges.getVat(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, entityCharges.getVat());
    }
}
