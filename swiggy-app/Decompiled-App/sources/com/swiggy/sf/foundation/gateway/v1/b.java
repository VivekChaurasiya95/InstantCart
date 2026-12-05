package com.swiggy.sf.foundation.gateway.v1;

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
        Params paramsDecode = null;
        String strDecode = "";
        long jLongValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ABExperimentResult(jLongValue, paramsDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 2) {
                paramsDecode = Params.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ABExperimentResult aBExperimentResult = (ABExperimentResult) obj;
        if (aBExperimentResult.getId() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(aBExperimentResult.getId()));
        }
        if (aBExperimentResult.getParams() != null) {
            Params.ADAPTER.encodeWithTag(protoWriter, 2, aBExperimentResult.getParams());
        }
        if (!Intrinsics.e(aBExperimentResult.getError(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, aBExperimentResult.getError());
        }
        protoWriter.writeBytes(aBExperimentResult.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ABExperimentResult aBExperimentResult = (ABExperimentResult) obj;
        int iE = aBExperimentResult.unknownFields().e();
        if (aBExperimentResult.getId() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(aBExperimentResult.getId()));
        }
        if (aBExperimentResult.getParams() != null) {
            iE += Params.ADAPTER.encodedSizeWithTag(2, aBExperimentResult.getParams());
        }
        return !Intrinsics.e(aBExperimentResult.getError(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, aBExperimentResult.getError()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ABExperimentResult aBExperimentResult = (ABExperimentResult) obj;
        Params params = aBExperimentResult.getParams();
        return ABExperimentResult.a(aBExperimentResult, params != null ? Params.ADAPTER.redact(params) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ABExperimentResult aBExperimentResult = (ABExperimentResult) obj;
        reverseProtoWriter.writeBytes(aBExperimentResult.unknownFields());
        if (!Intrinsics.e(aBExperimentResult.getError(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, aBExperimentResult.getError());
        }
        if (aBExperimentResult.getParams() != null) {
            Params.ADAPTER.encodeWithTag(reverseProtoWriter, 2, aBExperimentResult.getParams());
        }
        if (aBExperimentResult.getId() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(aBExperimentResult.getId()));
        }
    }
}
