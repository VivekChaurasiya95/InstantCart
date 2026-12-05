package com.swiggy.im.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cBE\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/swiggy/im/v1/PreBookDetailsCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/PreBookDetailsCard$Background;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "", "Lcom/swiggy/im/v1/Item;", FirebaseAnalytics.Param.ITEMS, "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "item_style", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/PreBookDetailsCard$Background;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/PreBookDetailsCard$Background;", "getBackground", "()Lcom/swiggy/im/v1/PreBookDetailsCard$Background;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "Background", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PreBookDetailsCard extends Message {

    @NotNull
    public static final ProtoAdapter<PreBookDetailsCard> ADAPTER = new t3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PreBookDetailsCard.class), "type.googleapis.com/swiggy.im.v1.PreBookDetailsCard", Syntax.PROTO_3, null, "swiggy/im/v1/pre_book_details_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.im.v1.PreBookDetailsCard$Background#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Background background;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ImageInfoLayoutCard.ItemStyle item_style;

    @WireField(adapter = "com.swiggy.im.v1.Item#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Item> items;

    public PreBookDetailsCard(Background background, List list, ImageInfoLayoutCard.ItemStyle itemStyle, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : background, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : itemStyle, (i2 & 8) != 0 ? null : analytics, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PreBookDetailsCard)) {
            return false;
        }
        PreBookDetailsCard preBookDetailsCard = (PreBookDetailsCard) obj;
        return Intrinsics.e(unknownFields(), preBookDetailsCard.unknownFields()) && Intrinsics.e(this.background, preBookDetailsCard.background) && Intrinsics.e(this.items, preBookDetailsCard.items) && Intrinsics.e(this.item_style, preBookDetailsCard.item_style) && Intrinsics.e(this.analytics, preBookDetailsCard.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Background getBackground() {
        return this.background;
    }

    public final ImageInfoLayoutCard.ItemStyle getItem_style() {
        return this.item_style;
    }

    @NotNull
    public final List<Item> getItems() {
        return this.items;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Background background = this.background;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (background != null ? background.hashCode() : 0)) * 37, 37, this.items);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        int iHashCode2 = (iD + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = iHashCode2 + (analytics != null ? analytics.hashCode() : 0);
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
        Background background = this.background;
        if (background != null) {
            arrayList.add("background=" + background);
        }
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("item_style=", itemStyle, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "PreBookDetailsCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/PreBookDetailsCard$Background;", "Lcom/squareup/wire/Message;", "", "", "image_id", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "gradient", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Background extends Message {

        @NotNull
        public static final ProtoAdapter<Background> ADAPTER = new s3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Background.class), "type.googleapis.com/swiggy.im.v1.PreBookDetailsCard.Background", Syntax.PROTO_3, null, "swiggy/im/v1/pre_book_details_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final LinearGradient gradient;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String image_id;

        public /* synthetic */ Background(String str, LinearGradient linearGradient, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : linearGradient, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Background a(Background background, LinearGradient linearGradient, ByteString byteString) {
            String str = background.image_id;
            background.getClass();
            return new Background(str, linearGradient, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Background)) {
                return false;
            }
            Background background = (Background) obj;
            return Intrinsics.e(unknownFields(), background.unknownFields()) && Intrinsics.e(this.image_id, background.image_id) && Intrinsics.e(this.gradient, background.gradient);
        }

        public final LinearGradient getGradient() {
            return this.gradient;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image_id);
            LinearGradient linearGradient = this.gradient;
            int iHashCode = iB + (linearGradient != null ? linearGradient.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            LinearGradient linearGradient = this.gradient;
            if (linearGradient != null) {
                com.appsflyer.internal.k.w("gradient=", linearGradient, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "Background{", "}", null, 56);
        }

        public Background() {
            this(null, null, null, 7, null);
        }

        public Background(@NotNull String str, LinearGradient linearGradient, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.image_id = str;
            this.gradient = linearGradient;
        }
    }

    public PreBookDetailsCard() {
        this(null, null, null, null, null, 31, null);
    }

    public PreBookDetailsCard(Background background, @NotNull List<Item> list, ImageInfoLayoutCard.ItemStyle itemStyle, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.background = background;
        this.item_style = itemStyle;
        this.analytics = analytics;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
    }
}
