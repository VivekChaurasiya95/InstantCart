package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CreativeType creativeTypeDecode = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        float fFloatValue = 0.0f;
        long jLongValue = 0;
        Engagement engagementDecode = null;
        DismissButton dismissButtonDecode = null;
        Cta ctaDecode = null;
        FrequencyCappingInfo frequencyCappingInfoDecode = null;
        while (true) {
            CreativeType creativeType = creativeTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new DiscoveryWidget(engagementDecode, dismissButtonDecode, ctaDecode, strDecode, creativeType, fFloatValue, jLongValue, frequencyCappingInfoDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        engagementDecode = Engagement.ADAPTER.decode(protoReader);
                        break;
                    case 2:
                        dismissButtonDecode = DismissButton.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        ctaDecode = Cta.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        try {
                            creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 6:
                        fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                        break;
                    case 7:
                        jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                        break;
                    case 8:
                        frequencyCappingInfoDecode = FrequencyCappingInfo.ADAPTER.decode(protoReader);
                        break;
                    case 9:
                        strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DiscoveryWidget discoveryWidget = (DiscoveryWidget) obj;
        if (discoveryWidget.getEngagement() != null) {
            Engagement.ADAPTER.encodeWithTag(protoWriter, 1, discoveryWidget.getEngagement());
        }
        if (discoveryWidget.getDismiss_button() != null) {
            DismissButton.ADAPTER.encodeWithTag(protoWriter, 2, discoveryWidget.getDismiss_button());
        }
        if (discoveryWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, discoveryWidget.getAction());
        }
        if (!Intrinsics.e(discoveryWidget.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, discoveryWidget.getCreative_id());
        }
        if (!Intrinsics.e(discoveryWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 5, discoveryWidget.getCreative_type());
        }
        if (!Float.valueOf(discoveryWidget.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, Float.valueOf(discoveryWidget.getAspect_ratio()));
        }
        if (discoveryWidget.getAuto_close_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 7, Long.valueOf(discoveryWidget.getAuto_close_time()));
        }
        if (discoveryWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 8, discoveryWidget.getFrequency_capping_info());
        }
        if (!Intrinsics.e(discoveryWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, discoveryWidget.getWidget_id());
        }
        protoWriter.writeBytes(discoveryWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DiscoveryWidget discoveryWidget = (DiscoveryWidget) obj;
        int iE = discoveryWidget.unknownFields().e();
        if (discoveryWidget.getEngagement() != null) {
            iE += Engagement.ADAPTER.encodedSizeWithTag(1, discoveryWidget.getEngagement());
        }
        if (discoveryWidget.getDismiss_button() != null) {
            iE += DismissButton.ADAPTER.encodedSizeWithTag(2, discoveryWidget.getDismiss_button());
        }
        if (discoveryWidget.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, discoveryWidget.getAction());
        }
        if (!Intrinsics.e(discoveryWidget.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, discoveryWidget.getCreative_id());
        }
        if (!Intrinsics.e(discoveryWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += CreativeType.ADAPTER.encodedSizeWithTag(5, discoveryWidget.getCreative_type());
        }
        if (!Float.valueOf(discoveryWidget.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(6, Float.valueOf(discoveryWidget.getAspect_ratio()));
        }
        if (discoveryWidget.getAuto_close_time() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(7, Long.valueOf(discoveryWidget.getAuto_close_time()));
        }
        if (discoveryWidget.getFrequency_capping_info() != null) {
            iE += FrequencyCappingInfo.ADAPTER.encodedSizeWithTag(8, discoveryWidget.getFrequency_capping_info());
        }
        return !Intrinsics.e(discoveryWidget.getWidget_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(9, discoveryWidget.getWidget_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DiscoveryWidget discoveryWidget = (DiscoveryWidget) obj;
        Engagement engagement = discoveryWidget.getEngagement();
        Engagement engagementRedact = engagement != null ? Engagement.ADAPTER.redact(engagement) : null;
        DismissButton dismiss_button = discoveryWidget.getDismiss_button();
        DismissButton dismissButtonRedact = dismiss_button != null ? DismissButton.ADAPTER.redact(dismiss_button) : null;
        Cta action = discoveryWidget.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        FrequencyCappingInfo frequency_capping_info = discoveryWidget.getFrequency_capping_info();
        return DiscoveryWidget.a(discoveryWidget, engagementRedact, dismissButtonRedact, ctaRedact, frequency_capping_info != null ? FrequencyCappingInfo.ADAPTER.redact(frequency_capping_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DiscoveryWidget discoveryWidget = (DiscoveryWidget) obj;
        reverseProtoWriter.writeBytes(discoveryWidget.unknownFields());
        if (!Intrinsics.e(discoveryWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, discoveryWidget.getWidget_id());
        }
        if (discoveryWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 8, discoveryWidget.getFrequency_capping_info());
        }
        if (discoveryWidget.getAuto_close_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 7, Long.valueOf(discoveryWidget.getAuto_close_time()));
        }
        if (!Float.valueOf(discoveryWidget.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 6, Float.valueOf(discoveryWidget.getAspect_ratio()));
        }
        if (!Intrinsics.e(discoveryWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, discoveryWidget.getCreative_type());
        }
        if (!Intrinsics.e(discoveryWidget.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, discoveryWidget.getCreative_id());
        }
        if (discoveryWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, discoveryWidget.getAction());
        }
        if (discoveryWidget.getDismiss_button() != null) {
            DismissButton.ADAPTER.encodeWithTag(reverseProtoWriter, 2, discoveryWidget.getDismiss_button());
        }
        if (discoveryWidget.getEngagement() != null) {
            Engagement.ADAPTER.encodeWithTag(reverseProtoWriter, 1, discoveryWidget.getEngagement());
        }
    }
}
