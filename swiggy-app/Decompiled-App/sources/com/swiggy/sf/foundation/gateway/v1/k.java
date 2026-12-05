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
public final class k extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27161a;
    public final Lazy b;

    public k(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.sf.foundation.gateway.v1.FoodLaunchInfo", syntax, (Object) null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
        this.f27161a = LazyKt.lazy(new com.swiggy.sand.badges.v1.a(3));
        this.b = LazyKt.lazy(new com.swiggy.sand.badges.v1.a(4));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        ABExperimentResponse aBExperimentResponseDecode = null;
        Track trackDecode = null;
        FeedbackOrderResponse feedbackOrderResponseDecode = null;
        Payment paymentDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FoodLaunchInfo(aBExperimentResponseDecode, linkedHashMap, linkedHashMap2, trackDecode, feedbackOrderResponseDecode, paymentDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    aBExperimentResponseDecode = ABExperimentResponse.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27161a.getF87262a()).decode(protoReader));
                    break;
                case 3:
                    linkedHashMap2.putAll((Map) ((ProtoAdapter) this.b.getF87262a()).decode(protoReader));
                    break;
                case 4:
                    trackDecode = Track.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    feedbackOrderResponseDecode = FeedbackOrderResponse.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    paymentDecode = Payment.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FoodLaunchInfo foodLaunchInfo = (FoodLaunchInfo) obj;
        if (foodLaunchInfo.getAb_experiments() != null) {
            ABExperimentResponse.ADAPTER.encodeWithTag(protoWriter, 1, foodLaunchInfo.getAb_experiments());
        }
        ((ProtoAdapter) this.f27161a.getF87262a()).encodeWithTag(protoWriter, 2, foodLaunchInfo.getOptions());
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(protoWriter, 3, foodLaunchInfo.getXp_config_params());
        if (foodLaunchInfo.getTrack() != null) {
            Track.ADAPTER.encodeWithTag(protoWriter, 4, foodLaunchInfo.getTrack());
        }
        if (foodLaunchInfo.getFeedback() != null) {
            FeedbackOrderResponse.ADAPTER.encodeWithTag(protoWriter, 5, foodLaunchInfo.getFeedback());
        }
        if (foodLaunchInfo.getPayment() != null) {
            Payment.ADAPTER.encodeWithTag(protoWriter, 6, foodLaunchInfo.getPayment());
        }
        protoWriter.writeBytes(foodLaunchInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FoodLaunchInfo foodLaunchInfo = (FoodLaunchInfo) obj;
        int iE = foodLaunchInfo.unknownFields().e();
        if (foodLaunchInfo.getAb_experiments() != null) {
            iE += ABExperimentResponse.ADAPTER.encodedSizeWithTag(1, foodLaunchInfo.getAb_experiments());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.b.getF87262a()).encodedSizeWithTag(3, foodLaunchInfo.getXp_config_params()) + ((ProtoAdapter) this.f27161a.getF87262a()).encodedSizeWithTag(2, foodLaunchInfo.getOptions()) + iE;
        if (foodLaunchInfo.getTrack() != null) {
            iEncodedSizeWithTag += Track.ADAPTER.encodedSizeWithTag(4, foodLaunchInfo.getTrack());
        }
        if (foodLaunchInfo.getFeedback() != null) {
            iEncodedSizeWithTag += FeedbackOrderResponse.ADAPTER.encodedSizeWithTag(5, foodLaunchInfo.getFeedback());
        }
        return foodLaunchInfo.getPayment() != null ? Payment.ADAPTER.encodedSizeWithTag(6, foodLaunchInfo.getPayment()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FoodLaunchInfo foodLaunchInfo = (FoodLaunchInfo) obj;
        ABExperimentResponse ab_experiments = foodLaunchInfo.getAb_experiments();
        ABExperimentResponse aBExperimentResponseRedact = ab_experiments != null ? ABExperimentResponse.ADAPTER.redact(ab_experiments) : null;
        Track track = foodLaunchInfo.getTrack();
        Track trackRedact = track != null ? Track.ADAPTER.redact(track) : null;
        FeedbackOrderResponse feedback = foodLaunchInfo.getFeedback();
        FeedbackOrderResponse feedbackOrderResponseRedact = feedback != null ? FeedbackOrderResponse.ADAPTER.redact(feedback) : null;
        Payment payment = foodLaunchInfo.getPayment();
        return FoodLaunchInfo.a(foodLaunchInfo, aBExperimentResponseRedact, trackRedact, feedbackOrderResponseRedact, payment != null ? Payment.ADAPTER.redact(payment) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FoodLaunchInfo foodLaunchInfo = (FoodLaunchInfo) obj;
        reverseProtoWriter.writeBytes(foodLaunchInfo.unknownFields());
        if (foodLaunchInfo.getPayment() != null) {
            Payment.ADAPTER.encodeWithTag(reverseProtoWriter, 6, foodLaunchInfo.getPayment());
        }
        if (foodLaunchInfo.getFeedback() != null) {
            FeedbackOrderResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 5, foodLaunchInfo.getFeedback());
        }
        if (foodLaunchInfo.getTrack() != null) {
            Track.ADAPTER.encodeWithTag(reverseProtoWriter, 4, foodLaunchInfo.getTrack());
        }
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(reverseProtoWriter, 3, foodLaunchInfo.getXp_config_params());
        ((ProtoAdapter) this.f27161a.getF87262a()).encodeWithTag(reverseProtoWriter, 2, foodLaunchInfo.getOptions());
        if (foodLaunchInfo.getAb_experiments() != null) {
            ABExperimentResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 1, foodLaunchInfo.getAb_experiments());
        }
    }
}
