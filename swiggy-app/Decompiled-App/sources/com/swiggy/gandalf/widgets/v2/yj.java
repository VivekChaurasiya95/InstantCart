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
public final class yj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CreativeType creativeType;
        ReminderNudgeWidget.ViewType viewType;
        Header header;
        CreativeType.CREATIVE_TYPE_INVALID creative_type_invalid = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        Position.POSITION_INVALID position_invalid = Position.POSITION_INVALID.INSTANCE;
        ReminderNudgeWidget.ViewType.VIEW_TYPE_INVALID view_type_invalid = ReminderNudgeWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        ReminderNudgeWidget.Analytics analyticsDecode = null;
        ContainerStyle containerStyleDecode = null;
        WelcomeWidget.Timer timerDecode = null;
        FrequencyCappingInfo frequencyCappingInfoDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        ReminderNudgeWidget.ViewType viewTypeDecode = view_type_invalid;
        Header headerDecode = null;
        Position positionDecode = position_invalid;
        CreativeType creativeTypeDecode = creative_type_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ReminderNudgeWidget(headerDecode, strDecode, creativeTypeDecode, positionDecode, strDecode2, analyticsDecode, strDecode3, containerStyleDecode, timerDecode, frequencyCappingInfoDecode, viewTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    headerDecode = Header.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    creativeType = creativeTypeDecode;
                    viewType = viewTypeDecode;
                    header = headerDecode;
                    try {
                        creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        creativeTypeDecode = creativeType;
                    }
                    headerDecode = header;
                    viewTypeDecode = viewType;
                    break;
                case 4:
                    creativeType = creativeTypeDecode;
                    viewType = viewTypeDecode;
                    header = headerDecode;
                    try {
                        creativeTypeDecode = creativeType;
                        positionDecode = Position.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        creativeTypeDecode = creativeType;
                    }
                    headerDecode = header;
                    viewTypeDecode = viewType;
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    analyticsDecode = ReminderNudgeWidget.Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    timerDecode = WelcomeWidget.Timer.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    frequencyCappingInfoDecode = FrequencyCappingInfo.ADAPTER.decode(protoReader);
                    break;
                case 11:
                    try {
                        viewTypeDecode = ReminderNudgeWidget.ViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        creativeType = creativeTypeDecode;
                        viewType = viewTypeDecode;
                        header = headerDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        creativeTypeDecode = creativeType;
                        headerDecode = header;
                        viewTypeDecode = viewType;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    creativeType = creativeTypeDecode;
                    viewType = viewTypeDecode;
                    header = headerDecode;
                    creativeTypeDecode = creativeType;
                    headerDecode = header;
                    viewTypeDecode = viewType;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReminderNudgeWidget reminderNudgeWidget = (ReminderNudgeWidget) obj;
        if (reminderNudgeWidget.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 1, reminderNudgeWidget.getHeader_());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, reminderNudgeWidget.getCreative_id());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 3, reminderNudgeWidget.getCreative_type());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getCreative_position(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(protoWriter, 4, reminderNudgeWidget.getCreative_position());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, reminderNudgeWidget.getBackground_color());
        }
        if (reminderNudgeWidget.getAnalytics_details() != null) {
            ReminderNudgeWidget.Analytics.ADAPTER.encodeWithTag(protoWriter, 6, reminderNudgeWidget.getAnalytics_details());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, reminderNudgeWidget.getWidget_id());
        }
        if (reminderNudgeWidget.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 8, reminderNudgeWidget.getContainer_style());
        }
        if (reminderNudgeWidget.getTimer() != null) {
            WelcomeWidget.Timer.ADAPTER.encodeWithTag(protoWriter, 9, reminderNudgeWidget.getTimer());
        }
        if (reminderNudgeWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 10, reminderNudgeWidget.getFrequency_capping_info());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getView_type(), ReminderNudgeWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ReminderNudgeWidget.ViewType.ADAPTER.encodeWithTag(protoWriter, 11, reminderNudgeWidget.getView_type());
        }
        protoWriter.writeBytes(reminderNudgeWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReminderNudgeWidget reminderNudgeWidget = (ReminderNudgeWidget) obj;
        int iE = reminderNudgeWidget.unknownFields().e();
        if (reminderNudgeWidget.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(1, reminderNudgeWidget.getHeader_());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, reminderNudgeWidget.getCreative_id());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += CreativeType.ADAPTER.encodedSizeWithTag(3, reminderNudgeWidget.getCreative_type());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getCreative_position(), Position.POSITION_INVALID.INSTANCE)) {
            iE += Position.ADAPTER.encodedSizeWithTag(4, reminderNudgeWidget.getCreative_position());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, reminderNudgeWidget.getBackground_color());
        }
        if (reminderNudgeWidget.getAnalytics_details() != null) {
            iE += ReminderNudgeWidget.Analytics.ADAPTER.encodedSizeWithTag(6, reminderNudgeWidget.getAnalytics_details());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, reminderNudgeWidget.getWidget_id());
        }
        if (reminderNudgeWidget.getContainer_style() != null) {
            iE += ContainerStyle.ADAPTER.encodedSizeWithTag(8, reminderNudgeWidget.getContainer_style());
        }
        if (reminderNudgeWidget.getTimer() != null) {
            iE += WelcomeWidget.Timer.ADAPTER.encodedSizeWithTag(9, reminderNudgeWidget.getTimer());
        }
        if (reminderNudgeWidget.getFrequency_capping_info() != null) {
            iE += FrequencyCappingInfo.ADAPTER.encodedSizeWithTag(10, reminderNudgeWidget.getFrequency_capping_info());
        }
        return !Intrinsics.e(reminderNudgeWidget.getView_type(), ReminderNudgeWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE) ? ReminderNudgeWidget.ViewType.ADAPTER.encodedSizeWithTag(11, reminderNudgeWidget.getView_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReminderNudgeWidget reminderNudgeWidget = (ReminderNudgeWidget) obj;
        Header header_ = reminderNudgeWidget.getHeader_();
        Header headerRedact = header_ != null ? Header.ADAPTER.redact(header_) : null;
        ReminderNudgeWidget.Analytics analytics_details = reminderNudgeWidget.getAnalytics_details();
        ReminderNudgeWidget.Analytics analyticsRedact = analytics_details != null ? ReminderNudgeWidget.Analytics.ADAPTER.redact(analytics_details) : null;
        ContainerStyle container_style = reminderNudgeWidget.getContainer_style();
        ContainerStyle containerStyleRedact = container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null;
        WelcomeWidget.Timer timer = reminderNudgeWidget.getTimer();
        WelcomeWidget.Timer timerRedact = timer != null ? WelcomeWidget.Timer.ADAPTER.redact(timer) : null;
        FrequencyCappingInfo frequency_capping_info = reminderNudgeWidget.getFrequency_capping_info();
        return ReminderNudgeWidget.a(reminderNudgeWidget, headerRedact, analyticsRedact, containerStyleRedact, timerRedact, frequency_capping_info != null ? FrequencyCappingInfo.ADAPTER.redact(frequency_capping_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReminderNudgeWidget reminderNudgeWidget = (ReminderNudgeWidget) obj;
        reverseProtoWriter.writeBytes(reminderNudgeWidget.unknownFields());
        if (!Intrinsics.e(reminderNudgeWidget.getView_type(), ReminderNudgeWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ReminderNudgeWidget.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 11, reminderNudgeWidget.getView_type());
        }
        if (reminderNudgeWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 10, reminderNudgeWidget.getFrequency_capping_info());
        }
        if (reminderNudgeWidget.getTimer() != null) {
            WelcomeWidget.Timer.ADAPTER.encodeWithTag(reverseProtoWriter, 9, reminderNudgeWidget.getTimer());
        }
        if (reminderNudgeWidget.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 8, reminderNudgeWidget.getContainer_style());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, reminderNudgeWidget.getWidget_id());
        }
        if (reminderNudgeWidget.getAnalytics_details() != null) {
            ReminderNudgeWidget.Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, reminderNudgeWidget.getAnalytics_details());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, reminderNudgeWidget.getBackground_color());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getCreative_position(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(reverseProtoWriter, 4, reminderNudgeWidget.getCreative_position());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, reminderNudgeWidget.getCreative_type());
        }
        if (!Intrinsics.e(reminderNudgeWidget.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, reminderNudgeWidget.getCreative_id());
        }
        if (reminderNudgeWidget.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, reminderNudgeWidget.getHeader_());
        }
    }
}
