package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NudgeAction(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NudgeAction nudgeAction = (NudgeAction) obj;
        if (!Intrinsics.e(nudgeAction.getSuggested_value(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, nudgeAction.getSuggested_value());
        }
        if (!Intrinsics.e(nudgeAction.getTarget_field(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, nudgeAction.getTarget_field());
        }
        if (!Intrinsics.e(nudgeAction.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, nudgeAction.getType());
        }
        protoWriter.writeBytes(nudgeAction.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NudgeAction nudgeAction = (NudgeAction) obj;
        int iE = nudgeAction.unknownFields().e();
        if (!Intrinsics.e(nudgeAction.getSuggested_value(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, nudgeAction.getSuggested_value());
        }
        if (!Intrinsics.e(nudgeAction.getTarget_field(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, nudgeAction.getTarget_field());
        }
        return !Intrinsics.e(nudgeAction.getType(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, nudgeAction.getType()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return NudgeAction.a((NudgeAction) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NudgeAction nudgeAction = (NudgeAction) obj;
        reverseProtoWriter.writeBytes(nudgeAction.unknownFields());
        if (!Intrinsics.e(nudgeAction.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, nudgeAction.getType());
        }
        if (!Intrinsics.e(nudgeAction.getTarget_field(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, nudgeAction.getTarget_field());
        }
        if (Intrinsics.e(nudgeAction.getSuggested_value(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, nudgeAction.getSuggested_value());
    }
}
