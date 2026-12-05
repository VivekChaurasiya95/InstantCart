package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String str;
        long j2;
        ArrayList arrayList = new ArrayList();
        AnimationType.ANIMATION_TYPE_INVALID animation_type_invalid = AnimationType.ANIMATION_TYPE_INVALID.INSTANCE;
        DiscoverMilestoneWidget.DiscoverMilestoneWidgetViewType.DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID discover_milestone_widget_view_type_invalid = DiscoverMilestoneWidget.DiscoverMilestoneWidgetViewType.DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        Callout calloutDecode = null;
        MileStoneEligibilityCriteria mileStoneEligibilityCriteriaDecode = null;
        Analytics analyticsDecode = null;
        String strDecode = "";
        long jLongValue2 = 0;
        DiscoverMilestoneWidget.DiscoverMilestoneWidgetViewType discoverMilestoneWidgetViewTypeDecode = discover_milestone_widget_view_type_invalid;
        AnimationType animationTypeDecode = animation_type_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DiscoverMilestoneWidget(strDecode, jLongValue2, arrayList, jLongValue, calloutDecode, mileStoneEligibilityCriteriaDecode, animationTypeDecode, discoverMilestoneWidgetViewTypeDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode = strDecode;
                    break;
                case 3:
                    str = strDecode;
                    j2 = jLongValue2;
                    arrayList.add(Milestone.ADAPTER.decode(protoReader));
                    animationTypeDecode = animationTypeDecode;
                    strDecode = str;
                    jLongValue2 = j2;
                    break;
                case 4:
                    str = strDecode;
                    j2 = jLongValue2;
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode = str;
                    jLongValue2 = j2;
                    break;
                case 5:
                    calloutDecode = Callout.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    mileStoneEligibilityCriteriaDecode = MileStoneEligibilityCriteria.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    str = strDecode;
                    j2 = jLongValue2;
                    try {
                        animationTypeDecode = AnimationType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        animationTypeDecode = animationTypeDecode;
                    }
                    strDecode = str;
                    jLongValue2 = j2;
                    break;
                case 8:
                default:
                    protoReader.readUnknownField(iNextTag);
                    str = strDecode;
                    j2 = jLongValue2;
                    animationTypeDecode = animationTypeDecode;
                    strDecode = str;
                    jLongValue2 = j2;
                    break;
                case 9:
                    try {
                        discoverMilestoneWidgetViewTypeDecode = DiscoverMilestoneWidget.DiscoverMilestoneWidgetViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        str = strDecode;
                        j2 = jLongValue2;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        animationTypeDecode = animationTypeDecode;
                        strDecode = str;
                        jLongValue2 = j2;
                    }
                    break;
                case 10:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DiscoverMilestoneWidget discoverMilestoneWidget = (DiscoverMilestoneWidget) obj;
        if (!Intrinsics.e(discoverMilestoneWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, discoverMilestoneWidget.getWidget_id());
        }
        if (discoverMilestoneWidget.getTotal_orders_required() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(discoverMilestoneWidget.getTotal_orders_required()));
        }
        Milestone.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, discoverMilestoneWidget.getMilestones());
        if (discoverMilestoneWidget.getCurrent_state_index() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(discoverMilestoneWidget.getCurrent_state_index()));
        }
        if (discoverMilestoneWidget.getCallout() != null) {
            Callout.ADAPTER.encodeWithTag(protoWriter, 5, discoverMilestoneWidget.getCallout());
        }
        if (discoverMilestoneWidget.getCriteria_unlock_next_milestone() != null) {
            MileStoneEligibilityCriteria.ADAPTER.encodeWithTag(protoWriter, 6, discoverMilestoneWidget.getCriteria_unlock_next_milestone());
        }
        if (!Intrinsics.e(discoverMilestoneWidget.getAnimation_type(), AnimationType.ANIMATION_TYPE_INVALID.INSTANCE)) {
            AnimationType.ADAPTER.encodeWithTag(protoWriter, 7, discoverMilestoneWidget.getAnimation_type());
        }
        if (!Intrinsics.e(discoverMilestoneWidget.getView_type(), DiscoverMilestoneWidget.DiscoverMilestoneWidgetViewType.DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID.INSTANCE)) {
            DiscoverMilestoneWidget.DiscoverMilestoneWidgetViewType.ADAPTER.encodeWithTag(protoWriter, 9, discoverMilestoneWidget.getView_type());
        }
        if (discoverMilestoneWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 10, discoverMilestoneWidget.getAnalytics());
        }
        protoWriter.writeBytes(discoverMilestoneWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DiscoverMilestoneWidget discoverMilestoneWidget = (DiscoverMilestoneWidget) obj;
        int iE = discoverMilestoneWidget.unknownFields().e();
        if (!Intrinsics.e(discoverMilestoneWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, discoverMilestoneWidget.getWidget_id());
        }
        if (discoverMilestoneWidget.getTotal_orders_required() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(discoverMilestoneWidget.getTotal_orders_required()));
        }
        int iEncodedSizeWithTag = Milestone.ADAPTER.asRepeated().encodedSizeWithTag(3, discoverMilestoneWidget.getMilestones()) + iE;
        if (discoverMilestoneWidget.getCurrent_state_index() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(discoverMilestoneWidget.getCurrent_state_index()));
        }
        if (discoverMilestoneWidget.getCallout() != null) {
            iEncodedSizeWithTag += Callout.ADAPTER.encodedSizeWithTag(5, discoverMilestoneWidget.getCallout());
        }
        if (discoverMilestoneWidget.getCriteria_unlock_next_milestone() != null) {
            iEncodedSizeWithTag += MileStoneEligibilityCriteria.ADAPTER.encodedSizeWithTag(6, discoverMilestoneWidget.getCriteria_unlock_next_milestone());
        }
        if (!Intrinsics.e(discoverMilestoneWidget.getAnimation_type(), AnimationType.ANIMATION_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += AnimationType.ADAPTER.encodedSizeWithTag(7, discoverMilestoneWidget.getAnimation_type());
        }
        if (!Intrinsics.e(discoverMilestoneWidget.getView_type(), DiscoverMilestoneWidget.DiscoverMilestoneWidgetViewType.DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += DiscoverMilestoneWidget.DiscoverMilestoneWidgetViewType.ADAPTER.encodedSizeWithTag(9, discoverMilestoneWidget.getView_type());
        }
        return discoverMilestoneWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(10, discoverMilestoneWidget.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DiscoverMilestoneWidget discoverMilestoneWidget = (DiscoverMilestoneWidget) obj;
        List listM256redactElements = Internal.m256redactElements(discoverMilestoneWidget.getMilestones(), Milestone.ADAPTER);
        Callout callout = discoverMilestoneWidget.getCallout();
        Callout calloutRedact = callout != null ? Callout.ADAPTER.redact(callout) : null;
        MileStoneEligibilityCriteria criteria_unlock_next_milestone = discoverMilestoneWidget.getCriteria_unlock_next_milestone();
        MileStoneEligibilityCriteria mileStoneEligibilityCriteriaRedact = criteria_unlock_next_milestone != null ? MileStoneEligibilityCriteria.ADAPTER.redact(criteria_unlock_next_milestone) : null;
        Analytics analytics = discoverMilestoneWidget.getAnalytics();
        return DiscoverMilestoneWidget.a(discoverMilestoneWidget, listM256redactElements, calloutRedact, mileStoneEligibilityCriteriaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DiscoverMilestoneWidget discoverMilestoneWidget = (DiscoverMilestoneWidget) obj;
        reverseProtoWriter.writeBytes(discoverMilestoneWidget.unknownFields());
        if (discoverMilestoneWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 10, discoverMilestoneWidget.getAnalytics());
        }
        if (!Intrinsics.e(discoverMilestoneWidget.getView_type(), DiscoverMilestoneWidget.DiscoverMilestoneWidgetViewType.DISCOVER_MILESTONE_WIDGET_VIEW_TYPE_INVALID.INSTANCE)) {
            DiscoverMilestoneWidget.DiscoverMilestoneWidgetViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 9, discoverMilestoneWidget.getView_type());
        }
        if (!Intrinsics.e(discoverMilestoneWidget.getAnimation_type(), AnimationType.ANIMATION_TYPE_INVALID.INSTANCE)) {
            AnimationType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, discoverMilestoneWidget.getAnimation_type());
        }
        if (discoverMilestoneWidget.getCriteria_unlock_next_milestone() != null) {
            MileStoneEligibilityCriteria.ADAPTER.encodeWithTag(reverseProtoWriter, 6, discoverMilestoneWidget.getCriteria_unlock_next_milestone());
        }
        if (discoverMilestoneWidget.getCallout() != null) {
            Callout.ADAPTER.encodeWithTag(reverseProtoWriter, 5, discoverMilestoneWidget.getCallout());
        }
        if (discoverMilestoneWidget.getCurrent_state_index() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 4, Long.valueOf(discoverMilestoneWidget.getCurrent_state_index()));
        }
        Milestone.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, discoverMilestoneWidget.getMilestones());
        if (discoverMilestoneWidget.getTotal_orders_required() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(discoverMilestoneWidget.getTotal_orders_required()));
        }
        if (Intrinsics.e(discoverMilestoneWidget.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, discoverMilestoneWidget.getWidget_id());
    }
}
