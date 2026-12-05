package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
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
public final class h0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        OverlayResponse.PageName pageNameDecode = OverlayResponse.PageName.PAGE_NAME_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OverlayResponse.PageOverlay(pageNameDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    pageNameDecode = OverlayResponse.PageName.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(OverlayResponse.Overlay.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OverlayResponse.PageOverlay pageOverlay = (OverlayResponse.PageOverlay) obj;
        if (!Intrinsics.e(pageOverlay.getPage(), OverlayResponse.PageName.PAGE_NAME_INVALID.INSTANCE)) {
            OverlayResponse.PageName.ADAPTER.encodeWithTag(protoWriter, 1, pageOverlay.getPage());
        }
        OverlayResponse.Overlay.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, pageOverlay.getOverlays());
        protoWriter.writeBytes(pageOverlay.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OverlayResponse.PageOverlay pageOverlay = (OverlayResponse.PageOverlay) obj;
        int iE = pageOverlay.unknownFields().e();
        if (!Intrinsics.e(pageOverlay.getPage(), OverlayResponse.PageName.PAGE_NAME_INVALID.INSTANCE)) {
            iE += OverlayResponse.PageName.ADAPTER.encodedSizeWithTag(1, pageOverlay.getPage());
        }
        return OverlayResponse.Overlay.ADAPTER.asRepeated().encodedSizeWithTag(2, pageOverlay.getOverlays()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OverlayResponse.PageOverlay pageOverlay = (OverlayResponse.PageOverlay) obj;
        return OverlayResponse.PageOverlay.a(pageOverlay, Internal.m256redactElements(pageOverlay.getOverlays(), OverlayResponse.Overlay.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OverlayResponse.PageOverlay pageOverlay = (OverlayResponse.PageOverlay) obj;
        reverseProtoWriter.writeBytes(pageOverlay.unknownFields());
        OverlayResponse.Overlay.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, pageOverlay.getOverlays());
        if (Intrinsics.e(pageOverlay.getPage(), OverlayResponse.PageName.PAGE_NAME_INVALID.INSTANCE)) {
            return;
        }
        OverlayResponse.PageName.ADAPTER.encodeWithTag(reverseProtoWriter, 1, pageOverlay.getPage());
    }
}
