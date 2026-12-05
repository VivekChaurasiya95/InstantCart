package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/swiggy/presentation/food/v2/FreebieItem;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, EntityTileTextContainer.TITLE, "unlocked_lottie", "locked_lottie", "Lcom/swiggy/presentation/food/v2/FreebieOffer;", "offer", "Lcom/swiggy/presentation/food/v2/Dish;", "item", "Lcom/swiggy/presentation/food/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/FreebieOffer;Lcom/swiggy/presentation/food/v2/Dish;Lcom/swiggy/presentation/food/v2/WidgetType;Lokio/ByteString;)V", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "getTitle", "getUnlocked_lottie", "getLocked_lottie", "Lcom/swiggy/presentation/food/v2/FreebieOffer;", "getOffer", "()Lcom/swiggy/presentation/food/v2/FreebieOffer;", "Lcom/swiggy/presentation/food/v2/Dish;", "getItem", "()Lcom/swiggy/presentation/food/v2/Dish;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/WidgetType;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FreebieItem extends Message {

    @NotNull
    public static final ProtoAdapter<FreebieItem> ADAPTER = new o4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FreebieItem.class), "type.googleapis.com/swiggy.presentation.food.v2.FreebieItem", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/freebie_item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Dish#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Dish item;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lockedLottie", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String locked_lottie;

    @WireField(adapter = "com.swiggy.presentation.food.v2.FreebieOffer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final FreebieOffer offer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unlockedLottie", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String unlocked_lottie;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String widget_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final WidgetType widget_type;

    public /* synthetic */ FreebieItem(String str, String str2, String str3, String str4, FreebieOffer freebieOffer, Dish dish, WidgetType widgetType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : freebieOffer, (i2 & 32) != 0 ? null : dish, (i2 & 64) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static FreebieItem a(FreebieItem freebieItem, FreebieOffer freebieOffer, Dish dish, ByteString byteString) {
        String str = freebieItem.widget_id;
        String str2 = freebieItem.title;
        String str3 = freebieItem.unlocked_lottie;
        String str4 = freebieItem.locked_lottie;
        WidgetType widgetType = freebieItem.widget_type;
        freebieItem.getClass();
        return new FreebieItem(str, str2, str3, str4, freebieOffer, dish, widgetType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FreebieItem)) {
            return false;
        }
        FreebieItem freebieItem = (FreebieItem) obj;
        return Intrinsics.e(unknownFields(), freebieItem.unknownFields()) && Intrinsics.e(this.widget_id, freebieItem.widget_id) && Intrinsics.e(this.title, freebieItem.title) && Intrinsics.e(this.unlocked_lottie, freebieItem.unlocked_lottie) && Intrinsics.e(this.locked_lottie, freebieItem.locked_lottie) && Intrinsics.e(this.offer, freebieItem.offer) && Intrinsics.e(this.item, freebieItem.item) && Intrinsics.e(this.widget_type, freebieItem.widget_type);
    }

    public final Dish getItem() {
        return this.item;
    }

    @NotNull
    public final String getLocked_lottie() {
        return this.locked_lottie;
    }

    public final FreebieOffer getOffer() {
        return this.offer;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUnlocked_lottie() {
        return this.unlocked_lottie;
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
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.widget_id), 37, this.title), 37, this.unlocked_lottie), 37, this.locked_lottie);
        FreebieOffer freebieOffer = this.offer;
        int iHashCode = (iB + (freebieOffer != null ? freebieOffer.hashCode() : 0)) * 37;
        Dish dish = this.item;
        int iHashCode2 = this.widget_type.hashCode() + ((iHashCode + (dish != null ? dish.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("unlocked_lottie=", Internal.sanitize(this.unlocked_lottie), arrayList);
        com.google.android.gms.internal.ads.a.v("locked_lottie=", Internal.sanitize(this.locked_lottie), arrayList);
        FreebieOffer freebieOffer = this.offer;
        if (freebieOffer != null) {
            arrayList.add("offer=" + freebieOffer);
        }
        Dish dish = this.item;
        if (dish != null) {
            arrayList.add("item=" + dish);
        }
        arrayList.add("widget_type=" + this.widget_type);
        return CollectionsKt.b0(arrayList, ", ", "FreebieItem{", "}", null, 56);
    }

    public FreebieItem() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public FreebieItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, FreebieOffer freebieOffer, Dish dish, @NotNull WidgetType widgetType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_id = str;
        this.title = str2;
        this.unlocked_lottie = str3;
        this.locked_lottie = str4;
        this.offer = freebieOffer;
        this.item = dish;
        this.widget_type = widgetType;
    }
}
