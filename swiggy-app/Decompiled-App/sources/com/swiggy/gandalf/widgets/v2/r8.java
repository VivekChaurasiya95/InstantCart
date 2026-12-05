package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        Cta ctaDecode = null;
        CalendarPopUp calendarPopUpDecode = null;
        AnyMessage anyMessageDecode = null;
        Analytics analyticsDecode = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GenricBottomButton(strDecode, strDecode5, ctaDecode, calendarPopUpDecode, anyMessageDecode, analyticsDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    calendarPopUpDecode = CalendarPopUp.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GenricBottomButton genricBottomButton = (GenricBottomButton) obj;
        if (!Intrinsics.e(genricBottomButton.getButton_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, genricBottomButton.getButton_text());
        }
        if (!Intrinsics.e(genricBottomButton.getCallout_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, genricBottomButton.getCallout_text());
        }
        if (genricBottomButton.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, genricBottomButton.getCta());
        }
        if (genricBottomButton.getCalendar_popup() != null) {
            CalendarPopUp.ADAPTER.encodeWithTag(protoWriter, 4, genricBottomButton.getCalendar_popup());
        }
        if (genricBottomButton.getCallout_icon() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 5, genricBottomButton.getCallout_icon());
        }
        if (genricBottomButton.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, genricBottomButton.getAnalytics());
        }
        if (!Intrinsics.e(genricBottomButton.getButton_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, genricBottomButton.getButton_text_color());
        }
        if (!Intrinsics.e(genricBottomButton.getButton_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, genricBottomButton.getButton_color());
        }
        if (!Intrinsics.e(genricBottomButton.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, genricBottomButton.getBackground_color());
        }
        protoWriter.writeBytes(genricBottomButton.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GenricBottomButton genricBottomButton = (GenricBottomButton) obj;
        int iE = genricBottomButton.unknownFields().e();
        if (!Intrinsics.e(genricBottomButton.getButton_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, genricBottomButton.getButton_text());
        }
        if (!Intrinsics.e(genricBottomButton.getCallout_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, genricBottomButton.getCallout_text());
        }
        if (genricBottomButton.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, genricBottomButton.getCta());
        }
        if (genricBottomButton.getCalendar_popup() != null) {
            iE += CalendarPopUp.ADAPTER.encodedSizeWithTag(4, genricBottomButton.getCalendar_popup());
        }
        if (genricBottomButton.getCallout_icon() != null) {
            iE += AnyMessage.ADAPTER.encodedSizeWithTag(5, genricBottomButton.getCallout_icon());
        }
        if (genricBottomButton.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(6, genricBottomButton.getAnalytics());
        }
        if (!Intrinsics.e(genricBottomButton.getButton_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, genricBottomButton.getButton_text_color());
        }
        if (!Intrinsics.e(genricBottomButton.getButton_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, genricBottomButton.getButton_color());
        }
        return !Intrinsics.e(genricBottomButton.getBackground_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(9, genricBottomButton.getBackground_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GenricBottomButton genricBottomButton = (GenricBottomButton) obj;
        Cta cta = genricBottomButton.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        CalendarPopUp calendar_popup = genricBottomButton.getCalendar_popup();
        CalendarPopUp calendarPopUpRedact = calendar_popup != null ? CalendarPopUp.ADAPTER.redact(calendar_popup) : null;
        AnyMessage callout_icon = genricBottomButton.getCallout_icon();
        AnyMessage anyMessageRedact = callout_icon != null ? AnyMessage.ADAPTER.redact(callout_icon) : null;
        Analytics analytics = genricBottomButton.getAnalytics();
        return GenricBottomButton.a(genricBottomButton, ctaRedact, calendarPopUpRedact, anyMessageRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GenricBottomButton genricBottomButton = (GenricBottomButton) obj;
        reverseProtoWriter.writeBytes(genricBottomButton.unknownFields());
        if (!Intrinsics.e(genricBottomButton.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, genricBottomButton.getBackground_color());
        }
        if (!Intrinsics.e(genricBottomButton.getButton_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, genricBottomButton.getButton_color());
        }
        if (!Intrinsics.e(genricBottomButton.getButton_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, genricBottomButton.getButton_text_color());
        }
        if (genricBottomButton.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, genricBottomButton.getAnalytics());
        }
        if (genricBottomButton.getCallout_icon() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 5, genricBottomButton.getCallout_icon());
        }
        if (genricBottomButton.getCalendar_popup() != null) {
            CalendarPopUp.ADAPTER.encodeWithTag(reverseProtoWriter, 4, genricBottomButton.getCalendar_popup());
        }
        if (genricBottomButton.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, genricBottomButton.getCta());
        }
        if (!Intrinsics.e(genricBottomButton.getCallout_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, genricBottomButton.getCallout_text());
        }
        if (Intrinsics.e(genricBottomButton.getButton_text(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, genricBottomButton.getButton_text());
    }
}
