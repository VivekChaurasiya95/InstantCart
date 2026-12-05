package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ml extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Serviceability(zBooleanValue, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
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
        Serviceability serviceability = (Serviceability) obj;
        if (serviceability.getIs_serviceable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(serviceability.getIs_serviceable()));
        }
        if (!Intrinsics.e(serviceability.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, serviceability.getTitle());
        }
        if (!Intrinsics.e(serviceability.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, serviceability.getSubtitle());
        }
        protoWriter.writeBytes(serviceability.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Serviceability serviceability = (Serviceability) obj;
        int iE = serviceability.unknownFields().e();
        if (serviceability.getIs_serviceable()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(serviceability.getIs_serviceable()));
        }
        if (!Intrinsics.e(serviceability.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, serviceability.getTitle());
        }
        return !Intrinsics.e(serviceability.getSubtitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, serviceability.getSubtitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Serviceability.a((Serviceability) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Serviceability serviceability = (Serviceability) obj;
        reverseProtoWriter.writeBytes(serviceability.unknownFields());
        if (!Intrinsics.e(serviceability.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, serviceability.getSubtitle());
        }
        if (!Intrinsics.e(serviceability.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, serviceability.getTitle());
        }
        if (serviceability.getIs_serviceable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(serviceability.getIs_serviceable()));
        }
    }
}
