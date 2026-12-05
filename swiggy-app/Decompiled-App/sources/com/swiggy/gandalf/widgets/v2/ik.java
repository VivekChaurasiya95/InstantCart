package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ik extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0029. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        ReviewSummary.Ratings ratingsDecode = null;
        MediaCard mediaCardDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        Cta ctaDecode = null;
        LinearGradient linearGradientDecode = null;
        LinearGradient linearGradientDecode2 = null;
        ScrollAnchor scrollAnchorDecode = null;
        ReviewSummary.SummaryContent summaryContentDecode = null;
        ReviewSummary.CustomerReviews customerReviewsDecode = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode5;
            if (iNextTag == -1) {
                return new ReviewSummary(str, str2, ratingsDecode, strDecode2, strDecode3, mediaCardDecode, itemStyleDecode, ctaDecode, linearGradientDecode, linearGradientDecode2, strDecode4, arrayList, scrollAnchorDecode, summaryContentDecode, customerReviewsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    ratingsDecode = ReviewSummary.Ratings.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 6:
                    mediaCardDecode = MediaCard.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 7:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 8:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 9:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 10:
                    linearGradientDecode2 = LinearGradient.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 11:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 12:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    strDecode = str;
                    strDecode5 = str2;
                    break;
                case 13:
                    scrollAnchorDecode = ScrollAnchor.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 14:
                    summaryContentDecode = ReviewSummary.SummaryContent.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 15:
                    customerReviewsDecode = ReviewSummary.CustomerReviews.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode5 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ReviewSummary reviewSummary = (ReviewSummary) obj;
        if (!Intrinsics.e(reviewSummary.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, reviewSummary.getTitle());
        }
        if (!Intrinsics.e(reviewSummary.getTitle_logo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, reviewSummary.getTitle_logo());
        }
        if (reviewSummary.getRating() != null) {
            ReviewSummary.Ratings.ADAPTER.encodeWithTag(protoWriter, 3, reviewSummary.getRating());
        }
        if (!Intrinsics.e(reviewSummary.getRating_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, reviewSummary.getRating_image_id());
        }
        if (!Intrinsics.e(reviewSummary.getSummary(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, reviewSummary.getSummary());
        }
        if (reviewSummary.getMedia_card() != null) {
            MediaCard.ADAPTER.encodeWithTag(protoWriter, 6, reviewSummary.getMedia_card());
        }
        if (reviewSummary.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 7, reviewSummary.getItem_style());
        }
        if (reviewSummary.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 8, reviewSummary.getCta());
        }
        if (reviewSummary.getBackground_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 9, reviewSummary.getBackground_gradient());
        }
        if (reviewSummary.getCta_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 10, reviewSummary.getCta_gradient());
        }
        if (!Intrinsics.e(reviewSummary.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, reviewSummary.getId());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 12, reviewSummary.getTitle_logos());
        if (reviewSummary.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 13, reviewSummary.getScroll_anchor());
        }
        if (reviewSummary.getSummary_content() != null) {
            ReviewSummary.SummaryContent.ADAPTER.encodeWithTag(protoWriter, 14, reviewSummary.getSummary_content());
        }
        if (reviewSummary.getCustomer_reviews() != null) {
            ReviewSummary.CustomerReviews.ADAPTER.encodeWithTag(protoWriter, 15, reviewSummary.getCustomer_reviews());
        }
        protoWriter.writeBytes(reviewSummary.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ReviewSummary reviewSummary = (ReviewSummary) obj;
        int iE = reviewSummary.unknownFields().e();
        if (!Intrinsics.e(reviewSummary.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, reviewSummary.getTitle());
        }
        if (!Intrinsics.e(reviewSummary.getTitle_logo(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, reviewSummary.getTitle_logo());
        }
        if (reviewSummary.getRating() != null) {
            iE += ReviewSummary.Ratings.ADAPTER.encodedSizeWithTag(3, reviewSummary.getRating());
        }
        if (!Intrinsics.e(reviewSummary.getRating_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, reviewSummary.getRating_image_id());
        }
        if (!Intrinsics.e(reviewSummary.getSummary(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, reviewSummary.getSummary());
        }
        if (reviewSummary.getMedia_card() != null) {
            iE += MediaCard.ADAPTER.encodedSizeWithTag(6, reviewSummary.getMedia_card());
        }
        if (reviewSummary.getItem_style() != null) {
            iE += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(7, reviewSummary.getItem_style());
        }
        if (reviewSummary.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(8, reviewSummary.getCta());
        }
        if (reviewSummary.getBackground_gradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(9, reviewSummary.getBackground_gradient());
        }
        if (reviewSummary.getCta_gradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(10, reviewSummary.getCta_gradient());
        }
        if (!Intrinsics.e(reviewSummary.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, reviewSummary.getId());
        }
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(12, reviewSummary.getTitle_logos()) + iE;
        if (reviewSummary.getScroll_anchor() != null) {
            iEncodedSizeWithTag += ScrollAnchor.ADAPTER.encodedSizeWithTag(13, reviewSummary.getScroll_anchor());
        }
        if (reviewSummary.getSummary_content() != null) {
            iEncodedSizeWithTag += ReviewSummary.SummaryContent.ADAPTER.encodedSizeWithTag(14, reviewSummary.getSummary_content());
        }
        return reviewSummary.getCustomer_reviews() != null ? ReviewSummary.CustomerReviews.ADAPTER.encodedSizeWithTag(15, reviewSummary.getCustomer_reviews()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ReviewSummary reviewSummary = (ReviewSummary) obj;
        ReviewSummary.Ratings rating = reviewSummary.getRating();
        ReviewSummary.Ratings ratingsRedact = rating != null ? ReviewSummary.Ratings.ADAPTER.redact(rating) : null;
        MediaCard media_card = reviewSummary.getMedia_card();
        MediaCard mediaCardRedact = media_card != null ? MediaCard.ADAPTER.redact(media_card) : null;
        ImageInfoLayoutCard.ItemStyle item_style = reviewSummary.getItem_style();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = item_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null;
        Cta cta = reviewSummary.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        LinearGradient background_gradient = reviewSummary.getBackground_gradient();
        LinearGradient linearGradientRedact = background_gradient != null ? LinearGradient.ADAPTER.redact(background_gradient) : null;
        LinearGradient cta_gradient = reviewSummary.getCta_gradient();
        LinearGradient linearGradientRedact2 = cta_gradient != null ? LinearGradient.ADAPTER.redact(cta_gradient) : null;
        ScrollAnchor scroll_anchor = reviewSummary.getScroll_anchor();
        ScrollAnchor scrollAnchorRedact = scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null;
        ReviewSummary.SummaryContent summary_content = reviewSummary.getSummary_content();
        ReviewSummary.SummaryContent summaryContentRedact = summary_content != null ? ReviewSummary.SummaryContent.ADAPTER.redact(summary_content) : null;
        ReviewSummary.CustomerReviews customer_reviews = reviewSummary.getCustomer_reviews();
        return ReviewSummary.a(reviewSummary, ratingsRedact, mediaCardRedact, itemStyleRedact, ctaRedact, linearGradientRedact, linearGradientRedact2, scrollAnchorRedact, summaryContentRedact, customer_reviews != null ? ReviewSummary.CustomerReviews.ADAPTER.redact(customer_reviews) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ReviewSummary reviewSummary = (ReviewSummary) obj;
        reverseProtoWriter.writeBytes(reviewSummary.unknownFields());
        if (reviewSummary.getCustomer_reviews() != null) {
            ReviewSummary.CustomerReviews.ADAPTER.encodeWithTag(reverseProtoWriter, 15, reviewSummary.getCustomer_reviews());
        }
        if (reviewSummary.getSummary_content() != null) {
            ReviewSummary.SummaryContent.ADAPTER.encodeWithTag(reverseProtoWriter, 14, reviewSummary.getSummary_content());
        }
        if (reviewSummary.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 13, reviewSummary.getScroll_anchor());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 12, reviewSummary.getTitle_logos());
        if (!Intrinsics.e(reviewSummary.getId(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 11, reviewSummary.getId());
        }
        if (reviewSummary.getCta_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 10, reviewSummary.getCta_gradient());
        }
        if (reviewSummary.getBackground_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 9, reviewSummary.getBackground_gradient());
        }
        if (reviewSummary.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 8, reviewSummary.getCta());
        }
        if (reviewSummary.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 7, reviewSummary.getItem_style());
        }
        if (reviewSummary.getMedia_card() != null) {
            MediaCard.ADAPTER.encodeWithTag(reverseProtoWriter, 6, reviewSummary.getMedia_card());
        }
        if (!Intrinsics.e(reviewSummary.getSummary(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, reviewSummary.getSummary());
        }
        if (!Intrinsics.e(reviewSummary.getRating_image_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, reviewSummary.getRating_image_id());
        }
        if (reviewSummary.getRating() != null) {
            ReviewSummary.Ratings.ADAPTER.encodeWithTag(reverseProtoWriter, 3, reviewSummary.getRating());
        }
        if (!Intrinsics.e(reviewSummary.getTitle_logo(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, reviewSummary.getTitle_logo());
        }
        if (Intrinsics.e(reviewSummary.getTitle(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, reviewSummary.getTitle());
    }
}
