package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TowerInfo(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TowerInfo towerInfo = (TowerInfo) obj;
        if (!Intrinsics.e(towerInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, towerInfo.getId());
        }
        if (!Intrinsics.e(towerInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, towerInfo.getName());
        }
        protoWriter.writeBytes(towerInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TowerInfo towerInfo = (TowerInfo) obj;
        int iE = towerInfo.unknownFields().e();
        if (!Intrinsics.e(towerInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, towerInfo.getId());
        }
        return !Intrinsics.e(towerInfo.getName(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, towerInfo.getName()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TowerInfo.a((TowerInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TowerInfo towerInfo = (TowerInfo) obj;
        reverseProtoWriter.writeBytes(towerInfo.unknownFields());
        if (!Intrinsics.e(towerInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, towerInfo.getName());
        }
        if (Intrinsics.e(towerInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, towerInfo.getId());
    }
}
