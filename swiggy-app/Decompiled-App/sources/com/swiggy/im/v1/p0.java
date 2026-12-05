package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FeedbackWidget.ViewType.VIEW_TYPE_INVALID view_type_invalid = FeedbackWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        Cta ctaDecode = null;
        FeedbackWidget.PostFeedbackCard postFeedbackCardDecode = null;
        Analytics analyticsDecode = null;
        FeedbackWidget.ViewType viewTypeDecode = view_type_invalid;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FeedbackWidget(strDecode4, strDecode, ctaDecode, strDecode2, postFeedbackCardDecode, strDecode3, viewTypeDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    postFeedbackCardDecode = FeedbackWidget.PostFeedbackCard.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    try {
                        viewTypeDecode = FeedbackWidget.ViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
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
        FeedbackWidget feedbackWidget = (FeedbackWidget) obj;
        if (!Intrinsics.e(feedbackWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, feedbackWidget.getTitle());
        }
        if (!Intrinsics.e(feedbackWidget.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, feedbackWidget.getDescription());
        }
        if (feedbackWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, feedbackWidget.getCta());
        }
        if (!Intrinsics.e(feedbackWidget.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, feedbackWidget.getHeader_());
        }
        if (feedbackWidget.getPost_feedback_card() != null) {
            FeedbackWidget.PostFeedbackCard.ADAPTER.encodeWithTag(protoWriter, 5, feedbackWidget.getPost_feedback_card());
        }
        if (!Intrinsics.e(feedbackWidget.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, feedbackWidget.getImage());
        }
        if (!Intrinsics.e(feedbackWidget.getView_type(), FeedbackWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            FeedbackWidget.ViewType.ADAPTER.encodeWithTag(protoWriter, 7, feedbackWidget.getView_type());
        }
        if (feedbackWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, feedbackWidget.getAnalytics());
        }
        protoWriter.writeBytes(feedbackWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FeedbackWidget feedbackWidget = (FeedbackWidget) obj;
        int iE = feedbackWidget.unknownFields().e();
        if (!Intrinsics.e(feedbackWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, feedbackWidget.getTitle());
        }
        if (!Intrinsics.e(feedbackWidget.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, feedbackWidget.getDescription());
        }
        if (feedbackWidget.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, feedbackWidget.getCta());
        }
        if (!Intrinsics.e(feedbackWidget.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, feedbackWidget.getHeader_());
        }
        if (feedbackWidget.getPost_feedback_card() != null) {
            iE += FeedbackWidget.PostFeedbackCard.ADAPTER.encodedSizeWithTag(5, feedbackWidget.getPost_feedback_card());
        }
        if (!Intrinsics.e(feedbackWidget.getImage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, feedbackWidget.getImage());
        }
        if (!Intrinsics.e(feedbackWidget.getView_type(), FeedbackWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iE += FeedbackWidget.ViewType.ADAPTER.encodedSizeWithTag(7, feedbackWidget.getView_type());
        }
        return feedbackWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(8, feedbackWidget.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FeedbackWidget feedbackWidget = (FeedbackWidget) obj;
        Cta cta = feedbackWidget.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        FeedbackWidget.PostFeedbackCard post_feedback_card = feedbackWidget.getPost_feedback_card();
        FeedbackWidget.PostFeedbackCard postFeedbackCardRedact = post_feedback_card != null ? FeedbackWidget.PostFeedbackCard.ADAPTER.redact(post_feedback_card) : null;
        Analytics analytics = feedbackWidget.getAnalytics();
        return FeedbackWidget.a(feedbackWidget, ctaRedact, postFeedbackCardRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FeedbackWidget feedbackWidget = (FeedbackWidget) obj;
        reverseProtoWriter.writeBytes(feedbackWidget.unknownFields());
        if (feedbackWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, feedbackWidget.getAnalytics());
        }
        if (!Intrinsics.e(feedbackWidget.getView_type(), FeedbackWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            FeedbackWidget.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, feedbackWidget.getView_type());
        }
        if (!Intrinsics.e(feedbackWidget.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, feedbackWidget.getImage());
        }
        if (feedbackWidget.getPost_feedback_card() != null) {
            FeedbackWidget.PostFeedbackCard.ADAPTER.encodeWithTag(reverseProtoWriter, 5, feedbackWidget.getPost_feedback_card());
        }
        if (!Intrinsics.e(feedbackWidget.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, feedbackWidget.getHeader_());
        }
        if (feedbackWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, feedbackWidget.getCta());
        }
        if (!Intrinsics.e(feedbackWidget.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, feedbackWidget.getDescription());
        }
        if (Intrinsics.e(feedbackWidget.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, feedbackWidget.getTitle());
    }
}
