package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Card;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        OverlayResponse.OverlayName overlayNameDecode = OverlayResponse.OverlayName.OVERLAY_NAME_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OverlayResponse.Overlay(overlayNameDecode, iIntValue, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    overlayNameDecode = OverlayResponse.OverlayName.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(Card.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OverlayResponse.Overlay overlay = (OverlayResponse.Overlay) obj;
        if (!Intrinsics.e(overlay.getName(), OverlayResponse.OverlayName.OVERLAY_NAME_INVALID.INSTANCE)) {
            OverlayResponse.OverlayName.ADAPTER.encodeWithTag(protoWriter, 1, overlay.getName());
        }
        if (overlay.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(overlay.getPriority()));
        }
        Card.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, overlay.getCards());
        protoWriter.writeBytes(overlay.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OverlayResponse.Overlay overlay = (OverlayResponse.Overlay) obj;
        int iE = overlay.unknownFields().e();
        if (!Intrinsics.e(overlay.getName(), OverlayResponse.OverlayName.OVERLAY_NAME_INVALID.INSTANCE)) {
            iE += OverlayResponse.OverlayName.ADAPTER.encodedSizeWithTag(1, overlay.getName());
        }
        if (overlay.getPriority() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(overlay.getPriority()));
        }
        return Card.ADAPTER.asRepeated().encodedSizeWithTag(3, overlay.getCards()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OverlayResponse.Overlay overlay = (OverlayResponse.Overlay) obj;
        return OverlayResponse.Overlay.a(overlay, Internal.m256redactElements(overlay.getCards(), Card.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OverlayResponse.Overlay overlay = (OverlayResponse.Overlay) obj;
        reverseProtoWriter.writeBytes(overlay.unknownFields());
        Card.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, overlay.getCards());
        if (overlay.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(overlay.getPriority()));
        }
        if (Intrinsics.e(overlay.getName(), OverlayResponse.OverlayName.OVERLAY_NAME_INVALID.INSTANCE)) {
            return;
        }
        OverlayResponse.OverlayName.ADAPTER.encodeWithTag(reverseProtoWriter, 1, overlay.getName());
    }
}
