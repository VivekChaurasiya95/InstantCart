package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        NudgeCta nudgeCtaDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NudgeInfo(strDecode, strDecode3, strDecode2, nudgeCtaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                nudgeCtaDecode = NudgeCta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NudgeInfo nudgeInfo = (NudgeInfo) obj;
        if (!Intrinsics.e(nudgeInfo.getBody(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, nudgeInfo.getBody());
        }
        if (!Intrinsics.e(nudgeInfo.getImg(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, nudgeInfo.getImg());
        }
        if (!Intrinsics.e(nudgeInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, nudgeInfo.getTitle());
        }
        if (nudgeInfo.getCta_primary() != null) {
            NudgeCta.ADAPTER.encodeWithTag(protoWriter, 4, nudgeInfo.getCta_primary());
        }
        protoWriter.writeBytes(nudgeInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NudgeInfo nudgeInfo = (NudgeInfo) obj;
        int iE = nudgeInfo.unknownFields().e();
        if (!Intrinsics.e(nudgeInfo.getBody(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, nudgeInfo.getBody());
        }
        if (!Intrinsics.e(nudgeInfo.getImg(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, nudgeInfo.getImg());
        }
        if (!Intrinsics.e(nudgeInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, nudgeInfo.getTitle());
        }
        return nudgeInfo.getCta_primary() != null ? NudgeCta.ADAPTER.encodedSizeWithTag(4, nudgeInfo.getCta_primary()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NudgeInfo nudgeInfo = (NudgeInfo) obj;
        NudgeCta cta_primary = nudgeInfo.getCta_primary();
        return NudgeInfo.a(nudgeInfo, cta_primary != null ? NudgeCta.ADAPTER.redact(cta_primary) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NudgeInfo nudgeInfo = (NudgeInfo) obj;
        reverseProtoWriter.writeBytes(nudgeInfo.unknownFields());
        if (nudgeInfo.getCta_primary() != null) {
            NudgeCta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, nudgeInfo.getCta_primary());
        }
        if (!Intrinsics.e(nudgeInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, nudgeInfo.getTitle());
        }
        if (!Intrinsics.e(nudgeInfo.getImg(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, nudgeInfo.getImg());
        }
        if (Intrinsics.e(nudgeInfo.getBody(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, nudgeInfo.getBody());
    }
}
