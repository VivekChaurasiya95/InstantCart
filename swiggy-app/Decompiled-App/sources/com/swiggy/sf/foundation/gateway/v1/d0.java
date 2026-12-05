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
public final class d0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OverlayResponse(arrayList, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(OverlayResponse.PageOverlay.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OverlayResponse overlayResponse = (OverlayResponse) obj;
        OverlayResponse.PageOverlay.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, overlayResponse.getPage_overlays());
        if (!Intrinsics.e(overlayResponse.getError(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, overlayResponse.getError());
        }
        protoWriter.writeBytes(overlayResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OverlayResponse overlayResponse = (OverlayResponse) obj;
        int iEncodedSizeWithTag = OverlayResponse.PageOverlay.ADAPTER.asRepeated().encodedSizeWithTag(1, overlayResponse.getPage_overlays()) + overlayResponse.unknownFields().e();
        return !Intrinsics.e(overlayResponse.getError(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, overlayResponse.getError()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OverlayResponse overlayResponse = (OverlayResponse) obj;
        return OverlayResponse.a(overlayResponse, Internal.m256redactElements(overlayResponse.getPage_overlays(), OverlayResponse.PageOverlay.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OverlayResponse overlayResponse = (OverlayResponse) obj;
        reverseProtoWriter.writeBytes(overlayResponse.unknownFields());
        if (!Intrinsics.e(overlayResponse.getError(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, overlayResponse.getError());
        }
        OverlayResponse.PageOverlay.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, overlayResponse.getPage_overlays());
    }
}
