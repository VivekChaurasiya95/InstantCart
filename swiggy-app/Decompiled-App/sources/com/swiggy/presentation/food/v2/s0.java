package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        Cta ctaDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Callout(strDecode, strDecode3, strDecode2, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Callout callout = (Callout) obj;
        if (!Intrinsics.e(callout.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, callout.getIcon());
        }
        if (!Intrinsics.e(callout.getHeading(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, callout.getHeading());
        }
        if (!Intrinsics.e(callout.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, callout.getDescription());
        }
        if (callout.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, callout.getCta());
        }
        protoWriter.writeBytes(callout.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Callout callout = (Callout) obj;
        int iE = callout.unknownFields().e();
        if (!Intrinsics.e(callout.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, callout.getIcon());
        }
        if (!Intrinsics.e(callout.getHeading(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, callout.getHeading());
        }
        if (!Intrinsics.e(callout.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, callout.getDescription());
        }
        return callout.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(4, callout.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Callout callout = (Callout) obj;
        Cta cta = callout.getCta();
        return Callout.a(callout, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Callout callout = (Callout) obj;
        reverseProtoWriter.writeBytes(callout.unknownFields());
        if (callout.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, callout.getCta());
        }
        if (!Intrinsics.e(callout.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, callout.getDescription());
        }
        if (!Intrinsics.e(callout.getHeading(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, callout.getHeading());
        }
        if (Intrinsics.e(callout.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, callout.getIcon());
    }
}
