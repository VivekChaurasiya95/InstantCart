package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends ProtoAdapter {
    public c0(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.sf.foundation.gateway.v1.OverlayPollingRequest", syntax, (Object) null, "swiggy/sf/foundation/gateway/v1/overlay_polling_request.proto");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OverlayPollingRequest(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(TrackCroutonRequest.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OverlayPollingRequest overlayPollingRequest = (OverlayPollingRequest) obj;
        TrackCroutonRequest.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, overlayPollingRequest.getTrack_crouton_requests());
        protoWriter.writeBytes(overlayPollingRequest.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OverlayPollingRequest overlayPollingRequest = (OverlayPollingRequest) obj;
        return TrackCroutonRequest.ADAPTER.asRepeated().encodedSizeWithTag(1, overlayPollingRequest.getTrack_crouton_requests()) + overlayPollingRequest.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new OverlayPollingRequest(Internal.m256redactElements(((OverlayPollingRequest) obj).getTrack_crouton_requests(), TrackCroutonRequest.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OverlayPollingRequest overlayPollingRequest = (OverlayPollingRequest) obj;
        reverseProtoWriter.writeBytes(overlayPollingRequest.unknownFields());
        TrackCroutonRequest.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, overlayPollingRequest.getTrack_crouton_requests());
    }
}
