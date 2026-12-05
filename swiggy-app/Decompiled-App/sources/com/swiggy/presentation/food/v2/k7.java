package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Milestone.MilestoneState milestoneStateDecode = Milestone.MilestoneState.MILESTONE_STATE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        AnimationInfo animationInfoDecode = null;
        Callout calloutDecode = null;
        Callout calloutDecode2 = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Milestone(milestoneStateDecode, animationInfoDecode, calloutDecode, calloutDecode2, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    milestoneStateDecode = Milestone.MilestoneState.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                animationInfoDecode = AnimationInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                calloutDecode = Callout.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                calloutDecode2 = Callout.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Milestone milestone = (Milestone) obj;
        if (!Intrinsics.e(milestone.getState(), Milestone.MilestoneState.MILESTONE_STATE_INVALID.INSTANCE)) {
            Milestone.MilestoneState.ADAPTER.encodeWithTag(protoWriter, 1, milestone.getState());
        }
        if (milestone.getAnimation_info() != null) {
            AnimationInfo.ADAPTER.encodeWithTag(protoWriter, 2, milestone.getAnimation_info());
        }
        if (milestone.getCallout() != null) {
            Callout.ADAPTER.encodeWithTag(protoWriter, 3, milestone.getCallout());
        }
        if (milestone.getAdditional_callout() != null) {
            Callout.ADAPTER.encodeWithTag(protoWriter, 4, milestone.getAdditional_callout());
        }
        if (milestone.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, milestone.getAnalytics());
        }
        protoWriter.writeBytes(milestone.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Milestone milestone = (Milestone) obj;
        int iE = milestone.unknownFields().e();
        if (!Intrinsics.e(milestone.getState(), Milestone.MilestoneState.MILESTONE_STATE_INVALID.INSTANCE)) {
            iE += Milestone.MilestoneState.ADAPTER.encodedSizeWithTag(1, milestone.getState());
        }
        if (milestone.getAnimation_info() != null) {
            iE += AnimationInfo.ADAPTER.encodedSizeWithTag(2, milestone.getAnimation_info());
        }
        if (milestone.getCallout() != null) {
            iE += Callout.ADAPTER.encodedSizeWithTag(3, milestone.getCallout());
        }
        if (milestone.getAdditional_callout() != null) {
            iE += Callout.ADAPTER.encodedSizeWithTag(4, milestone.getAdditional_callout());
        }
        return milestone.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, milestone.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Milestone milestone = (Milestone) obj;
        AnimationInfo animation_info = milestone.getAnimation_info();
        AnimationInfo animationInfoRedact = animation_info != null ? AnimationInfo.ADAPTER.redact(animation_info) : null;
        Callout callout = milestone.getCallout();
        Callout calloutRedact = callout != null ? Callout.ADAPTER.redact(callout) : null;
        Callout additional_callout = milestone.getAdditional_callout();
        Callout calloutRedact2 = additional_callout != null ? Callout.ADAPTER.redact(additional_callout) : null;
        Analytics analytics = milestone.getAnalytics();
        return Milestone.a(milestone, animationInfoRedact, calloutRedact, calloutRedact2, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Milestone milestone = (Milestone) obj;
        reverseProtoWriter.writeBytes(milestone.unknownFields());
        if (milestone.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, milestone.getAnalytics());
        }
        if (milestone.getAdditional_callout() != null) {
            Callout.ADAPTER.encodeWithTag(reverseProtoWriter, 4, milestone.getAdditional_callout());
        }
        if (milestone.getCallout() != null) {
            Callout.ADAPTER.encodeWithTag(reverseProtoWriter, 3, milestone.getCallout());
        }
        if (milestone.getAnimation_info() != null) {
            AnimationInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, milestone.getAnimation_info());
        }
        if (Intrinsics.e(milestone.getState(), Milestone.MilestoneState.MILESTONE_STATE_INVALID.INSTANCE)) {
            return;
        }
        Milestone.MilestoneState.ADAPTER.encodeWithTag(reverseProtoWriter, 1, milestone.getState());
    }
}
