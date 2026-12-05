package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u001a\u0010\u000e\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/FeaturedDineoutRestaurants;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurant;", "restaurants", "Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "background_gradient", "", "display_type", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "collection_id", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, CollectionLinkProcessor.THEME, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "getBackground_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "Ljava/lang/String;", "getDisplay_type", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getCollection_id", "getWidget_id", "getTheme", "Ljava/util/List;", "getRestaurants", "()Ljava/util/List;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FeaturedDineoutRestaurants extends Message {

    @NotNull
    public static final ProtoAdapter<FeaturedDineoutRestaurants> ADAPTER = new h1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FeaturedDineoutRestaurants.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.FeaturedDineoutRestaurants", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient#ADAPTER", jsonName = "backgroundGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final LeftToRightLinearGradient background_gradient;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String display_type;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DinersoneRestaurant#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<DinersoneRestaurant> restaurants;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ImageInfoLayoutCard.ItemStyle style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String theme;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String widget_id;

    public FeaturedDineoutRestaurants(List list, LeftToRightLinearGradient leftToRightLinearGradient, String str, ImageInfoLayoutCard.ItemStyle itemStyle, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : leftToRightLinearGradient, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : itemStyle, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static FeaturedDineoutRestaurants a(FeaturedDineoutRestaurants featuredDineoutRestaurants, List list, LeftToRightLinearGradient leftToRightLinearGradient, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString) {
        String str = featuredDineoutRestaurants.display_type;
        String str2 = featuredDineoutRestaurants.collection_id;
        String str3 = featuredDineoutRestaurants.widget_id;
        String str4 = featuredDineoutRestaurants.theme;
        featuredDineoutRestaurants.getClass();
        return new FeaturedDineoutRestaurants(list, leftToRightLinearGradient, str, itemStyle, str2, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeaturedDineoutRestaurants)) {
            return false;
        }
        FeaturedDineoutRestaurants featuredDineoutRestaurants = (FeaturedDineoutRestaurants) obj;
        return Intrinsics.e(unknownFields(), featuredDineoutRestaurants.unknownFields()) && Intrinsics.e(this.restaurants, featuredDineoutRestaurants.restaurants) && Intrinsics.e(this.background_gradient, featuredDineoutRestaurants.background_gradient) && Intrinsics.e(this.display_type, featuredDineoutRestaurants.display_type) && Intrinsics.e(this.style, featuredDineoutRestaurants.style) && Intrinsics.e(this.collection_id, featuredDineoutRestaurants.collection_id) && Intrinsics.e(this.widget_id, featuredDineoutRestaurants.widget_id) && Intrinsics.e(this.theme, featuredDineoutRestaurants.theme);
    }

    public final LeftToRightLinearGradient getBackground_gradient() {
        return this.background_gradient;
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    @NotNull
    public final String getDisplay_type() {
        return this.display_type;
    }

    @NotNull
    public final List<DinersoneRestaurant> getRestaurants() {
        return this.restaurants;
    }

    public final ImageInfoLayoutCard.ItemStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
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
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.restaurants);
        LeftToRightLinearGradient leftToRightLinearGradient = this.background_gradient;
        int iB = defpackage.w.b((iD + (leftToRightLinearGradient != null ? leftToRightLinearGradient.hashCode() : 0)) * 37, 37, this.display_type);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        int iHashCode = this.theme.hashCode() + defpackage.w.b(defpackage.w.b((iB + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37, 37, this.collection_id), 37, this.widget_id);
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
        if (!this.restaurants.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("restaurants=", arrayList, this.restaurants);
        }
        LeftToRightLinearGradient leftToRightLinearGradient = this.background_gradient;
        if (leftToRightLinearGradient != null) {
            arrayList.add("background_gradient=" + leftToRightLinearGradient);
        }
        com.google.android.gms.internal.ads.a.v("display_type=", Internal.sanitize(this.display_type), arrayList);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("style=", itemStyle, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        com.google.android.gms.internal.ads.a.v("theme=", Internal.sanitize(this.theme), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "FeaturedDineoutRestaurants{", "}", null, 56);
    }

    public FeaturedDineoutRestaurants() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public FeaturedDineoutRestaurants(@NotNull List<DinersoneRestaurant> list, LeftToRightLinearGradient leftToRightLinearGradient, @NotNull String str, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.background_gradient = leftToRightLinearGradient;
        this.display_type = str;
        this.style = itemStyle;
        this.collection_id = str2;
        this.widget_id = str3;
        this.theme = str4;
        this.restaurants = Internal.immutableCopyOf("restaurants", list);
    }
}
