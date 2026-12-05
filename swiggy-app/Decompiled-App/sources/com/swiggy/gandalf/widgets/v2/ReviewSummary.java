package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0006CDEFGHB¿\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\"R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b'\u0010\"R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b(\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00102\u001a\u0004\b5\u00104R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010 \u001a\u0004\b6\u0010\"R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00107\u001a\u0004\b8\u00109R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010=\u001a\u0004\b>\u0010?R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010@\u001a\u0004\bA\u0010B¨\u0006I"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReviewSummary;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "title_logo", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Ratings;", "rating", "rating_image_id", in.swiggy.android.tejas.oldapi.models.order.t.TYPE_SUMMARY, "Lcom/swiggy/gandalf/widgets/v2/MediaCard;", "media_card", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "item_style", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "background_gradient", "cta_gradient", "id", "", "title_logos", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$SummaryContent;", "summary_content", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$CustomerReviews;", "customer_reviews", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Ratings;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/MediaCard;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$SummaryContent;Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$CustomerReviews;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getTitle_logo", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Ratings;", "getRating", "()Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Ratings;", "getRating_image_id", "getSummary", "Lcom/swiggy/gandalf/widgets/v2/MediaCard;", "getMedia_card", "()Lcom/swiggy/gandalf/widgets/v2/MediaCard;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getBackground_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getCta_gradient", "getId", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$SummaryContent;", "getSummary_content", "()Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$SummaryContent;", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$CustomerReviews;", "getCustomer_reviews", "()Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$CustomerReviews;", "Ljava/util/List;", "getTitle_logos", "()Ljava/util/List;", "Ratings", "AggregatedRating", "RatingsPresentationConfig", "Icon", "SummaryContent", "CustomerReviews", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReviewSummary extends Message {

    @NotNull
    public static final ProtoAdapter<ReviewSummary> ADAPTER = new ik(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ReviewSummary.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ReviewSummary", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/review_summary.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "backgroundGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final LinearGradient background_gradient;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "ctaGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final LinearGradient cta_gradient;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ReviewSummary$CustomerReviews#ADAPTER", jsonName = "customerReviews", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final CustomerReviews customer_reviews;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final ImageInfoLayoutCard.ItemStyle item_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaCard#ADAPTER", jsonName = CardContainer.Types.TYPE_MEDIA, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final MediaCard media_card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ReviewSummary$Ratings#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Ratings rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ratingImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String rating_image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String summary;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ReviewSummary$SummaryContent#ADAPTER", jsonName = "summaryContent", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final SummaryContent summary_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title_logo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleLogos", label = WireField.Label.REPEATED, schemaIndex = 11, tag = 12)
    @NotNull
    private final List<String> title_logos;

    public ReviewSummary(String str, String str2, Ratings ratings, String str3, String str4, MediaCard mediaCard, ImageInfoLayoutCard.ItemStyle itemStyle, Cta cta, LinearGradient linearGradient, LinearGradient linearGradient2, String str5, List list, ScrollAnchor scrollAnchor, SummaryContent summaryContent, CustomerReviews customerReviews, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : ratings, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? null : mediaCard, (i2 & 64) != 0 ? null : itemStyle, (i2 & 128) != 0 ? null : cta, (i2 & 256) != 0 ? null : linearGradient, (i2 & 512) != 0 ? null : linearGradient2, (i2 & 1024) == 0 ? str5 : "", (i2 & Barcode.FORMAT_PDF417) != 0 ? EmptyList.f87280a : list, (i2 & 4096) != 0 ? null : scrollAnchor, (i2 & 8192) != 0 ? null : summaryContent, (i2 & 16384) != 0 ? null : customerReviews, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static ReviewSummary a(ReviewSummary reviewSummary, Ratings ratings, MediaCard mediaCard, ImageInfoLayoutCard.ItemStyle itemStyle, Cta cta, LinearGradient linearGradient, LinearGradient linearGradient2, ScrollAnchor scrollAnchor, SummaryContent summaryContent, CustomerReviews customerReviews, ByteString byteString) {
        String str = reviewSummary.title;
        String str2 = reviewSummary.title_logo;
        String str3 = reviewSummary.rating_image_id;
        String str4 = reviewSummary.summary;
        String str5 = reviewSummary.id;
        List<String> list = reviewSummary.title_logos;
        reviewSummary.getClass();
        return new ReviewSummary(str, str2, ratings, str3, str4, mediaCard, itemStyle, cta, linearGradient, linearGradient2, str5, list, scrollAnchor, summaryContent, customerReviews, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReviewSummary)) {
            return false;
        }
        ReviewSummary reviewSummary = (ReviewSummary) obj;
        return Intrinsics.e(unknownFields(), reviewSummary.unknownFields()) && Intrinsics.e(this.title, reviewSummary.title) && Intrinsics.e(this.title_logo, reviewSummary.title_logo) && Intrinsics.e(this.rating, reviewSummary.rating) && Intrinsics.e(this.rating_image_id, reviewSummary.rating_image_id) && Intrinsics.e(this.summary, reviewSummary.summary) && Intrinsics.e(this.media_card, reviewSummary.media_card) && Intrinsics.e(this.item_style, reviewSummary.item_style) && Intrinsics.e(this.cta, reviewSummary.cta) && Intrinsics.e(this.background_gradient, reviewSummary.background_gradient) && Intrinsics.e(this.cta_gradient, reviewSummary.cta_gradient) && Intrinsics.e(this.id, reviewSummary.id) && Intrinsics.e(this.title_logos, reviewSummary.title_logos) && Intrinsics.e(this.scroll_anchor, reviewSummary.scroll_anchor) && Intrinsics.e(this.summary_content, reviewSummary.summary_content) && Intrinsics.e(this.customer_reviews, reviewSummary.customer_reviews);
    }

    public final LinearGradient getBackground_gradient() {
        return this.background_gradient;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final LinearGradient getCta_gradient() {
        return this.cta_gradient;
    }

    public final CustomerReviews getCustomer_reviews() {
        return this.customer_reviews;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final ImageInfoLayoutCard.ItemStyle getItem_style() {
        return this.item_style;
    }

    public final MediaCard getMedia_card() {
        return this.media_card;
    }

    public final Ratings getRating() {
        return this.rating;
    }

    @NotNull
    public final String getRating_image_id() {
        return this.rating_image_id;
    }

    public final ScrollAnchor getScroll_anchor() {
        return this.scroll_anchor;
    }

    @NotNull
    public final String getSummary() {
        return this.summary;
    }

    public final SummaryContent getSummary_content() {
        return this.summary_content;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitle_logo() {
        return this.title_logo;
    }

    @NotNull
    public final List<String> getTitle_logos() {
        return this.title_logos;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.title_logo);
        Ratings ratings = this.rating;
        int iB2 = defpackage.w.b(defpackage.w.b((iB + (ratings != null ? ratings.hashCode() : 0)) * 37, 37, this.rating_image_id), 37, this.summary);
        MediaCard mediaCard = this.media_card;
        int iHashCode = (iB2 + (mediaCard != null ? mediaCard.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        int iHashCode2 = (iHashCode + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode3 = (iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37;
        LinearGradient linearGradient = this.background_gradient;
        int iHashCode4 = (iHashCode3 + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37;
        LinearGradient linearGradient2 = this.cta_gradient;
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b((iHashCode4 + (linearGradient2 != null ? linearGradient2.hashCode() : 0)) * 37, 37, this.id), 37, this.title_logos);
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iHashCode5 = (iD + (scrollAnchor != null ? scrollAnchor.hashCode() : 0)) * 37;
        SummaryContent summaryContent = this.summary_content;
        int iHashCode6 = (iHashCode5 + (summaryContent != null ? summaryContent.hashCode() : 0)) * 37;
        CustomerReviews customerReviews = this.customer_reviews;
        int iHashCode7 = iHashCode6 + (customerReviews != null ? customerReviews.hashCode() : 0);
        this.hashCode = iHashCode7;
        return iHashCode7;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("title_logo=", Internal.sanitize(this.title_logo), arrayList);
        Ratings ratings = this.rating;
        if (ratings != null) {
            arrayList.add("rating=" + ratings);
        }
        com.google.android.gms.internal.ads.a.v("rating_image_id=", Internal.sanitize(this.rating_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("summary=", Internal.sanitize(this.summary), arrayList);
        MediaCard mediaCard = this.media_card;
        if (mediaCard != null) {
            arrayList.add("media_card=" + mediaCard);
        }
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("item_style=", itemStyle, arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        LinearGradient linearGradient = this.background_gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("background_gradient=", linearGradient, arrayList);
        }
        LinearGradient linearGradient2 = this.cta_gradient;
        if (linearGradient2 != null) {
            com.appsflyer.internal.k.w("cta_gradient=", linearGradient2, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        if (!this.title_logos.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("title_logos=", Internal.sanitize(this.title_logos), arrayList);
        }
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        SummaryContent summaryContent = this.summary_content;
        if (summaryContent != null) {
            arrayList.add("summary_content=" + summaryContent);
        }
        CustomerReviews customerReviews = this.customer_reviews;
        if (customerReviews != null) {
            arrayList.add("customer_reviews=" + customerReviews);
        }
        return CollectionsKt.b0(arrayList, ", ", "ReviewSummary{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Ratings;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$AggregatedRating;", "aggregated_rating", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$RatingsPresentationConfig;", "ratings_presentation_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$AggregatedRating;Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$RatingsPresentationConfig;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$AggregatedRating;", "getAggregated_rating", "()Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$AggregatedRating;", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$RatingsPresentationConfig;", "getRatings_presentation_config", "()Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$RatingsPresentationConfig;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Ratings extends Message {

        @NotNull
        public static final ProtoAdapter<Ratings> ADAPTER = new mk(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Ratings.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ReviewSummary.Ratings", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/review_summary.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ReviewSummary$AggregatedRating#ADAPTER", jsonName = "aggregatedRating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final AggregatedRating aggregated_rating;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ReviewSummary$RatingsPresentationConfig#ADAPTER", jsonName = "ratingsPresentationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final RatingsPresentationConfig ratings_presentation_config;

        public /* synthetic */ Ratings(AggregatedRating aggregatedRating, RatingsPresentationConfig ratingsPresentationConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : aggregatedRating, (i2 & 2) != 0 ? null : ratingsPresentationConfig, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Ratings)) {
                return false;
            }
            Ratings ratings = (Ratings) obj;
            return Intrinsics.e(unknownFields(), ratings.unknownFields()) && Intrinsics.e(this.aggregated_rating, ratings.aggregated_rating) && Intrinsics.e(this.ratings_presentation_config, ratings.ratings_presentation_config);
        }

        public final AggregatedRating getAggregated_rating() {
            return this.aggregated_rating;
        }

        public final RatingsPresentationConfig getRatings_presentation_config() {
            return this.ratings_presentation_config;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            AggregatedRating aggregatedRating = this.aggregated_rating;
            int iHashCode2 = (iHashCode + (aggregatedRating != null ? aggregatedRating.hashCode() : 0)) * 37;
            RatingsPresentationConfig ratingsPresentationConfig = this.ratings_presentation_config;
            int iHashCode3 = iHashCode2 + (ratingsPresentationConfig != null ? ratingsPresentationConfig.hashCode() : 0);
            this.hashCode = iHashCode3;
            return iHashCode3;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            AggregatedRating aggregatedRating = this.aggregated_rating;
            if (aggregatedRating != null) {
                arrayList.add("aggregated_rating=" + aggregatedRating);
            }
            RatingsPresentationConfig ratingsPresentationConfig = this.ratings_presentation_config;
            if (ratingsPresentationConfig != null) {
                arrayList.add("ratings_presentation_config=" + ratingsPresentationConfig);
            }
            return CollectionsKt.b0(arrayList, ", ", "Ratings{", "}", null, 56);
        }

        public Ratings() {
            this(null, null, null, 7, null);
        }

        public Ratings(AggregatedRating aggregatedRating, RatingsPresentationConfig ratingsPresentationConfig, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.aggregated_rating = aggregatedRating;
            this.ratings_presentation_config = ratingsPresentationConfig;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$AggregatedRating;", "Lcom/squareup/wire/Message;", "", "", "rating", "rating_count", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getRating", "()Ljava/lang/String;", "getRating_count", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class AggregatedRating extends Message {

        @NotNull
        public static final ProtoAdapter<AggregatedRating> ADAPTER = new hk(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AggregatedRating.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ReviewSummary.AggregatedRating", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/review_summary.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String rating;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ratingCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String rating_count;

        public /* synthetic */ AggregatedRating(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static AggregatedRating a(AggregatedRating aggregatedRating, ByteString byteString) {
            String str = aggregatedRating.rating;
            String str2 = aggregatedRating.rating_count;
            aggregatedRating.getClass();
            return new AggregatedRating(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AggregatedRating)) {
                return false;
            }
            AggregatedRating aggregatedRating = (AggregatedRating) obj;
            return Intrinsics.e(unknownFields(), aggregatedRating.unknownFields()) && Intrinsics.e(this.rating, aggregatedRating.rating) && Intrinsics.e(this.rating_count, aggregatedRating.rating_count);
        }

        @NotNull
        public final String getRating() {
            return this.rating;
        }

        @NotNull
        public final String getRating_count() {
            return this.rating_count;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.rating_count.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.rating);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("rating=", Internal.sanitize(this.rating), arrayList);
            com.google.android.gms.internal.ads.a.v("rating_count=", Internal.sanitize(this.rating_count), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "AggregatedRating{", "}", null, 56);
        }

        public AggregatedRating() {
            this(null, null, null, 7, null);
        }

        public AggregatedRating(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.rating = str;
            this.rating_count = str2;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Icon;", "Lcom/squareup/wire/Message;", "", "", "icon_id", "", ComposeSessionReplayConstants.CSS.HEIGHT, ComposeSessionReplayConstants.CSS.WIDTH, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;IILokio/ByteString;)V", "Ljava/lang/String;", "getIcon_id", "()Ljava/lang/String;", "I", "getHeight", "()I", "getWidth", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Icon extends Message {

        @NotNull
        public static final ProtoAdapter<Icon> ADAPTER = new lk(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Icon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ReviewSummary.Icon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/review_summary.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final int height;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String icon_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int width;

        public /* synthetic */ Icon(String str, int i2, int i3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static Icon a(Icon icon, ByteString byteString) {
            String str = icon.icon_id;
            int i2 = icon.height;
            int i3 = icon.width;
            icon.getClass();
            return new Icon(str, i2, i3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) obj;
            return Intrinsics.e(unknownFields(), icon.unknownFields()) && Intrinsics.e(this.icon_id, icon.icon_id) && this.height == icon.height && this.width == icon.width;
        }

        public final int getHeight() {
            return this.height;
        }

        @NotNull
        public final String getIcon_id() {
            return this.icon_id;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Integer.hashCode(this.width) + androidx.camera.camera2.internal.l.b(this.height, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon_id), 37);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("icon_id=", Internal.sanitize(this.icon_id), arrayList);
            com.appsflyer.internal.k.q(this.height, "height=", arrayList);
            com.appsflyer.internal.k.q(this.width, "width=", arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Icon{", "}", null, 56);
        }

        public Icon() {
            this(null, 0, 0, null, 15, null);
        }

        public Icon(@NotNull String str, int i2, int i3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.icon_id = str;
            this.height = i2;
            this.width = i3;
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#BU\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$CustomerReviews;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "title_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "title_font", "", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$CustomerReviews$CustomerReview;", "customer_review", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "", "item_spacing", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;FLokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getTitle_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getTitle_font", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "F", "getItem_spacing", "()F", "Ljava/util/List;", "getCustomer_review", "()Ljava/util/List;", "CustomerReview", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CustomerReviews extends Message {

        @NotNull
        public static final ProtoAdapter<CustomerReviews> ADAPTER = new jk(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CustomerReviews.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ReviewSummary.CustomerReviews", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/review_summary.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final ContainerStyle container_style;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ReviewSummary$CustomerReviews$CustomerReview#ADAPTER", jsonName = "customerReview", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
        @NotNull
        private final List<CustomerReview> customer_review;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemSpacing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final float item_spacing;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String title_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "titleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final FontName title_font;

        public CustomerReviews(String str, String str2, FontName fontName, List list, ContainerStyle containerStyle, float f2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? null : containerStyle, (i2 & 32) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static CustomerReviews a(CustomerReviews customerReviews, List list, ContainerStyle containerStyle, ByteString byteString) {
            String str = customerReviews.title;
            String str2 = customerReviews.title_color;
            FontName fontName = customerReviews.title_font;
            float f2 = customerReviews.item_spacing;
            customerReviews.getClass();
            return new CustomerReviews(str, str2, fontName, list, containerStyle, f2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CustomerReviews)) {
                return false;
            }
            CustomerReviews customerReviews = (CustomerReviews) obj;
            return Intrinsics.e(unknownFields(), customerReviews.unknownFields()) && Intrinsics.e(this.title, customerReviews.title) && Intrinsics.e(this.title_color, customerReviews.title_color) && Intrinsics.e(this.title_font, customerReviews.title_font) && Intrinsics.e(this.customer_review, customerReviews.customer_review) && Intrinsics.e(this.container_style, customerReviews.container_style) && this.item_spacing == customerReviews.item_spacing;
        }

        public final ContainerStyle getContainer_style() {
            return this.container_style;
        }

        @NotNull
        public final List<CustomerReview> getCustomer_review() {
            return this.customer_review;
        }

        public final float getItem_spacing() {
            return this.item_spacing;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getTitle_color() {
            return this.title_color;
        }

        @NotNull
        public final FontName getTitle_font() {
            return this.title_font;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iD = androidx.camera.camera2.internal.l.d(com.swiggy.assure.v1.x0.a(this.title_font, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.title_color), 37), 37, this.customer_review);
            ContainerStyle containerStyle = this.container_style;
            int iHashCode = Float.hashCode(this.item_spacing) + ((iD + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            com.google.android.gms.internal.ads.a.v("title_color=", Internal.sanitize(this.title_color), arrayList);
            com.google.android.gms.internal.ads.a.s("title_font=", this.title_font, arrayList);
            if (!this.customer_review.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("customer_review=", arrayList, this.customer_review);
            }
            ContainerStyle containerStyle = this.container_style;
            if (containerStyle != null) {
                com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
            }
            com.google.android.gms.internal.ads.a.p("item_spacing=", this.item_spacing, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "CustomerReviews{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$CustomerReviews$CustomerReview;", "Lcom/squareup/wire/Message;", "", "", "user_name", "", "rating", FirebaseAnalytics.Param.CONTENT, "content_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "content_font", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getUser_name", "()Ljava/lang/String;", "I", "getRating", "()I", "getContent", "getContent_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getContent_font", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class CustomerReview extends Message {

            @NotNull
            public static final ProtoAdapter<CustomerReview> ADAPTER = new kk(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CustomerReview.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ReviewSummary.CustomerReviews.CustomerReview", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/review_summary.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
            private final ContainerStyle container_style;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String content;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "contentColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            @NotNull
            private final String content_color;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "contentFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
            @NotNull
            private final FontName content_font;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final int rating;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "userName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String user_name;

            public /* synthetic */ CustomerReview(String str, int i2, String str2, String str3, FontName fontName, ContainerStyle containerStyle, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i3 & 32) != 0 ? null : containerStyle, (i3 & 64) != 0 ? ByteString.f88811d : byteString);
            }

            public static CustomerReview a(CustomerReview customerReview, ContainerStyle containerStyle, ByteString byteString) {
                String str = customerReview.user_name;
                int i2 = customerReview.rating;
                String str2 = customerReview.content;
                String str3 = customerReview.content_color;
                FontName fontName = customerReview.content_font;
                customerReview.getClass();
                return new CustomerReview(str, i2, str2, str3, fontName, containerStyle, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof CustomerReview)) {
                    return false;
                }
                CustomerReview customerReview = (CustomerReview) obj;
                return Intrinsics.e(unknownFields(), customerReview.unknownFields()) && Intrinsics.e(this.user_name, customerReview.user_name) && this.rating == customerReview.rating && Intrinsics.e(this.content, customerReview.content) && Intrinsics.e(this.content_color, customerReview.content_color) && Intrinsics.e(this.content_font, customerReview.content_font) && Intrinsics.e(this.container_style, customerReview.container_style);
            }

            public final ContainerStyle getContainer_style() {
                return this.container_style;
            }

            @NotNull
            public final String getContent() {
                return this.content;
            }

            @NotNull
            public final String getContent_color() {
                return this.content_color;
            }

            @NotNull
            public final FontName getContent_font() {
                return this.content_font;
            }

            public final int getRating() {
                return this.rating;
            }

            @NotNull
            public final String getUser_name() {
                return this.user_name;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iA = com.swiggy.assure.v1.x0.a(this.content_font, defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.rating, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.user_name), 37), 37, this.content), 37, this.content_color), 37);
                ContainerStyle containerStyle = this.container_style;
                int iHashCode = iA + (containerStyle != null ? containerStyle.hashCode() : 0);
                this.hashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.squareup.wire.Message
            public final /* synthetic */ Message.Builder newBuilder() {
                throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
            }

            @Override // com.squareup.wire.Message
            public final String toString() {
                ArrayList arrayList = new ArrayList();
                com.google.android.gms.internal.ads.a.v("user_name=", Internal.sanitize(this.user_name), arrayList);
                com.appsflyer.internal.k.q(this.rating, "rating=", arrayList);
                com.google.android.gms.internal.ads.a.v("content=", Internal.sanitize(this.content), arrayList);
                com.google.android.gms.internal.ads.a.v("content_color=", Internal.sanitize(this.content_color), arrayList);
                com.google.android.gms.internal.ads.a.s("content_font=", this.content_font, arrayList);
                ContainerStyle containerStyle = this.container_style;
                if (containerStyle != null) {
                    com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
                }
                return CollectionsKt.b0(arrayList, ", ", "CustomerReview{", "}", null, 56);
            }

            public CustomerReview() {
                this(null, 0, null, null, null, null, null, 127, null);
            }

            public CustomerReview(@NotNull String str, int i2, @NotNull String str2, @NotNull String str3, @NotNull FontName fontName, ContainerStyle containerStyle, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.user_name = str;
                this.rating = i2;
                this.content = str2;
                this.content_color = str3;
                this.content_font = fontName;
                this.container_style = containerStyle;
            }
        }

        public CustomerReviews() {
            this(null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 127, null);
        }

        public CustomerReviews(@NotNull String str, @NotNull String str2, @NotNull FontName fontName, @NotNull List<CustomerReview> list, ContainerStyle containerStyle, float f2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.title_color = str2;
            this.title_font = fontName;
            this.container_style = containerStyle;
            this.item_spacing = f2;
            this.customer_review = Internal.immutableCopyOf("customer_review", list);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BY\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013R\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$SummaryContent;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Icon;", "title_icon", "title_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "title_font", FirebaseAnalytics.Param.CONTENT, "content_color", "content_font", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Icon;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Icon;", "getTitle_icon", "()Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Icon;", "getTitle_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getTitle_font", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getContent", "getContent_color", "getContent_font", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class SummaryContent extends Message {

        @NotNull
        public static final ProtoAdapter<SummaryContent> ADAPTER = new ok(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SummaryContent.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ReviewSummary.SummaryContent", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/review_summary.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String content;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "contentColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final String content_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "contentFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final FontName content_font;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String title_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "titleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final FontName title_font;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ReviewSummary$Icon#ADAPTER", jsonName = "titleIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Icon title_icon;

        public /* synthetic */ SummaryContent(String str, Icon icon, String str2, FontName fontName, String str3, String str4, FontName fontName2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : icon, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName2, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
        }

        public static SummaryContent a(SummaryContent summaryContent, Icon icon, ByteString byteString) {
            String str = summaryContent.title;
            String str2 = summaryContent.title_color;
            FontName fontName = summaryContent.title_font;
            String str3 = summaryContent.content;
            String str4 = summaryContent.content_color;
            FontName fontName2 = summaryContent.content_font;
            summaryContent.getClass();
            return new SummaryContent(str, icon, str2, fontName, str3, str4, fontName2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SummaryContent)) {
                return false;
            }
            SummaryContent summaryContent = (SummaryContent) obj;
            return Intrinsics.e(unknownFields(), summaryContent.unknownFields()) && Intrinsics.e(this.title, summaryContent.title) && Intrinsics.e(this.title_icon, summaryContent.title_icon) && Intrinsics.e(this.title_color, summaryContent.title_color) && Intrinsics.e(this.title_font, summaryContent.title_font) && Intrinsics.e(this.content, summaryContent.content) && Intrinsics.e(this.content_color, summaryContent.content_color) && Intrinsics.e(this.content_font, summaryContent.content_font);
        }

        @NotNull
        public final String getContent() {
            return this.content;
        }

        @NotNull
        public final String getContent_color() {
            return this.content_color;
        }

        @NotNull
        public final FontName getContent_font() {
            return this.content_font;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getTitle_color() {
            return this.title_color;
        }

        @NotNull
        public final FontName getTitle_font() {
            return this.title_font;
        }

        public final Icon getTitle_icon() {
            return this.title_icon;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title);
            Icon icon = this.title_icon;
            int iHashCode = this.content_font.hashCode() + defpackage.w.b(defpackage.w.b(com.swiggy.assure.v1.x0.a(this.title_font, defpackage.w.b((iB + (icon != null ? icon.hashCode() : 0)) * 37, 37, this.title_color), 37), 37, this.content), 37, this.content_color);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
            Icon icon = this.title_icon;
            if (icon != null) {
                arrayList.add("title_icon=" + icon);
            }
            com.google.android.gms.internal.ads.a.v("title_color=", Internal.sanitize(this.title_color), arrayList);
            com.google.android.gms.internal.ads.a.s("title_font=", this.title_font, arrayList);
            com.google.android.gms.internal.ads.a.v("content=", Internal.sanitize(this.content), arrayList);
            com.google.android.gms.internal.ads.a.v("content_color=", Internal.sanitize(this.content_color), arrayList);
            com.google.android.gms.internal.ads.a.s("content_font=", this.content_font, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "SummaryContent{", "}", null, 56);
        }

        public SummaryContent() {
            this(null, null, null, null, null, null, null, null, 255, null);
        }

        public SummaryContent(@NotNull String str, Icon icon, @NotNull String str2, @NotNull FontName fontName, @NotNull String str3, @NotNull String str4, @NotNull FontName fontName2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.title_icon = icon;
            this.title_color = str2;
            this.title_font = fontName;
            this.content = str3;
            this.content_color = str4;
            this.content_font = fontName2;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$RatingsPresentationConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "bg_gradient", "", "icon_color", "text_color", "count_text_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "font_name", "count_font_name", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Icon;", "icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/FontName;Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Icon;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getBg_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Ljava/lang/String;", "getIcon_color", "()Ljava/lang/String;", "getText_color", "getCount_text_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getFont_name", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getCount_font_name", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Icon;", "getIcon", "()Lcom/swiggy/gandalf/widgets/v2/ReviewSummary$Icon;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class RatingsPresentationConfig extends Message {

        @NotNull
        public static final ProtoAdapter<RatingsPresentationConfig> ADAPTER = new nk(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RatingsPresentationConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ReviewSummary.RatingsPresentationConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/review_summary.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "bgGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final LinearGradient bg_gradient;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "countFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final FontName count_font_name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "countTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String count_text_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "fontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final FontName font_name;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ReviewSummary$Icon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final Icon icon;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String icon_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String text_color;

        public /* synthetic */ RatingsPresentationConfig(LinearGradient linearGradient, String str, String str2, String str3, FontName fontName, FontName fontName2, Icon icon, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : linearGradient, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 32) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName2, (i2 & 64) != 0 ? null : icon, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
        }

        public static RatingsPresentationConfig a(RatingsPresentationConfig ratingsPresentationConfig, LinearGradient linearGradient, Icon icon, ByteString byteString) {
            String str = ratingsPresentationConfig.icon_color;
            String str2 = ratingsPresentationConfig.text_color;
            String str3 = ratingsPresentationConfig.count_text_color;
            FontName fontName = ratingsPresentationConfig.font_name;
            FontName fontName2 = ratingsPresentationConfig.count_font_name;
            ratingsPresentationConfig.getClass();
            return new RatingsPresentationConfig(linearGradient, str, str2, str3, fontName, fontName2, icon, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RatingsPresentationConfig)) {
                return false;
            }
            RatingsPresentationConfig ratingsPresentationConfig = (RatingsPresentationConfig) obj;
            return Intrinsics.e(unknownFields(), ratingsPresentationConfig.unknownFields()) && Intrinsics.e(this.bg_gradient, ratingsPresentationConfig.bg_gradient) && Intrinsics.e(this.icon_color, ratingsPresentationConfig.icon_color) && Intrinsics.e(this.text_color, ratingsPresentationConfig.text_color) && Intrinsics.e(this.count_text_color, ratingsPresentationConfig.count_text_color) && Intrinsics.e(this.font_name, ratingsPresentationConfig.font_name) && Intrinsics.e(this.count_font_name, ratingsPresentationConfig.count_font_name) && Intrinsics.e(this.icon, ratingsPresentationConfig.icon);
        }

        public final LinearGradient getBg_gradient() {
            return this.bg_gradient;
        }

        @NotNull
        public final FontName getCount_font_name() {
            return this.count_font_name;
        }

        @NotNull
        public final String getCount_text_color() {
            return this.count_text_color;
        }

        @NotNull
        public final FontName getFont_name() {
            return this.font_name;
        }

        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getIcon_color() {
            return this.icon_color;
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            LinearGradient linearGradient = this.bg_gradient;
            int iA = com.swiggy.assure.v1.x0.a(this.count_font_name, com.swiggy.assure.v1.x0.a(this.font_name, defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37, 37, this.icon_color), 37, this.text_color), 37, this.count_text_color), 37), 37);
            Icon icon = this.icon;
            int iHashCode2 = iA + (icon != null ? icon.hashCode() : 0);
            this.hashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            LinearGradient linearGradient = this.bg_gradient;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("bg_gradient=", linearGradient, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("icon_color=", Internal.sanitize(this.icon_color), arrayList);
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("count_text_color=", Internal.sanitize(this.count_text_color), arrayList);
            com.google.android.gms.internal.ads.a.s("font_name=", this.font_name, arrayList);
            com.google.android.gms.internal.ads.a.s("count_font_name=", this.count_font_name, arrayList);
            Icon icon = this.icon;
            if (icon != null) {
                arrayList.add("icon=" + icon);
            }
            return CollectionsKt.b0(arrayList, ", ", "RatingsPresentationConfig{", "}", null, 56);
        }

        public RatingsPresentationConfig() {
            this(null, null, null, null, null, null, null, null, 255, null);
        }

        public RatingsPresentationConfig(LinearGradient linearGradient, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull FontName fontName, @NotNull FontName fontName2, Icon icon, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.bg_gradient = linearGradient;
            this.icon_color = str;
            this.text_color = str2;
            this.count_text_color = str3;
            this.font_name = fontName;
            this.count_font_name = fontName2;
            this.icon = icon;
        }
    }

    public ReviewSummary() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    public ReviewSummary(@NotNull String str, @NotNull String str2, Ratings ratings, @NotNull String str3, @NotNull String str4, MediaCard mediaCard, ImageInfoLayoutCard.ItemStyle itemStyle, Cta cta, LinearGradient linearGradient, LinearGradient linearGradient2, @NotNull String str5, @NotNull List<String> list, ScrollAnchor scrollAnchor, SummaryContent summaryContent, CustomerReviews customerReviews, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.title_logo = str2;
        this.rating = ratings;
        this.rating_image_id = str3;
        this.summary = str4;
        this.media_card = mediaCard;
        this.item_style = itemStyle;
        this.cta = cta;
        this.background_gradient = linearGradient;
        this.cta_gradient = linearGradient2;
        this.id = str5;
        this.scroll_anchor = scrollAnchor;
        this.summary_content = summaryContent;
        this.customer_reviews = customerReviews;
        this.title_logos = Internal.immutableCopyOf("title_logos", list);
    }
}
