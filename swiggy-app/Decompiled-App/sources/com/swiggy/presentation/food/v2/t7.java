package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OOSTile(strDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OOSTile oOSTile = (OOSTile) obj;
        if (!Intrinsics.e(oOSTile.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, oOSTile.getIcon_id());
        }
        if (oOSTile.getIs_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(oOSTile.getIs_enabled()));
        }
        protoWriter.writeBytes(oOSTile.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OOSTile oOSTile = (OOSTile) obj;
        int iE = oOSTile.unknownFields().e();
        if (!Intrinsics.e(oOSTile.getIcon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, oOSTile.getIcon_id());
        }
        return oOSTile.getIs_enabled() ? ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(oOSTile.getIs_enabled())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OOSTile.a((OOSTile) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OOSTile oOSTile = (OOSTile) obj;
        reverseProtoWriter.writeBytes(oOSTile.unknownFields());
        if (oOSTile.getIs_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(oOSTile.getIs_enabled()));
        }
        if (Intrinsics.e(oOSTile.getIcon_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, oOSTile.getIcon_id());
    }
}
