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
public final class j7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        FaqUiMetaInfo faqUiMetaInfoDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FaqsWidget(strDecode, arrayList, faqUiMetaInfoDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(Faq.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                faqUiMetaInfoDecode = FaqUiMetaInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FaqsWidget faqsWidget = (FaqsWidget) obj;
        if (!Intrinsics.e(faqsWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, faqsWidget.getTitle());
        }
        Faq.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, faqsWidget.getFaq());
        if (faqsWidget.getFaq_ui_meta_info() != null) {
            FaqUiMetaInfo.ADAPTER.encodeWithTag(protoWriter, 3, faqsWidget.getFaq_ui_meta_info());
        }
        if (faqsWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 4, faqsWidget.getAnalytics());
        }
        protoWriter.writeBytes(faqsWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FaqsWidget faqsWidget = (FaqsWidget) obj;
        int iE = faqsWidget.unknownFields().e();
        if (!Intrinsics.e(faqsWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, faqsWidget.getTitle());
        }
        int iEncodedSizeWithTag = Faq.ADAPTER.asRepeated().encodedSizeWithTag(2, faqsWidget.getFaq()) + iE;
        if (faqsWidget.getFaq_ui_meta_info() != null) {
            iEncodedSizeWithTag += FaqUiMetaInfo.ADAPTER.encodedSizeWithTag(3, faqsWidget.getFaq_ui_meta_info());
        }
        return faqsWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(4, faqsWidget.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FaqsWidget faqsWidget = (FaqsWidget) obj;
        List listM256redactElements = Internal.m256redactElements(faqsWidget.getFaq(), Faq.ADAPTER);
        FaqUiMetaInfo faq_ui_meta_info = faqsWidget.getFaq_ui_meta_info();
        FaqUiMetaInfo faqUiMetaInfoRedact = faq_ui_meta_info != null ? FaqUiMetaInfo.ADAPTER.redact(faq_ui_meta_info) : null;
        Analytics analytics = faqsWidget.getAnalytics();
        return FaqsWidget.a(faqsWidget, listM256redactElements, faqUiMetaInfoRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FaqsWidget faqsWidget = (FaqsWidget) obj;
        reverseProtoWriter.writeBytes(faqsWidget.unknownFields());
        if (faqsWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 4, faqsWidget.getAnalytics());
        }
        if (faqsWidget.getFaq_ui_meta_info() != null) {
            FaqUiMetaInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, faqsWidget.getFaq_ui_meta_info());
        }
        Faq.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, faqsWidget.getFaq());
        if (Intrinsics.e(faqsWidget.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, faqsWidget.getTitle());
    }
}
