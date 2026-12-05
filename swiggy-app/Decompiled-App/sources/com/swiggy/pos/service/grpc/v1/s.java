package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import j$.time.Duration;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        long jLongValue = 0;
        Duration durationDecode = null;
        Label labelDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ETA(strDecode, strDecode2, durationDecode, zBooleanValue, jLongValue, labelDecode, zBooleanValue2, zBooleanValue3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    durationDecode = ProtoAdapter.DURATION.decode(protoReader);
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 6:
                    labelDecode = Label.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 8:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ETA eta = (ETA) obj;
        if (!Intrinsics.e(eta.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, eta.getTitle());
        }
        if (!Intrinsics.e(eta.getEta_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, eta.getEta_text());
        }
        if (eta.getEta_duration() != null) {
            ProtoAdapter.DURATION.encodeWithTag(protoWriter, 3, eta.getEta_duration());
        }
        if (eta.getShow_eta()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(eta.getShow_eta()));
        }
        if (eta.getProgress_percentage() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 5, Long.valueOf(eta.getProgress_percentage()));
        }
        if (eta.getLabel() != null) {
            Label.ADAPTER.encodeWithTag(protoWriter, 6, eta.getLabel());
        }
        if (eta.getShow_eta_progress_bar()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(eta.getShow_eta_progress_bar()));
        }
        if (eta.getShow_eta_on_crouton()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(eta.getShow_eta_on_crouton()));
        }
        protoWriter.writeBytes(eta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ETA eta = (ETA) obj;
        int iE = eta.unknownFields().e();
        if (!Intrinsics.e(eta.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, eta.getTitle());
        }
        if (!Intrinsics.e(eta.getEta_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, eta.getEta_text());
        }
        if (eta.getEta_duration() != null) {
            iE += ProtoAdapter.DURATION.encodedSizeWithTag(3, eta.getEta_duration());
        }
        if (eta.getShow_eta()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(eta.getShow_eta()));
        }
        if (eta.getProgress_percentage() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(5, Long.valueOf(eta.getProgress_percentage()));
        }
        if (eta.getLabel() != null) {
            iE += Label.ADAPTER.encodedSizeWithTag(6, eta.getLabel());
        }
        if (eta.getShow_eta_progress_bar()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(eta.getShow_eta_progress_bar()));
        }
        return eta.getShow_eta_on_crouton() ? ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(eta.getShow_eta_on_crouton())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ETA eta = (ETA) obj;
        Duration eta_duration = eta.getEta_duration();
        Duration durationRedact = eta_duration != null ? ProtoAdapter.DURATION.redact(eta_duration) : null;
        Label label = eta.getLabel();
        return ETA.a(eta, durationRedact, label != null ? Label.ADAPTER.redact(label) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ETA eta = (ETA) obj;
        reverseProtoWriter.writeBytes(eta.unknownFields());
        if (eta.getShow_eta_on_crouton()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(eta.getShow_eta_on_crouton()));
        }
        if (eta.getShow_eta_progress_bar()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(eta.getShow_eta_progress_bar()));
        }
        if (eta.getLabel() != null) {
            Label.ADAPTER.encodeWithTag(reverseProtoWriter, 6, eta.getLabel());
        }
        if (eta.getProgress_percentage() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 5, Long.valueOf(eta.getProgress_percentage()));
        }
        if (eta.getShow_eta()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(eta.getShow_eta()));
        }
        if (eta.getEta_duration() != null) {
            ProtoAdapter.DURATION.encodeWithTag(reverseProtoWriter, 3, eta.getEta_duration());
        }
        if (!Intrinsics.e(eta.getEta_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, eta.getEta_text());
        }
        if (Intrinsics.e(eta.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, eta.getTitle());
    }
}
