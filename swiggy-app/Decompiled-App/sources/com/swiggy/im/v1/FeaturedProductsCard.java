package com.swiggy.im.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B«\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b(\u0010$R\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b)\u0010$R\u001a\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b*\u0010$R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00104\u001a\u0004\b5\u00106R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u00107\u001a\u0004\b8\u00109R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010:\u001a\u0004\b;\u0010<R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010:\u001a\u0004\b=\u0010<¨\u0006>"}, d2 = {"Lcom/swiggy/im/v1/FeaturedProductsCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType;", "view_type", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/im/v1/Header;", "header_", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "sub_text", "loader_text", "Lcom/swiggy/im/v1/FeaturedProductsCardStyling;", "styling", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "Lcom/swiggy/im/v1/Feature;", "features", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "item_style", "Lcom/swiggy/im/v1/Item;", FirebaseAnalytics.Param.ITEMS, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "media_info_layout_card", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType;Ljava/lang/String;Lcom/swiggy/im/v1/Header;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/FeaturedProductsCardStyling;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType;", "getView_type", "()Lcom/swiggy/im/v1/FeaturedProductsWidgetViewType;", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "Lcom/swiggy/im/v1/Header;", "getHeader_", "()Lcom/swiggy/im/v1/Header;", "getText", "getSub_text", "getLoader_text", "Lcom/swiggy/im/v1/FeaturedProductsCardStyling;", "getStyling", "()Lcom/swiggy/im/v1/FeaturedProductsCardStyling;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "getMedia_info_layout_card", "()Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "Ljava/util/List;", "getFeatures", "()Ljava/util/List;", "getItems", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FeaturedProductsCard extends Message {

    @NotNull
    public static final ProtoAdapter<FeaturedProductsCard> ADAPTER = new m0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FeaturedProductsCard.class), "type.googleapis.com/swiggy.im.v1.FeaturedProductsCard", Syntax.PROTO_3, null, "swiggy/im/v1/featured_products_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.im.v1.Feature#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 8, tag = 9)
    @NotNull
    private final List<Feature> features;

    @WireField(adapter = "com.swiggy.im.v1.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Header header_;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final ImageInfoLayoutCard.ItemStyle item_style;

    @WireField(adapter = "com.swiggy.im.v1.Item#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 10, tag = 11)
    @NotNull
    private final List<Item> items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "loaderText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String loader_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard#ADAPTER", jsonName = "mediaInfoLayoutCard", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final MediaInfoLayoutCard media_info_layout_card;

    @WireField(adapter = "com.swiggy.im.v1.FeaturedProductsCardStyling#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final FeaturedProductsCardStyling styling;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String sub_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String text;

    @WireField(adapter = "com.swiggy.im.v1.FeaturedProductsWidgetViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final FeaturedProductsWidgetViewType view_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String widget_id;

    public FeaturedProductsCard(FeaturedProductsWidgetViewType featuredProductsWidgetViewType, String str, Header header, String str2, String str3, String str4, FeaturedProductsCardStyling featuredProductsCardStyling, Cta cta, List list, ImageInfoLayoutCard.ItemStyle itemStyle, List list2, Analytics analytics, MediaInfoLayoutCard mediaInfoLayoutCard, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? FeaturedProductsWidgetViewType.FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID.INSTANCE : featuredProductsWidgetViewType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : header, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) == 0 ? str4 : "", (i2 & 64) != 0 ? null : featuredProductsCardStyling, (i2 & 128) != 0 ? null : cta, (i2 & 256) != 0 ? EmptyList.f87280a : list, (i2 & 512) != 0 ? null : itemStyle, (i2 & 1024) != 0 ? EmptyList.f87280a : list2, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : analytics, (i2 & 4096) == 0 ? mediaInfoLayoutCard : null, (i2 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static FeaturedProductsCard a(FeaturedProductsCard featuredProductsCard, Header header, FeaturedProductsCardStyling featuredProductsCardStyling, Cta cta, List list, ImageInfoLayoutCard.ItemStyle itemStyle, List list2, Analytics analytics, MediaInfoLayoutCard mediaInfoLayoutCard, ByteString byteString) {
        FeaturedProductsWidgetViewType featuredProductsWidgetViewType = featuredProductsCard.view_type;
        String str = featuredProductsCard.widget_id;
        String str2 = featuredProductsCard.text;
        String str3 = featuredProductsCard.sub_text;
        String str4 = featuredProductsCard.loader_text;
        featuredProductsCard.getClass();
        return new FeaturedProductsCard(featuredProductsWidgetViewType, str, header, str2, str3, str4, featuredProductsCardStyling, cta, list, itemStyle, list2, analytics, mediaInfoLayoutCard, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeaturedProductsCard)) {
            return false;
        }
        FeaturedProductsCard featuredProductsCard = (FeaturedProductsCard) obj;
        return Intrinsics.e(unknownFields(), featuredProductsCard.unknownFields()) && Intrinsics.e(this.view_type, featuredProductsCard.view_type) && Intrinsics.e(this.widget_id, featuredProductsCard.widget_id) && Intrinsics.e(this.header_, featuredProductsCard.header_) && Intrinsics.e(this.text, featuredProductsCard.text) && Intrinsics.e(this.sub_text, featuredProductsCard.sub_text) && Intrinsics.e(this.loader_text, featuredProductsCard.loader_text) && Intrinsics.e(this.styling, featuredProductsCard.styling) && Intrinsics.e(this.cta, featuredProductsCard.cta) && Intrinsics.e(this.features, featuredProductsCard.features) && Intrinsics.e(this.item_style, featuredProductsCard.item_style) && Intrinsics.e(this.items, featuredProductsCard.items) && Intrinsics.e(this.analytics, featuredProductsCard.analytics) && Intrinsics.e(this.media_info_layout_card, featuredProductsCard.media_info_layout_card);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<Feature> getFeatures() {
        return this.features;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    public final ImageInfoLayoutCard.ItemStyle getItem_style() {
        return this.item_style;
    }

    @NotNull
    public final List<Item> getItems() {
        return this.items;
    }

    @NotNull
    public final String getLoader_text() {
        return this.loader_text;
    }

    public final MediaInfoLayoutCard getMedia_info_layout_card() {
        return this.media_info_layout_card;
    }

    public final FeaturedProductsCardStyling getStyling() {
        return this.styling;
    }

    @NotNull
    public final String getSub_text() {
        return this.sub_text;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final FeaturedProductsWidgetViewType getView_type() {
        return this.view_type;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b((this.view_type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.widget_id);
        Header header = this.header_;
        int iB2 = defpackage.w.b(defpackage.w.b(defpackage.w.b((iB + (header != null ? header.hashCode() : 0)) * 37, 37, this.text), 37, this.sub_text), 37, this.loader_text);
        FeaturedProductsCardStyling featuredProductsCardStyling = this.styling;
        int iHashCode = (iB2 + (featuredProductsCardStyling != null ? featuredProductsCardStyling.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.features);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        int iD2 = androidx.camera.camera2.internal.l.d((iD + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37, 37, this.items);
        Analytics analytics = this.analytics;
        int iHashCode2 = (iD2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        MediaInfoLayoutCard mediaInfoLayoutCard = this.media_info_layout_card;
        int iHashCode3 = iHashCode2 + (mediaInfoLayoutCard != null ? mediaInfoLayoutCard.hashCode() : 0);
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
        arrayList.add("view_type=" + this.view_type);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        Header header = this.header_;
        if (header != null) {
            arrayList.add("header_=" + header);
        }
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
        com.google.android.gms.internal.ads.a.v("loader_text=", Internal.sanitize(this.loader_text), arrayList);
        FeaturedProductsCardStyling featuredProductsCardStyling = this.styling;
        if (featuredProductsCardStyling != null) {
            arrayList.add("styling=" + featuredProductsCardStyling);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        if (!this.features.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("features=", arrayList, this.features);
        }
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("item_style=", itemStyle, arrayList);
        }
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        MediaInfoLayoutCard mediaInfoLayoutCard = this.media_info_layout_card;
        if (mediaInfoLayoutCard != null) {
            arrayList.add("media_info_layout_card=" + mediaInfoLayoutCard);
        }
        return CollectionsKt.b0(arrayList, ", ", "FeaturedProductsCard{", "}", null, 56);
    }

    public FeaturedProductsCard() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public FeaturedProductsCard(@NotNull FeaturedProductsWidgetViewType featuredProductsWidgetViewType, @NotNull String str, Header header, @NotNull String str2, @NotNull String str3, @NotNull String str4, FeaturedProductsCardStyling featuredProductsCardStyling, Cta cta, @NotNull List<Feature> list, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull List<Item> list2, Analytics analytics, MediaInfoLayoutCard mediaInfoLayoutCard, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.view_type = featuredProductsWidgetViewType;
        this.widget_id = str;
        this.header_ = header;
        this.text = str2;
        this.sub_text = str3;
        this.loader_text = str4;
        this.styling = featuredProductsCardStyling;
        this.cta = cta;
        this.item_style = itemStyle;
        this.analytics = analytics;
        this.media_info_layout_card = mediaInfoLayoutCard;
        this.features = Internal.immutableCopyOf("features", list);
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list2);
    }
}
