package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NudgeCta(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(NudgeAction.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NudgeCta nudgeCta = (NudgeCta) obj;
        if (!Intrinsics.e(nudgeCta.getCta_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, nudgeCta.getCta_text());
        }
        NudgeAction.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, nudgeCta.getNudge_actions());
        protoWriter.writeBytes(nudgeCta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NudgeCta nudgeCta = (NudgeCta) obj;
        int iE = nudgeCta.unknownFields().e();
        if (!Intrinsics.e(nudgeCta.getCta_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, nudgeCta.getCta_text());
        }
        return NudgeAction.ADAPTER.asRepeated().encodedSizeWithTag(2, nudgeCta.getNudge_actions()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NudgeCta nudgeCta = (NudgeCta) obj;
        return NudgeCta.a(nudgeCta, Internal.m256redactElements(nudgeCta.getNudge_actions(), NudgeAction.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NudgeCta nudgeCta = (NudgeCta) obj;
        reverseProtoWriter.writeBytes(nudgeCta.unknownFields());
        NudgeAction.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, nudgeCta.getNudge_actions());
        if (Intrinsics.e(nudgeCta.getCta_text(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, nudgeCta.getCta_text());
    }
}
