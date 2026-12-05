package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.platform.shared.marketplace.v1.MarketPlace;
import com.swiggy.platform.shared.marketplace.v2.MarketPlaceContext;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CategorySelection;", "Lcom/squareup/wire/Message;", "", "", "id", EntityTileTextContainer.TITLE, "subtitle", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ITEM_COUNT, "image_id", "", "selected", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlace;", "marketplace", "Lcom/swiggy/platform/shared/marketplace/v2/MarketPlaceContext;", "marketplace_context", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/platform/shared/marketplace/v1/MarketPlace;Lcom/swiggy/platform/shared/marketplace/v2/MarketPlaceContext;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getItem_count", "getImage_id", "Z", "getSelected", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/platform/shared/marketplace/v1/MarketPlace;", "getMarketplace", "()Lcom/swiggy/platform/shared/marketplace/v1/MarketPlace;", "Lcom/swiggy/platform/shared/marketplace/v2/MarketPlaceContext;", "getMarketplace_context", "()Lcom/swiggy/platform/shared/marketplace/v2/MarketPlaceContext;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategorySelection extends Message {

    @NotNull
    public static final ProtoAdapter<CategorySelection> ADAPTER = new o3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CategorySelection.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CategorySelection", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/navigation.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = PaymentConstants.ITEM_COUNT, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String item_count;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v1.MarketPlace#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final MarketPlace marketplace;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v2.MarketPlaceContext#ADAPTER", jsonName = "marketplaceContext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final MarketPlaceContext marketplace_context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean selected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public /* synthetic */ CategorySelection(String str, String str2, String str3, String str4, String str5, boolean z, Analytics analytics, MarketPlace marketPlace, MarketPlaceContext marketPlaceContext, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? null : analytics, (i2 & 128) != 0 ? null : marketPlace, (i2 & 256) != 0 ? null : marketPlaceContext, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static CategorySelection a(CategorySelection categorySelection, Analytics analytics, MarketPlace marketPlace, MarketPlaceContext marketPlaceContext, ByteString byteString) {
        String str = categorySelection.id;
        String str2 = categorySelection.title;
        String str3 = categorySelection.subtitle;
        String str4 = categorySelection.item_count;
        String str5 = categorySelection.image_id;
        boolean z = categorySelection.selected;
        categorySelection.getClass();
        return new CategorySelection(str, str2, str3, str4, str5, z, analytics, marketPlace, marketPlaceContext, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CategorySelection)) {
            return false;
        }
        CategorySelection categorySelection = (CategorySelection) obj;
        return Intrinsics.e(unknownFields(), categorySelection.unknownFields()) && Intrinsics.e(this.id, categorySelection.id) && Intrinsics.e(this.title, categorySelection.title) && Intrinsics.e(this.subtitle, categorySelection.subtitle) && Intrinsics.e(this.item_count, categorySelection.item_count) && Intrinsics.e(this.image_id, categorySelection.image_id) && this.selected == categorySelection.selected && Intrinsics.e(this.analytics, categorySelection.analytics) && Intrinsics.e(this.marketplace, categorySelection.marketplace) && Intrinsics.e(this.marketplace_context, categorySelection.marketplace_context);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final String getItem_count() {
        return this.item_count;
    }

    public final MarketPlace getMarketplace() {
        return this.marketplace;
    }

    public final MarketPlaceContext getMarketplace_context() {
        return this.marketplace_context;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.title), 37, this.subtitle), 37, this.item_count), 37, this.image_id), 37, this.selected);
        Analytics analytics = this.analytics;
        int iHashCode = (iC + (analytics != null ? analytics.hashCode() : 0)) * 37;
        MarketPlace marketPlace = this.marketplace;
        int iHashCode2 = (iHashCode + (marketPlace != null ? marketPlace.hashCode() : 0)) * 37;
        MarketPlaceContext marketPlaceContext = this.marketplace_context;
        int iHashCode3 = iHashCode2 + (marketPlaceContext != null ? marketPlaceContext.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("item_count=", Internal.sanitize(this.item_count), arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.appsflyer.internal.k.y("selected=", arrayList, this.selected);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        MarketPlace marketPlace = this.marketplace;
        if (marketPlace != null) {
            arrayList.add("marketplace=" + marketPlace);
        }
        MarketPlaceContext marketPlaceContext = this.marketplace_context;
        if (marketPlaceContext != null) {
            arrayList.add("marketplace_context=" + marketPlaceContext);
        }
        return CollectionsKt.b0(arrayList, ", ", "CategorySelection{", "}", null, 56);
    }

    public CategorySelection() {
        this(null, null, null, null, null, false, null, null, null, null, 1023, null);
    }

    public CategorySelection(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, boolean z, Analytics analytics, MarketPlace marketPlace, MarketPlaceContext marketPlaceContext, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.title = str2;
        this.subtitle = str3;
        this.item_count = str4;
        this.image_id = str5;
        this.selected = z;
        this.analytics = analytics;
        this.marketplace = marketPlace;
        this.marketplace_context = marketPlaceContext;
    }
}
