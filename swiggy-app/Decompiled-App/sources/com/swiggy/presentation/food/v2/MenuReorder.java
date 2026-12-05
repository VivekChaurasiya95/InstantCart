package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BS\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuReorder;", "Lcom/squareup/wire/Message;", "", "", "name", "subtitle", "", "Lcom/swiggy/presentation/food/v2/Dish;", "dishes", "Lcom/swiggy/presentation/food/v2/ImageSize;", "image_size", "scroll_identifier", "Lcom/swiggy/presentation/food/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/presentation/food/v2/ImageSize;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/WidgetType;Lokio/ByteString;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getSubtitle", "Lcom/swiggy/presentation/food/v2/ImageSize;", "getImage_size", "()Lcom/swiggy/presentation/food/v2/ImageSize;", "getScroll_identifier", "Lcom/swiggy/presentation/food/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/WidgetType;", "Ljava/util/List;", "getDishes", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuReorder extends Message {

    @NotNull
    public static final ProtoAdapter<MenuReorder> ADAPTER = new f7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MenuReorder.class), "type.googleapis.com/swiggy.presentation.food.v2.MenuReorder", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_reorder.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Dish#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<Dish> dishes;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ImageSize#ADAPTER", jsonName = "imageSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final ImageSize image_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "scrollIdentifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String scroll_identifier;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final WidgetType widget_type;

    public MenuReorder(String str, String str2, List list, ImageSize imageSize, String str3, WidgetType widgetType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? ImageSize.IMAGE_SIZE_INVALID.INSTANCE : imageSize, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static MenuReorder a(MenuReorder menuReorder, List list, ByteString byteString) {
        String str = menuReorder.name;
        String str2 = menuReorder.subtitle;
        ImageSize imageSize = menuReorder.image_size;
        String str3 = menuReorder.scroll_identifier;
        WidgetType widgetType = menuReorder.widget_type;
        menuReorder.getClass();
        return new MenuReorder(str, str2, list, imageSize, str3, widgetType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MenuReorder)) {
            return false;
        }
        MenuReorder menuReorder = (MenuReorder) obj;
        return Intrinsics.e(unknownFields(), menuReorder.unknownFields()) && Intrinsics.e(this.name, menuReorder.name) && Intrinsics.e(this.subtitle, menuReorder.subtitle) && Intrinsics.e(this.dishes, menuReorder.dishes) && Intrinsics.e(this.image_size, menuReorder.image_size) && Intrinsics.e(this.scroll_identifier, menuReorder.scroll_identifier) && Intrinsics.e(this.widget_type, menuReorder.widget_type);
    }

    @NotNull
    public final List<Dish> getDishes() {
        return this.dishes;
    }

    @NotNull
    public final ImageSize getImage_size() {
        return this.image_size;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getScroll_identifier() {
        return this.scroll_identifier;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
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
        int iHashCode = this.widget_type.hashCode() + defpackage.w.b((this.image_size.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.name), 37, this.subtitle), 37, this.dishes)) * 37, 37, this.scroll_identifier);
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
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        if (!this.dishes.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dishes=", arrayList, this.dishes);
        }
        arrayList.add("image_size=" + this.image_size);
        com.google.android.gms.internal.ads.a.v("scroll_identifier=", Internal.sanitize(this.scroll_identifier), arrayList);
        arrayList.add("widget_type=" + this.widget_type);
        return CollectionsKt.b0(arrayList, ", ", "MenuReorder{", "}", null, 56);
    }

    public MenuReorder() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public MenuReorder(@NotNull String str, @NotNull String str2, @NotNull List<Dish> list, @NotNull ImageSize imageSize, @NotNull String str3, @NotNull WidgetType widgetType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.subtitle = str2;
        this.image_size = imageSize;
        this.scroll_identifier = str3;
        this.widget_type = widgetType;
        this.dishes = Internal.immutableCopyOf("dishes", list);
    }
}
