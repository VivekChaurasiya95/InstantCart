package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/swiggy/presentation/food/v2/ProductItemCard;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/ProductInfo;", "product_info", "Lcom/swiggy/presentation/food/v2/ViewType;", "view_type", "", "collection_id", "Lcom/swiggy/presentation/food/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/presentation/food/v2/ThemeType;", "theme_type", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "item_gradient", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/presentation/food/v2/ViewType;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/Style;Lcom/swiggy/presentation/food/v2/ThemeType;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/ViewType;", "getView_type", "()Lcom/swiggy/presentation/food/v2/ViewType;", "Ljava/lang/String;", "getCollection_id", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/Style;", "getStyle", "()Lcom/swiggy/presentation/food/v2/Style;", "Lcom/swiggy/presentation/food/v2/ThemeType;", "getTheme_type", "()Lcom/swiggy/presentation/food/v2/ThemeType;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getItem_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Ljava/util/List;", "getProduct_info", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ProductItemCard extends Message {

    @NotNull
    public static final ProtoAdapter<ProductItemCard> ADAPTER = new c9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ProductItemCard.class), "type.googleapis.com/swiggy.presentation.food.v2.ProductItemCard", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/product_item_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", jsonName = "itemGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final LinearGradient item_gradient;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ProductInfo#ADAPTER", jsonName = "productInfo", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<ProductInfo> product_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Style style;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ThemeType#ADAPTER", jsonName = "themeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final ThemeType theme_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final ViewType view_type;

    public ProductItemCard(List list, ViewType viewType, String str, Style style, ThemeType themeType, LinearGradient linearGradient, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : style, (i2 & 16) != 0 ? ThemeType.THEME_TYPE_INVALID.INSTANCE : themeType, (i2 & 32) != 0 ? null : linearGradient, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static ProductItemCard a(ProductItemCard productItemCard, List list, Style style, LinearGradient linearGradient, ByteString byteString) {
        ViewType viewType = productItemCard.view_type;
        String str = productItemCard.collection_id;
        ThemeType themeType = productItemCard.theme_type;
        productItemCard.getClass();
        return new ProductItemCard(list, viewType, str, style, themeType, linearGradient, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProductItemCard)) {
            return false;
        }
        ProductItemCard productItemCard = (ProductItemCard) obj;
        return Intrinsics.e(unknownFields(), productItemCard.unknownFields()) && Intrinsics.e(this.product_info, productItemCard.product_info) && Intrinsics.e(this.view_type, productItemCard.view_type) && Intrinsics.e(this.collection_id, productItemCard.collection_id) && Intrinsics.e(this.style, productItemCard.style) && Intrinsics.e(this.theme_type, productItemCard.theme_type) && Intrinsics.e(this.item_gradient, productItemCard.item_gradient);
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    public final LinearGradient getItem_gradient() {
        return this.item_gradient;
    }

    @NotNull
    public final List<ProductInfo> getProduct_info() {
        return this.product_info;
    }

    public final Style getStyle() {
        return this.style;
    }

    @NotNull
    public final ThemeType getTheme_type() {
        return this.theme_type;
    }

    @NotNull
    public final ViewType getView_type() {
        return this.view_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b((this.view_type.hashCode() + androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.product_info)) * 37, 37, this.collection_id);
        Style style = this.style;
        int iHashCode = (this.theme_type.hashCode() + ((iB + (style != null ? style.hashCode() : 0)) * 37)) * 37;
        LinearGradient linearGradient = this.item_gradient;
        int iHashCode2 = iHashCode + (linearGradient != null ? linearGradient.hashCode() : 0);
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
        if (!this.product_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("product_info=", arrayList, this.product_info);
        }
        arrayList.add("view_type=" + this.view_type);
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        arrayList.add("theme_type=" + this.theme_type);
        LinearGradient linearGradient = this.item_gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("item_gradient=", linearGradient, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ProductItemCard{", "}", null, 56);
    }

    public ProductItemCard() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public ProductItemCard(@NotNull List<ProductInfo> list, @NotNull ViewType viewType, @NotNull String str, Style style, @NotNull ThemeType themeType, LinearGradient linearGradient, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.view_type = viewType;
        this.collection_id = str;
        this.style = style;
        this.theme_type = themeType;
        this.item_gradient = linearGradient;
        this.product_info = Internal.immutableCopyOf("product_info", list);
    }
}
