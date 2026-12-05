package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        CalendarDetails calendarDetailsDecode = null;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        Cta ctaDecode2 = null;
        Cta ctaDecode3 = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CalendarPopUp(strDecode, strDecode5, calendarDetailsDecode, strDecode2, ctaDecode, arrayList, analyticsDecode, strDecode3, strDecode4, ctaDecode2, ctaDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    calendarDetailsDecode = CalendarDetails.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    arrayList.add(DynamicInfo.ADAPTER.decode(protoReader));
                    break;
                case 7:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    break;
                case 11:
                    ctaDecode3 = Cta.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CalendarPopUp calendarPopUp = (CalendarPopUp) obj;
        if (!Intrinsics.e(calendarPopUp.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, calendarPopUp.getTitle());
        }
        if (!Intrinsics.e(calendarPopUp.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, calendarPopUp.getSubtitle());
        }
        if (calendarPopUp.getDetails() != null) {
            CalendarDetails.ADAPTER.encodeWithTag(protoWriter, 3, calendarPopUp.getDetails());
        }
        if (!Intrinsics.e(calendarPopUp.getButton_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, calendarPopUp.getButton_text());
        }
        if (calendarPopUp.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, calendarPopUp.getCta());
        }
        DynamicInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, calendarPopUp.getDynamic_info());
        if (calendarPopUp.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 7, calendarPopUp.getAnalytics());
        }
        if (!Intrinsics.e(calendarPopUp.getButton_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, calendarPopUp.getButton_color());
        }
        if (!Intrinsics.e(calendarPopUp.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, calendarPopUp.getWidget_id());
        }
        if (calendarPopUp.getCurrent_day_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 10, calendarPopUp.getCurrent_day_cta());
        }
        if (calendarPopUp.getNext_day_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 11, calendarPopUp.getNext_day_cta());
        }
        protoWriter.writeBytes(calendarPopUp.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CalendarPopUp calendarPopUp = (CalendarPopUp) obj;
        int iE = calendarPopUp.unknownFields().e();
        if (!Intrinsics.e(calendarPopUp.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, calendarPopUp.getTitle());
        }
        if (!Intrinsics.e(calendarPopUp.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, calendarPopUp.getSubtitle());
        }
        if (calendarPopUp.getDetails() != null) {
            iE += CalendarDetails.ADAPTER.encodedSizeWithTag(3, calendarPopUp.getDetails());
        }
        if (!Intrinsics.e(calendarPopUp.getButton_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, calendarPopUp.getButton_text());
        }
        if (calendarPopUp.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, calendarPopUp.getCta());
        }
        int iEncodedSizeWithTag = DynamicInfo.ADAPTER.asRepeated().encodedSizeWithTag(6, calendarPopUp.getDynamic_info()) + iE;
        if (calendarPopUp.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(7, calendarPopUp.getAnalytics());
        }
        if (!Intrinsics.e(calendarPopUp.getButton_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(8, calendarPopUp.getButton_color());
        }
        if (!Intrinsics.e(calendarPopUp.getWidget_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, calendarPopUp.getWidget_id());
        }
        if (calendarPopUp.getCurrent_day_cta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(10, calendarPopUp.getCurrent_day_cta());
        }
        return calendarPopUp.getNext_day_cta() != null ? Cta.ADAPTER.encodedSizeWithTag(11, calendarPopUp.getNext_day_cta()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CalendarPopUp calendarPopUp = (CalendarPopUp) obj;
        CalendarDetails details = calendarPopUp.getDetails();
        CalendarDetails calendarDetailsRedact = details != null ? CalendarDetails.ADAPTER.redact(details) : null;
        Cta cta = calendarPopUp.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        List listM256redactElements = Internal.m256redactElements(calendarPopUp.getDynamic_info(), DynamicInfo.ADAPTER);
        Analytics analytics = calendarPopUp.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Cta current_day_cta = calendarPopUp.getCurrent_day_cta();
        Cta ctaRedact2 = current_day_cta != null ? Cta.ADAPTER.redact(current_day_cta) : null;
        Cta next_day_cta = calendarPopUp.getNext_day_cta();
        return CalendarPopUp.a(calendarPopUp, calendarDetailsRedact, ctaRedact, listM256redactElements, analyticsRedact, ctaRedact2, next_day_cta != null ? Cta.ADAPTER.redact(next_day_cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CalendarPopUp calendarPopUp = (CalendarPopUp) obj;
        reverseProtoWriter.writeBytes(calendarPopUp.unknownFields());
        if (calendarPopUp.getNext_day_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 11, calendarPopUp.getNext_day_cta());
        }
        if (calendarPopUp.getCurrent_day_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 10, calendarPopUp.getCurrent_day_cta());
        }
        if (!Intrinsics.e(calendarPopUp.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, calendarPopUp.getWidget_id());
        }
        if (!Intrinsics.e(calendarPopUp.getButton_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, calendarPopUp.getButton_color());
        }
        if (calendarPopUp.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 7, calendarPopUp.getAnalytics());
        }
        DynamicInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, calendarPopUp.getDynamic_info());
        if (calendarPopUp.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, calendarPopUp.getCta());
        }
        if (!Intrinsics.e(calendarPopUp.getButton_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, calendarPopUp.getButton_text());
        }
        if (calendarPopUp.getDetails() != null) {
            CalendarDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 3, calendarPopUp.getDetails());
        }
        if (!Intrinsics.e(calendarPopUp.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, calendarPopUp.getSubtitle());
        }
        if (Intrinsics.e(calendarPopUp.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, calendarPopUp.getTitle());
    }
}
