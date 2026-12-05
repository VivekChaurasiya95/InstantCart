package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d8 extends ProtoAdapter {
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 4141. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.squareup.wire.ProtoAdapter
    public final java.lang.Object decode(com.squareup.wire.ProtoReader r24) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.gandalf.widgets.v2.d8.decode(com.squareup.wire.ProtoReader):java.lang.Object");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FloatyWidget floatyWidget = (FloatyWidget) obj;
        if (floatyWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, floatyWidget.getAction());
        }
        if (floatyWidget.getDismiss_button() != null) {
            DismissButton.ADAPTER.encodeWithTag(protoWriter, 2, floatyWidget.getDismiss_button());
        }
        if (!Intrinsics.e(floatyWidget.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, floatyWidget.getCreative_id());
        }
        if (!Intrinsics.e(floatyWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 4, floatyWidget.getCreative_type());
        }
        if (floatyWidget.getPeriodic_frequency_capping() != null) {
            PeriodicFrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 5, floatyWidget.getPeriodic_frequency_capping());
        }
        if (!Intrinsics.e(floatyWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, floatyWidget.getWidget_id());
        }
        if (!Intrinsics.e(floatyWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, floatyWidget.getId());
        }
        if (!Intrinsics.e(floatyWidget.getOffer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, floatyWidget.getOffer_id());
        }
        if (floatyWidget.getDelay_time_seconds() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 9, Long.valueOf(floatyWidget.getDelay_time_seconds()));
        }
        if (floatyWidget.getLotte_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(protoWriter, 10, floatyWidget.getLotte_style());
        }
        if (!Intrinsics.e(floatyWidget.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(protoWriter, 11, floatyWidget.getPosition());
        }
        if (floatyWidget.getStyle() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 12, floatyWidget.getStyle());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 13, floatyWidget.getDynamic_info());
        if (floatyWidget.getIs_auto_open_allowed()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(floatyWidget.getIs_auto_open_allowed()));
        }
        if (floatyWidget.getHide_floaty()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 15, Boolean.valueOf(floatyWidget.getHide_floaty()));
        }
        protoWriter.writeBytes(floatyWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FloatyWidget floatyWidget = (FloatyWidget) obj;
        int iE = floatyWidget.unknownFields().e();
        if (floatyWidget.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(1, floatyWidget.getAction());
        }
        if (floatyWidget.getDismiss_button() != null) {
            iE += DismissButton.ADAPTER.encodedSizeWithTag(2, floatyWidget.getDismiss_button());
        }
        if (!Intrinsics.e(floatyWidget.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, floatyWidget.getCreative_id());
        }
        if (!Intrinsics.e(floatyWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += CreativeType.ADAPTER.encodedSizeWithTag(4, floatyWidget.getCreative_type());
        }
        if (floatyWidget.getPeriodic_frequency_capping() != null) {
            iE += PeriodicFrequencyCappingInfo.ADAPTER.encodedSizeWithTag(5, floatyWidget.getPeriodic_frequency_capping());
        }
        if (!Intrinsics.e(floatyWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, floatyWidget.getWidget_id());
        }
        if (!Intrinsics.e(floatyWidget.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, floatyWidget.getId());
        }
        if (!Intrinsics.e(floatyWidget.getOffer_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, floatyWidget.getOffer_id());
        }
        if (floatyWidget.getDelay_time_seconds() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(9, Long.valueOf(floatyWidget.getDelay_time_seconds()));
        }
        if (floatyWidget.getLotte_style() != null) {
            iE += LotteInfoLayoutCard.LotteStyle.ADAPTER.encodedSizeWithTag(10, floatyWidget.getLotte_style());
        }
        if (!Intrinsics.e(floatyWidget.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            iE += Position.ADAPTER.encodedSizeWithTag(11, floatyWidget.getPosition());
        }
        if (floatyWidget.getStyle() != null) {
            iE += ContainerStyle.ADAPTER.encodedSizeWithTag(12, floatyWidget.getStyle());
        }
        int iEncodedSizeWithTag = DynamicInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(13, floatyWidget.getDynamic_info()) + iE;
        if (floatyWidget.getIs_auto_open_allowed()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(floatyWidget.getIs_auto_open_allowed()));
        }
        return floatyWidget.getHide_floaty() ? ProtoAdapter.BOOL.encodedSizeWithTag(15, Boolean.valueOf(floatyWidget.getHide_floaty())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FloatyWidget floatyWidget = (FloatyWidget) obj;
        Cta action = floatyWidget.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        DismissButton dismiss_button = floatyWidget.getDismiss_button();
        DismissButton dismissButtonRedact = dismiss_button != null ? DismissButton.ADAPTER.redact(dismiss_button) : null;
        PeriodicFrequencyCappingInfo periodic_frequency_capping = floatyWidget.getPeriodic_frequency_capping();
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfoRedact = periodic_frequency_capping != null ? PeriodicFrequencyCappingInfo.ADAPTER.redact(periodic_frequency_capping) : null;
        LotteInfoLayoutCard.LotteStyle lotte_style = floatyWidget.getLotte_style();
        LotteInfoLayoutCard.LotteStyle lotteStyleRedact = lotte_style != null ? LotteInfoLayoutCard.LotteStyle.ADAPTER.redact(lotte_style) : null;
        ContainerStyle style = floatyWidget.getStyle();
        return FloatyWidget.a(floatyWidget, ctaRedact, dismissButtonRedact, periodicFrequencyCappingInfoRedact, lotteStyleRedact, style != null ? ContainerStyle.ADAPTER.redact(style) : null, Internal.m256redactElements(floatyWidget.getDynamic_info(), DynamicInfoV2.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FloatyWidget floatyWidget = (FloatyWidget) obj;
        reverseProtoWriter.writeBytes(floatyWidget.unknownFields());
        if (floatyWidget.getHide_floaty()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 15, Boolean.valueOf(floatyWidget.getHide_floaty()));
        }
        if (floatyWidget.getIs_auto_open_allowed()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(floatyWidget.getIs_auto_open_allowed()));
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 13, floatyWidget.getDynamic_info());
        if (floatyWidget.getStyle() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 12, floatyWidget.getStyle());
        }
        if (!Intrinsics.e(floatyWidget.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(reverseProtoWriter, 11, floatyWidget.getPosition());
        }
        if (floatyWidget.getLotte_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 10, floatyWidget.getLotte_style());
        }
        if (floatyWidget.getDelay_time_seconds() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 9, Long.valueOf(floatyWidget.getDelay_time_seconds()));
        }
        if (!Intrinsics.e(floatyWidget.getOffer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, floatyWidget.getOffer_id());
        }
        if (!Intrinsics.e(floatyWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, floatyWidget.getId());
        }
        if (!Intrinsics.e(floatyWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, floatyWidget.getWidget_id());
        }
        if (floatyWidget.getPeriodic_frequency_capping() != null) {
            PeriodicFrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, floatyWidget.getPeriodic_frequency_capping());
        }
        if (!Intrinsics.e(floatyWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, floatyWidget.getCreative_type());
        }
        if (!Intrinsics.e(floatyWidget.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, floatyWidget.getCreative_id());
        }
        if (floatyWidget.getDismiss_button() != null) {
            DismissButton.ADAPTER.encodeWithTag(reverseProtoWriter, 2, floatyWidget.getDismiss_button());
        }
        if (floatyWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, floatyWidget.getAction());
        }
    }
}
