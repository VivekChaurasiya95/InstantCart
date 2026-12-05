package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AssociatedParams(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        AssociatedParams associatedParams = (AssociatedParams) obj;
        if (!Intrinsics.e(associatedParams.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, associatedParams.getId());
        }
        if (!Intrinsics.e(associatedParams.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, associatedParams.getValue_());
        }
        protoWriter.writeBytes(associatedParams.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AssociatedParams associatedParams = (AssociatedParams) obj;
        int iE = associatedParams.unknownFields().e();
        if (!Intrinsics.e(associatedParams.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, associatedParams.getId());
        }
        return !Intrinsics.e(associatedParams.getValue_(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, associatedParams.getValue_()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AssociatedParams.a((AssociatedParams) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AssociatedParams associatedParams = (AssociatedParams) obj;
        reverseProtoWriter.writeBytes(associatedParams.unknownFields());
        if (!Intrinsics.e(associatedParams.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, associatedParams.getValue_());
        }
        if (Intrinsics.e(associatedParams.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, associatedParams.getId());
    }
}
