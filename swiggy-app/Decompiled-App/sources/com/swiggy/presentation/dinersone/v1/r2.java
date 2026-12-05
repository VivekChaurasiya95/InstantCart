package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        String strDecode2 = "";
        CtaAction ctaActionDecode = null;
        Info infoDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ResponseWithCta(iIntValue, strDecode, strDecode2, strDecode3, ctaActionDecode, infoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    ctaActionDecode = CtaAction.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    infoDecode = Info.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ResponseWithCta responseWithCta = (ResponseWithCta) obj;
        if (responseWithCta.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(responseWithCta.getStatus_code()));
        }
        if (!Intrinsics.e(responseWithCta.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, responseWithCta.getStatus_message());
        }
        if (!Intrinsics.e(responseWithCta.getStatus_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, responseWithCta.getStatus_title());
        }
        if (!Intrinsics.e(responseWithCta.getCta_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, responseWithCta.getCta_text());
        }
        if (responseWithCta.getCta_action() != null) {
            CtaAction.ADAPTER.encodeWithTag(protoWriter, 5, responseWithCta.getCta_action());
        }
        if (responseWithCta.getInfo() != null) {
            Info.ADAPTER.encodeWithTag(protoWriter, 6, responseWithCta.getInfo());
        }
        protoWriter.writeBytes(responseWithCta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ResponseWithCta responseWithCta = (ResponseWithCta) obj;
        int iE = responseWithCta.unknownFields().e();
        if (responseWithCta.getStatus_code() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(responseWithCta.getStatus_code()));
        }
        if (!Intrinsics.e(responseWithCta.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, responseWithCta.getStatus_message());
        }
        if (!Intrinsics.e(responseWithCta.getStatus_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, responseWithCta.getStatus_title());
        }
        if (!Intrinsics.e(responseWithCta.getCta_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, responseWithCta.getCta_text());
        }
        if (responseWithCta.getCta_action() != null) {
            iE += CtaAction.ADAPTER.encodedSizeWithTag(5, responseWithCta.getCta_action());
        }
        return responseWithCta.getInfo() != null ? Info.ADAPTER.encodedSizeWithTag(6, responseWithCta.getInfo()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ResponseWithCta responseWithCta = (ResponseWithCta) obj;
        CtaAction cta_action = responseWithCta.getCta_action();
        CtaAction ctaActionRedact = cta_action != null ? CtaAction.ADAPTER.redact(cta_action) : null;
        Info info = responseWithCta.getInfo();
        return ResponseWithCta.a(responseWithCta, ctaActionRedact, info != null ? Info.ADAPTER.redact(info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ResponseWithCta responseWithCta = (ResponseWithCta) obj;
        reverseProtoWriter.writeBytes(responseWithCta.unknownFields());
        if (responseWithCta.getInfo() != null) {
            Info.ADAPTER.encodeWithTag(reverseProtoWriter, 6, responseWithCta.getInfo());
        }
        if (responseWithCta.getCta_action() != null) {
            CtaAction.ADAPTER.encodeWithTag(reverseProtoWriter, 5, responseWithCta.getCta_action());
        }
        if (!Intrinsics.e(responseWithCta.getCta_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, responseWithCta.getCta_text());
        }
        if (!Intrinsics.e(responseWithCta.getStatus_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, responseWithCta.getStatus_title());
        }
        if (!Intrinsics.e(responseWithCta.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, responseWithCta.getStatus_message());
        }
        if (responseWithCta.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(responseWithCta.getStatus_code()));
        }
    }
}
