package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        DineoutCta dineoutCtaDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ErrorInfo(strDecode, strDecode3, strDecode2, dineoutCtaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                dineoutCtaDecode = DineoutCta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ErrorInfo errorInfo = (ErrorInfo) obj;
        if (!Intrinsics.e(errorInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, errorInfo.getImage_id());
        }
        if (!Intrinsics.e(errorInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, errorInfo.getTitle());
        }
        if (!Intrinsics.e(errorInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, errorInfo.getDescription());
        }
        if (errorInfo.getCta() != null) {
            DineoutCta.ADAPTER.encodeWithTag(protoWriter, 4, errorInfo.getCta());
        }
        protoWriter.writeBytes(errorInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ErrorInfo errorInfo = (ErrorInfo) obj;
        int iE = errorInfo.unknownFields().e();
        if (!Intrinsics.e(errorInfo.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, errorInfo.getImage_id());
        }
        if (!Intrinsics.e(errorInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, errorInfo.getTitle());
        }
        if (!Intrinsics.e(errorInfo.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, errorInfo.getDescription());
        }
        return errorInfo.getCta() != null ? DineoutCta.ADAPTER.encodedSizeWithTag(4, errorInfo.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ErrorInfo errorInfo = (ErrorInfo) obj;
        DineoutCta cta = errorInfo.getCta();
        return ErrorInfo.a(errorInfo, cta != null ? DineoutCta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ErrorInfo errorInfo = (ErrorInfo) obj;
        reverseProtoWriter.writeBytes(errorInfo.unknownFields());
        if (errorInfo.getCta() != null) {
            DineoutCta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, errorInfo.getCta());
        }
        if (!Intrinsics.e(errorInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, errorInfo.getDescription());
        }
        if (!Intrinsics.e(errorInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, errorInfo.getTitle());
        }
        if (Intrinsics.e(errorInfo.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, errorInfo.getImage_id());
    }
}
