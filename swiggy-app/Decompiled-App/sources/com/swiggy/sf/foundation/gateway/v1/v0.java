package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v0 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27164a;
    public final Lazy b;

    public v0(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.sf.foundation.gateway.v1.SettingsInfo", syntax, (Object) null, "swiggy/sf/foundation/gateway/v1/settings_response.proto");
        this.f27164a = LazyKt.lazy(new com.swiggy.sand.badges.v1.a(7));
        this.b = LazyKt.lazy(new com.swiggy.sand.badges.v1.a(8));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        Track trackDecode = null;
        FeedbackOrderResponse feedbackOrderResponseDecode = null;
        Payment paymentDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SettingsInfo(linkedHashMap, linkedHashMap2, trackDecode, feedbackOrderResponseDecode, paymentDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27164a.getF87262a()).decode(protoReader));
            } else if (iNextTag == 2) {
                linkedHashMap2.putAll((Map) ((ProtoAdapter) this.b.getF87262a()).decode(protoReader));
            } else if (iNextTag == 3) {
                trackDecode = Track.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                feedbackOrderResponseDecode = FeedbackOrderResponse.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                paymentDecode = Payment.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SettingsInfo settingsInfo = (SettingsInfo) obj;
        ((ProtoAdapter) this.f27164a.getF87262a()).encodeWithTag(protoWriter, 1, settingsInfo.getOptions());
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(protoWriter, 2, settingsInfo.getXp_config_params());
        if (settingsInfo.getTrack() != null) {
            Track.ADAPTER.encodeWithTag(protoWriter, 3, settingsInfo.getTrack());
        }
        if (settingsInfo.getFeedback() != null) {
            FeedbackOrderResponse.ADAPTER.encodeWithTag(protoWriter, 4, settingsInfo.getFeedback());
        }
        if (settingsInfo.getPayment() != null) {
            Payment.ADAPTER.encodeWithTag(protoWriter, 5, settingsInfo.getPayment());
        }
        protoWriter.writeBytes(settingsInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SettingsInfo settingsInfo = (SettingsInfo) obj;
        int iEncodedSizeWithTag = ((ProtoAdapter) this.b.getF87262a()).encodedSizeWithTag(2, settingsInfo.getXp_config_params()) + ((ProtoAdapter) this.f27164a.getF87262a()).encodedSizeWithTag(1, settingsInfo.getOptions()) + settingsInfo.unknownFields().e();
        if (settingsInfo.getTrack() != null) {
            iEncodedSizeWithTag += Track.ADAPTER.encodedSizeWithTag(3, settingsInfo.getTrack());
        }
        if (settingsInfo.getFeedback() != null) {
            iEncodedSizeWithTag += FeedbackOrderResponse.ADAPTER.encodedSizeWithTag(4, settingsInfo.getFeedback());
        }
        return settingsInfo.getPayment() != null ? Payment.ADAPTER.encodedSizeWithTag(5, settingsInfo.getPayment()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SettingsInfo settingsInfo = (SettingsInfo) obj;
        Track track = settingsInfo.getTrack();
        Track trackRedact = track != null ? Track.ADAPTER.redact(track) : null;
        FeedbackOrderResponse feedback = settingsInfo.getFeedback();
        FeedbackOrderResponse feedbackOrderResponseRedact = feedback != null ? FeedbackOrderResponse.ADAPTER.redact(feedback) : null;
        Payment payment = settingsInfo.getPayment();
        return SettingsInfo.a(settingsInfo, trackRedact, feedbackOrderResponseRedact, payment != null ? Payment.ADAPTER.redact(payment) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SettingsInfo settingsInfo = (SettingsInfo) obj;
        reverseProtoWriter.writeBytes(settingsInfo.unknownFields());
        if (settingsInfo.getPayment() != null) {
            Payment.ADAPTER.encodeWithTag(reverseProtoWriter, 5, settingsInfo.getPayment());
        }
        if (settingsInfo.getFeedback() != null) {
            FeedbackOrderResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 4, settingsInfo.getFeedback());
        }
        if (settingsInfo.getTrack() != null) {
            Track.ADAPTER.encodeWithTag(reverseProtoWriter, 3, settingsInfo.getTrack());
        }
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(reverseProtoWriter, 2, settingsInfo.getXp_config_params());
        ((ProtoAdapter) this.f27164a.getF87262a()).encodeWithTag(reverseProtoWriter, 1, settingsInfo.getOptions());
    }
}
