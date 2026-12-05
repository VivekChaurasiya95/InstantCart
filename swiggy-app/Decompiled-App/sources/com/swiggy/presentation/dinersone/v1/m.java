package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        CtaAction.Meta metaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CtaAction(strDecode, metaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                metaDecode = CtaAction.Meta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CtaAction ctaAction = (CtaAction) obj;
        if (!Intrinsics.e(ctaAction.getAction_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, ctaAction.getAction_type());
        }
        if (ctaAction.getMeta() != null) {
            CtaAction.Meta.ADAPTER.encodeWithTag(protoWriter, 2, ctaAction.getMeta());
        }
        protoWriter.writeBytes(ctaAction.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CtaAction ctaAction = (CtaAction) obj;
        int iE = ctaAction.unknownFields().e();
        if (!Intrinsics.e(ctaAction.getAction_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, ctaAction.getAction_type());
        }
        return ctaAction.getMeta() != null ? CtaAction.Meta.ADAPTER.encodedSizeWithTag(2, ctaAction.getMeta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CtaAction ctaAction = (CtaAction) obj;
        CtaAction.Meta meta = ctaAction.getMeta();
        return CtaAction.a(ctaAction, meta != null ? CtaAction.Meta.ADAPTER.redact(meta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CtaAction ctaAction = (CtaAction) obj;
        reverseProtoWriter.writeBytes(ctaAction.unknownFields());
        if (ctaAction.getMeta() != null) {
            CtaAction.Meta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, ctaAction.getMeta());
        }
        if (Intrinsics.e(ctaAction.getAction_type(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, ctaAction.getAction_type());
    }
}
