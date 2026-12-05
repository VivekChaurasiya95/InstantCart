package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.RichText;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        RichText richTextDecode = null;
        RichText richTextDecode2 = null;
        Layout.Theme themeDecode = null;
        Analytics analyticsDecode = null;
        boolean zBooleanValue = false;
        String strDecode2 = "";
        TermsAndConditions termsAndConditionsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DealNote(strDecode, strDecode2, termsAndConditionsDecode, richTextDecode, richTextDecode2, zBooleanValue, themeDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    termsAndConditionsDecode = TermsAndConditions.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    richTextDecode = RichText.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    richTextDecode2 = RichText.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    themeDecode = Layout.Theme.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DealNote dealNote = (DealNote) obj;
        if (!Intrinsics.e(dealNote.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dealNote.getTitle());
        }
        if (!Intrinsics.e(dealNote.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dealNote.getText());
        }
        if (dealNote.getThings_to_remember() != null) {
            TermsAndConditions.ADAPTER.encodeWithTag(protoWriter, 3, dealNote.getThings_to_remember());
        }
        if (dealNote.getTnc() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 4, dealNote.getTnc());
        }
        if (dealNote.getThings_to_remember_v2() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 5, dealNote.getThings_to_remember_v2());
        }
        if (dealNote.getDefault_collapsed()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(dealNote.getDefault_collapsed()));
        }
        if (dealNote.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 7, dealNote.getWidget_theme());
        }
        if (dealNote.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, dealNote.getAnalytics_info());
        }
        protoWriter.writeBytes(dealNote.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DealNote dealNote = (DealNote) obj;
        int iE = dealNote.unknownFields().e();
        if (!Intrinsics.e(dealNote.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dealNote.getTitle());
        }
        if (!Intrinsics.e(dealNote.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dealNote.getText());
        }
        if (dealNote.getThings_to_remember() != null) {
            iE += TermsAndConditions.ADAPTER.encodedSizeWithTag(3, dealNote.getThings_to_remember());
        }
        if (dealNote.getTnc() != null) {
            iE += RichText.ADAPTER.encodedSizeWithTag(4, dealNote.getTnc());
        }
        if (dealNote.getThings_to_remember_v2() != null) {
            iE += RichText.ADAPTER.encodedSizeWithTag(5, dealNote.getThings_to_remember_v2());
        }
        if (dealNote.getDefault_collapsed()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(dealNote.getDefault_collapsed()));
        }
        if (dealNote.getWidget_theme() != null) {
            iE += Layout.Theme.ADAPTER.encodedSizeWithTag(7, dealNote.getWidget_theme());
        }
        return dealNote.getAnalytics_info() != null ? Analytics.ADAPTER.encodedSizeWithTag(8, dealNote.getAnalytics_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DealNote dealNote = (DealNote) obj;
        TermsAndConditions things_to_remember = dealNote.getThings_to_remember();
        TermsAndConditions termsAndConditionsRedact = things_to_remember != null ? TermsAndConditions.ADAPTER.redact(things_to_remember) : null;
        RichText tnc = dealNote.getTnc();
        RichText richTextRedact = tnc != null ? RichText.ADAPTER.redact(tnc) : null;
        RichText things_to_remember_v2 = dealNote.getThings_to_remember_v2();
        RichText richTextRedact2 = things_to_remember_v2 != null ? RichText.ADAPTER.redact(things_to_remember_v2) : null;
        Layout.Theme widget_theme = dealNote.getWidget_theme();
        Layout.Theme themeRedact = widget_theme != null ? Layout.Theme.ADAPTER.redact(widget_theme) : null;
        Analytics analytics_info = dealNote.getAnalytics_info();
        return DealNote.a(dealNote, termsAndConditionsRedact, richTextRedact, richTextRedact2, themeRedact, analytics_info != null ? Analytics.ADAPTER.redact(analytics_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DealNote dealNote = (DealNote) obj;
        reverseProtoWriter.writeBytes(dealNote.unknownFields());
        if (dealNote.getAnalytics_info() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, dealNote.getAnalytics_info());
        }
        if (dealNote.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 7, dealNote.getWidget_theme());
        }
        if (dealNote.getDefault_collapsed()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(dealNote.getDefault_collapsed()));
        }
        if (dealNote.getThings_to_remember_v2() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 5, dealNote.getThings_to_remember_v2());
        }
        if (dealNote.getTnc() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 4, dealNote.getTnc());
        }
        if (dealNote.getThings_to_remember() != null) {
            TermsAndConditions.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dealNote.getThings_to_remember());
        }
        if (!Intrinsics.e(dealNote.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dealNote.getText());
        }
        if (Intrinsics.e(dealNote.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dealNote.getTitle());
    }
}
