package com.swiggy.im.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002ABB»\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\"R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\"R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b+\u0010\"R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b,\u0010\"R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b-\u0010\"R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00104\u001a\u0004\b5\u00106R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00107\u001a\u0004\b8\u00109R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010:\u001a\u0004\b;\u0010<R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\b>\u0010?R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010=\u001a\u0004\b@\u0010?¨\u0006C"}, d2 = {"Lcom/swiggy/im/v1/InlineBanner;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "logo_id", "creative_asset_id", "Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType;", "creative_asset_type", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "", "Lcom/swiggy/im/v1/Item;", FirebaseAnalytics.Param.ITEMS, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "ad_tag", "collection_id", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "view_type", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "item_style", "Lcom/swiggy/im/v1/InlineBanner$WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "header_items", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;Lcom/swiggy/gandalf/widgets/v2/Layout;Lcom/swiggy/gandalf/widgets/v2/Header;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/im/v1/InlineBanner$WidgetType;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getLogo_id", "getCreative_asset_id", "Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType;", "getCreative_asset_type", "()Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getWidget_id", "getAd_tag", "getCollection_id", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "getView_type", "()Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/im/v1/InlineBanner$WidgetType;", "getWidget_type", "()Lcom/swiggy/im/v1/InlineBanner$WidgetType;", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getHeader_items", "CreativeAssetType", "WidgetType", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InlineBanner extends Message {

    @NotNull
    public static final ProtoAdapter<InlineBanner> ADAPTER = new b1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InlineBanner.class), "type.googleapis.com/swiggy.im.v1.InlineBanner", Syntax.PROTO_3, null, "swiggy/im/v1/inline_banner.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "adTag", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String ad_tag;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String creative_asset_id;

    @WireField(adapter = "com.swiggy.im.v1.InlineBanner$CreativeAssetType#ADAPTER", jsonName = "creativeAssetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final CreativeAssetType creative_asset_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final com.swiggy.gandalf.widgets.v2.Header header_;

    @WireField(adapter = "com.swiggy.im.v1.Item#ADAPTER", jsonName = "headerItems", label = WireField.Label.REPEATED, schemaIndex = 14, tag = 15)
    @NotNull
    private final List<Item> header_items;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final ImageInfoLayoutCard.ItemStyle item_style;

    @WireField(adapter = "com.swiggy.im.v1.Item#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<Item> items;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final Layout layout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "logoId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String logo_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final ItemCollectionCard.ViewType view_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String widget_id;

    @WireField(adapter = "com.swiggy.im.v1.InlineBanner$WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final WidgetType widget_type;

    public InlineBanner(String str, String str2, String str3, CreativeAssetType creativeAssetType, Analytics analytics, List list, String str4, String str5, String str6, ItemCollectionCard.ViewType viewType, Layout layout, com.swiggy.gandalf.widgets.v2.Header header, ImageInfoLayoutCard.ItemStyle itemStyle, WidgetType widgetType, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? CreativeAssetType.CREATIVE_ASSET_TYPE_INVALID.INSTANCE : creativeAssetType, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? "" : str5, (i2 & 256) == 0 ? str6 : "", (i2 & 512) != 0 ? ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 1024) != 0 ? null : layout, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : header, (i2 & 4096) == 0 ? itemStyle : null, (i2 & 8192) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 16384) != 0 ? EmptyList.f87280a : list2, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static InlineBanner a(InlineBanner inlineBanner, Analytics analytics, List list, Layout layout, com.swiggy.gandalf.widgets.v2.Header header, ImageInfoLayoutCard.ItemStyle itemStyle, List list2, ByteString byteString) {
        String str = inlineBanner.title;
        String str2 = inlineBanner.logo_id;
        String str3 = inlineBanner.creative_asset_id;
        CreativeAssetType creativeAssetType = inlineBanner.creative_asset_type;
        String str4 = inlineBanner.widget_id;
        String str5 = inlineBanner.ad_tag;
        String str6 = inlineBanner.collection_id;
        ItemCollectionCard.ViewType viewType = inlineBanner.view_type;
        WidgetType widgetType = inlineBanner.widget_type;
        inlineBanner.getClass();
        return new InlineBanner(str, str2, str3, creativeAssetType, analytics, list, str4, str5, str6, viewType, layout, header, itemStyle, widgetType, list2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InlineBanner)) {
            return false;
        }
        InlineBanner inlineBanner = (InlineBanner) obj;
        return Intrinsics.e(unknownFields(), inlineBanner.unknownFields()) && Intrinsics.e(this.title, inlineBanner.title) && Intrinsics.e(this.logo_id, inlineBanner.logo_id) && Intrinsics.e(this.creative_asset_id, inlineBanner.creative_asset_id) && Intrinsics.e(this.creative_asset_type, inlineBanner.creative_asset_type) && Intrinsics.e(this.analytics, inlineBanner.analytics) && Intrinsics.e(this.items, inlineBanner.items) && Intrinsics.e(this.widget_id, inlineBanner.widget_id) && Intrinsics.e(this.ad_tag, inlineBanner.ad_tag) && Intrinsics.e(this.collection_id, inlineBanner.collection_id) && Intrinsics.e(this.view_type, inlineBanner.view_type) && Intrinsics.e(this.layout, inlineBanner.layout) && Intrinsics.e(this.header_, inlineBanner.header_) && Intrinsics.e(this.item_style, inlineBanner.item_style) && Intrinsics.e(this.widget_type, inlineBanner.widget_type) && Intrinsics.e(this.header_items, inlineBanner.header_items);
    }

    @NotNull
    public final String getAd_tag() {
        return this.ad_tag;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    @NotNull
    public final String getCreative_asset_id() {
        return this.creative_asset_id;
    }

    @NotNull
    public final CreativeAssetType getCreative_asset_type() {
        return this.creative_asset_type;
    }

    public final com.swiggy.gandalf.widgets.v2.Header getHeader_() {
        return this.header_;
    }

    @NotNull
    public final List<Item> getHeader_items() {
        return this.header_items;
    }

    public final ImageInfoLayoutCard.ItemStyle getItem_style() {
        return this.item_style;
    }

    @NotNull
    public final List<Item> getItems() {
        return this.items;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    @NotNull
    public final String getLogo_id() {
        return this.logo_id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final ItemCollectionCard.ViewType getView_type() {
        return this.view_type;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    @NotNull
    public final WidgetType getWidget_type() {
        return this.widget_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.creative_asset_type.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.logo_id), 37, this.creative_asset_id)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode2 = (this.view_type.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d((iHashCode + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.items), 37, this.widget_id), 37, this.ad_tag), 37, this.collection_id)) * 37;
        Layout layout = this.layout;
        int iHashCode3 = (iHashCode2 + (layout != null ? layout.hashCode() : 0)) * 37;
        com.swiggy.gandalf.widgets.v2.Header header = this.header_;
        int iHashCode4 = (iHashCode3 + (header != null ? header.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        int iHashCode5 = itemStyle != null ? itemStyle.hashCode() : 0;
        int iHashCode6 = this.header_items.hashCode() + ((this.widget_type.hashCode() + ((iHashCode4 + iHashCode5) * 37)) * 37);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("logo_id=", Internal.sanitize(this.logo_id), arrayList);
        com.google.android.gms.internal.ads.a.v("creative_asset_id=", Internal.sanitize(this.creative_asset_id), arrayList);
        arrayList.add("creative_asset_type=" + this.creative_asset_type);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        com.google.android.gms.internal.ads.a.v("ad_tag=", Internal.sanitize(this.ad_tag), arrayList);
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        arrayList.add("view_type=" + this.view_type);
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        com.swiggy.gandalf.widgets.v2.Header header = this.header_;
        if (header != null) {
            com.swiggy.gandalf.widgets.v2.h.x("header_=", header, arrayList);
        }
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("item_style=", itemStyle, arrayList);
        }
        arrayList.add("widget_type=" + this.widget_type);
        if (!this.header_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("header_items=", arrayList, this.header_items);
        }
        return CollectionsKt.b0(arrayList, ", ", "InlineBanner{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CREATIVE_ASSET_TYPE_INVALID", "CREATIVE_ASSET_TYPE_VIDEO", "CREATIVE_ASSET_TYPE_IMAGE", "Unrecognized", "Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType$CREATIVE_ASSET_TYPE_IMAGE;", "Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType$CREATIVE_ASSET_TYPE_INVALID;", "Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType$CREATIVE_ASSET_TYPE_VIDEO;", "Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class CreativeAssetType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<CreativeAssetType> ADAPTER = new c1(kotlin.jvm.internal.q.a(CreativeAssetType.class), Syntax.PROTO_3, CREATIVE_ASSET_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26851a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType$CREATIVE_ASSET_TYPE_IMAGE;", "Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CREATIVE_ASSET_TYPE_IMAGE extends CreativeAssetType {

            @NotNull
            public static final CREATIVE_ASSET_TYPE_IMAGE INSTANCE = new CREATIVE_ASSET_TYPE_IMAGE();

            private CREATIVE_ASSET_TYPE_IMAGE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CREATIVE_ASSET_TYPE_IMAGE);
            }

            public final int hashCode() {
                return 1116390159;
            }

            public final String toString() {
                return "CREATIVE_ASSET_TYPE_IMAGE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType$CREATIVE_ASSET_TYPE_INVALID;", "Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CREATIVE_ASSET_TYPE_INVALID extends CreativeAssetType {

            @NotNull
            public static final CREATIVE_ASSET_TYPE_INVALID INSTANCE = new CREATIVE_ASSET_TYPE_INVALID();

            private CREATIVE_ASSET_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CREATIVE_ASSET_TYPE_INVALID);
            }

            public final int hashCode() {
                return -843027797;
            }

            public final String toString() {
                return "CREATIVE_ASSET_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType$CREATIVE_ASSET_TYPE_VIDEO;", "Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CREATIVE_ASSET_TYPE_VIDEO extends CreativeAssetType {

            @NotNull
            public static final CREATIVE_ASSET_TYPE_VIDEO INSTANCE = new CREATIVE_ASSET_TYPE_VIDEO();

            private CREATIVE_ASSET_TYPE_VIDEO() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CREATIVE_ASSET_TYPE_VIDEO);
            }

            public final int hashCode() {
                return 1128279599;
            }

            public final String toString() {
                return "CREATIVE_ASSET_TYPE_VIDEO";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType$Unrecognized;", "Lcom/swiggy/im/v1/InlineBanner$CreativeAssetType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends CreativeAssetType {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.im.v1.InlineBanner.CreativeAssetType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26765a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private CreativeAssetType(int i2) {
            this.f26851a = i2;
        }

        @NotNull
        public static final CreativeAssetType fromValue(int i2) {
            if (i2 == 0) {
                return CREATIVE_ASSET_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : CREATIVE_ASSET_TYPE_IMAGE.INSTANCE;
            }
            return CREATIVE_ASSET_TYPE_VIDEO.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26764a() {
            return this.f26851a;
        }

        public /* synthetic */ CreativeAssetType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/InlineBanner$WidgetType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "WIDGET_TYPE_INVALID", "WIDGET_TYPE_SPONSORED", "WIDGET_TYPE_HEADER_STRIP", "Unrecognized", "Lcom/swiggy/im/v1/InlineBanner$WidgetType$Unrecognized;", "Lcom/swiggy/im/v1/InlineBanner$WidgetType$WIDGET_TYPE_HEADER_STRIP;", "Lcom/swiggy/im/v1/InlineBanner$WidgetType$WIDGET_TYPE_INVALID;", "Lcom/swiggy/im/v1/InlineBanner$WidgetType$WIDGET_TYPE_SPONSORED;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class WidgetType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<WidgetType> ADAPTER = new d1(kotlin.jvm.internal.q.a(WidgetType.class), Syntax.PROTO_3, WIDGET_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26852a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/InlineBanner$WidgetType$Unrecognized;", "Lcom/swiggy/im/v1/InlineBanner$WidgetType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends WidgetType {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.im.v1.InlineBanner.WidgetType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26764a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/InlineBanner$WidgetType$WIDGET_TYPE_HEADER_STRIP;", "Lcom/swiggy/im/v1/InlineBanner$WidgetType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class WIDGET_TYPE_HEADER_STRIP extends WidgetType {

            @NotNull
            public static final WIDGET_TYPE_HEADER_STRIP INSTANCE = new WIDGET_TYPE_HEADER_STRIP();

            private WIDGET_TYPE_HEADER_STRIP() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WIDGET_TYPE_HEADER_STRIP);
            }

            public final int hashCode() {
                return -1334783923;
            }

            public final String toString() {
                return "WIDGET_TYPE_HEADER_STRIP";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/InlineBanner$WidgetType$WIDGET_TYPE_INVALID;", "Lcom/swiggy/im/v1/InlineBanner$WidgetType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class WIDGET_TYPE_INVALID extends WidgetType {

            @NotNull
            public static final WIDGET_TYPE_INVALID INSTANCE = new WIDGET_TYPE_INVALID();

            private WIDGET_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WIDGET_TYPE_INVALID);
            }

            public final int hashCode() {
                return -1218053136;
            }

            public final String toString() {
                return "WIDGET_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/InlineBanner$WidgetType$WIDGET_TYPE_SPONSORED;", "Lcom/swiggy/im/v1/InlineBanner$WidgetType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class WIDGET_TYPE_SPONSORED extends WidgetType {

            @NotNull
            public static final WIDGET_TYPE_SPONSORED INSTANCE = new WIDGET_TYPE_SPONSORED();

            private WIDGET_TYPE_SPONSORED() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WIDGET_TYPE_SPONSORED);
            }

            public final int hashCode() {
                return -1265734414;
            }

            public final String toString() {
                return "WIDGET_TYPE_SPONSORED";
            }
        }

        private WidgetType(int i2) {
            this.f26852a = i2;
        }

        @NotNull
        public static final WidgetType fromValue(int i2) {
            if (i2 == 0) {
                return WIDGET_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : WIDGET_TYPE_HEADER_STRIP.INSTANCE;
            }
            return WIDGET_TYPE_SPONSORED.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26764a() {
            return this.f26852a;
        }

        public /* synthetic */ WidgetType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public InlineBanner() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    public InlineBanner(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull CreativeAssetType creativeAssetType, Analytics analytics, @NotNull List<Item> list, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull ItemCollectionCard.ViewType viewType, Layout layout, com.swiggy.gandalf.widgets.v2.Header header, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull WidgetType widgetType, @NotNull List<Item> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.logo_id = str2;
        this.creative_asset_id = str3;
        this.creative_asset_type = creativeAssetType;
        this.analytics = analytics;
        this.widget_id = str4;
        this.ad_tag = str5;
        this.collection_id = str6;
        this.view_type = viewType;
        this.layout = layout;
        this.header_ = header;
        this.item_style = itemStyle;
        this.widget_type = widgetType;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
        this.header_items = Internal.immutableCopyOf("header_items", list2);
    }
}
