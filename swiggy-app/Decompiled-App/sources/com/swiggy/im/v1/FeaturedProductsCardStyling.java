package com.swiggy.im.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/swiggy/im/v1/FeaturedProductsCardStyling;", "Lcom/squareup/wire/Message;", "", "", "text_color", "sub_text_color", "shimmer_color", "loader_text_color", "Lcom/swiggy/im/v1/MultiCategoryCard$Background;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "text_background", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "item_view_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/MultiCategoryCard$Background;Lcom/swiggy/im/v1/MultiCategoryCard$Background;Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;Lokio/ByteString;)V", "Ljava/lang/String;", "getText_color", "()Ljava/lang/String;", "getSub_text_color", "getShimmer_color", "getLoader_text_color", "Lcom/swiggy/im/v1/MultiCategoryCard$Background;", "getBackground", "()Lcom/swiggy/im/v1/MultiCategoryCard$Background;", "getText_background", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "getItem_view_type", "()Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FeaturedProductsCardStyling extends Message {

    @NotNull
    public static final ProtoAdapter<FeaturedProductsCardStyling> ADAPTER = new n0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FeaturedProductsCardStyling.class), "type.googleapis.com/swiggy.im.v1.FeaturedProductsCardStyling", Syntax.PROTO_3, null, "swiggy/im/v1/featured_products_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.MultiCategoryCard$Background#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final MultiCategoryCard.Background background;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard$ViewType#ADAPTER", jsonName = "itemViewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final ItemCollectionCard.ViewType item_view_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "loaderTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String loader_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "shimmerColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String shimmer_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String sub_text_color;

    @WireField(adapter = "com.swiggy.im.v1.MultiCategoryCard$Background#ADAPTER", jsonName = "textBackground", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final MultiCategoryCard.Background text_background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text_color;

    public /* synthetic */ FeaturedProductsCardStyling(String str, String str2, String str3, String str4, MultiCategoryCard.Background background, MultiCategoryCard.Background background2, ItemCollectionCard.ViewType viewType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : background, (i2 & 32) != 0 ? null : background2, (i2 & 64) != 0 ? ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static FeaturedProductsCardStyling a(FeaturedProductsCardStyling featuredProductsCardStyling, MultiCategoryCard.Background background, MultiCategoryCard.Background background2, ByteString byteString) {
        String str = featuredProductsCardStyling.text_color;
        String str2 = featuredProductsCardStyling.sub_text_color;
        String str3 = featuredProductsCardStyling.shimmer_color;
        String str4 = featuredProductsCardStyling.loader_text_color;
        ItemCollectionCard.ViewType viewType = featuredProductsCardStyling.item_view_type;
        featuredProductsCardStyling.getClass();
        return new FeaturedProductsCardStyling(str, str2, str3, str4, background, background2, viewType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeaturedProductsCardStyling)) {
            return false;
        }
        FeaturedProductsCardStyling featuredProductsCardStyling = (FeaturedProductsCardStyling) obj;
        return Intrinsics.e(unknownFields(), featuredProductsCardStyling.unknownFields()) && Intrinsics.e(this.text_color, featuredProductsCardStyling.text_color) && Intrinsics.e(this.sub_text_color, featuredProductsCardStyling.sub_text_color) && Intrinsics.e(this.shimmer_color, featuredProductsCardStyling.shimmer_color) && Intrinsics.e(this.loader_text_color, featuredProductsCardStyling.loader_text_color) && Intrinsics.e(this.background, featuredProductsCardStyling.background) && Intrinsics.e(this.text_background, featuredProductsCardStyling.text_background) && Intrinsics.e(this.item_view_type, featuredProductsCardStyling.item_view_type);
    }

    public final MultiCategoryCard.Background getBackground() {
        return this.background;
    }

    @NotNull
    public final ItemCollectionCard.ViewType getItem_view_type() {
        return this.item_view_type;
    }

    @NotNull
    public final String getLoader_text_color() {
        return this.loader_text_color;
    }

    @NotNull
    public final String getShimmer_color() {
        return this.shimmer_color;
    }

    @NotNull
    public final String getSub_text_color() {
        return this.sub_text_color;
    }

    public final MultiCategoryCard.Background getText_background() {
        return this.text_background;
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
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text_color), 37, this.sub_text_color), 37, this.shimmer_color), 37, this.loader_text_color);
        MultiCategoryCard.Background background = this.background;
        int iHashCode = (iB + (background != null ? background.hashCode() : 0)) * 37;
        MultiCategoryCard.Background background2 = this.text_background;
        int iHashCode2 = this.item_view_type.hashCode() + ((iHashCode + (background2 != null ? background2.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_text_color=", Internal.sanitize(this.sub_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("shimmer_color=", Internal.sanitize(this.shimmer_color), arrayList);
        com.google.android.gms.internal.ads.a.v("loader_text_color=", Internal.sanitize(this.loader_text_color), arrayList);
        MultiCategoryCard.Background background = this.background;
        if (background != null) {
            arrayList.add("background=" + background);
        }
        MultiCategoryCard.Background background2 = this.text_background;
        if (background2 != null) {
            arrayList.add("text_background=" + background2);
        }
        arrayList.add("item_view_type=" + this.item_view_type);
        return CollectionsKt.b0(arrayList, ", ", "FeaturedProductsCardStyling{", "}", null, 56);
    }

    public FeaturedProductsCardStyling() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public FeaturedProductsCardStyling(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, MultiCategoryCard.Background background, MultiCategoryCard.Background background2, @NotNull ItemCollectionCard.ViewType viewType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text_color = str;
        this.sub_text_color = str2;
        this.shimmer_color = str3;
        this.loader_text_color = str4;
        this.background = background;
        this.text_background = background2;
        this.item_view_type = viewType;
    }
}
