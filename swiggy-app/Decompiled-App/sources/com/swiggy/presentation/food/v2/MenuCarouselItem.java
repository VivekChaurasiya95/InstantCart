package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001By\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b \u0010\u0016R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b!\u0010\u0016R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\"\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuCarouselItem;", "Lcom/squareup/wire/Message;", "", "", "type", "subtype", "Lcom/swiggy/presentation/food/v2/MenuCarouselInfo;", "info", "banner_id", "creative_id", "creative_thumbnail", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "font_color", "Lcom/swiggy/presentation/food/v2/Dish;", "dish", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/MenuCarouselInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/Dish;Lokio/ByteString;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getSubtype", "Lcom/swiggy/presentation/food/v2/MenuCarouselInfo;", "getInfo", "()Lcom/swiggy/presentation/food/v2/MenuCarouselInfo;", "getInfo$annotations", "()V", "getBanner_id", "getCreative_id", "getCreative_thumbnail", "getTitle", "getDescription", "getFont_color", "Lcom/swiggy/presentation/food/v2/Dish;", "getDish", "()Lcom/swiggy/presentation/food/v2/Dish;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuCarouselItem extends Message {

    @NotNull
    public static final ProtoAdapter<MenuCarouselItem> ADAPTER = new z6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MenuCarouselItem.class), "type.googleapis.com/swiggy.presentation.food.v2.MenuCarouselItem", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_carousel.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bannerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String banner_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeThumbnail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String creative_thumbnail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Dish#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Dish dish;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fontColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String font_color;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MenuCarouselInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final MenuCarouselInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String subtype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String type;

    public /* synthetic */ MenuCarouselItem(String str, String str2, MenuCarouselInfo menuCarouselInfo, String str3, String str4, String str5, String str6, String str7, String str8, Dish dish, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : menuCarouselInfo, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? "" : str7, (i2 & 256) != 0 ? "" : str8, (i2 & 512) != 0 ? null : dish, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static MenuCarouselItem a(MenuCarouselItem menuCarouselItem, MenuCarouselInfo menuCarouselInfo, Dish dish, ByteString byteString) {
        String str = menuCarouselItem.type;
        String str2 = menuCarouselItem.subtype;
        String str3 = menuCarouselItem.banner_id;
        String str4 = menuCarouselItem.creative_id;
        String str5 = menuCarouselItem.creative_thumbnail;
        String str6 = menuCarouselItem.title;
        String str7 = menuCarouselItem.description;
        String str8 = menuCarouselItem.font_color;
        menuCarouselItem.getClass();
        return new MenuCarouselItem(str, str2, menuCarouselInfo, str3, str4, str5, str6, str7, str8, dish, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getInfo$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MenuCarouselItem)) {
            return false;
        }
        MenuCarouselItem menuCarouselItem = (MenuCarouselItem) obj;
        return Intrinsics.e(unknownFields(), menuCarouselItem.unknownFields()) && Intrinsics.e(this.type, menuCarouselItem.type) && Intrinsics.e(this.subtype, menuCarouselItem.subtype) && Intrinsics.e(this.info, menuCarouselItem.info) && Intrinsics.e(this.banner_id, menuCarouselItem.banner_id) && Intrinsics.e(this.creative_id, menuCarouselItem.creative_id) && Intrinsics.e(this.creative_thumbnail, menuCarouselItem.creative_thumbnail) && Intrinsics.e(this.title, menuCarouselItem.title) && Intrinsics.e(this.description, menuCarouselItem.description) && Intrinsics.e(this.font_color, menuCarouselItem.font_color) && Intrinsics.e(this.dish, menuCarouselItem.dish);
    }

    @NotNull
    public final String getBanner_id() {
        return this.banner_id;
    }

    @NotNull
    public final String getCreative_id() {
        return this.creative_id;
    }

    @NotNull
    public final String getCreative_thumbnail() {
        return this.creative_thumbnail;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final Dish getDish() {
        return this.dish;
    }

    @NotNull
    public final String getFont_color() {
        return this.font_color;
    }

    public final MenuCarouselInfo getInfo() {
        return this.info;
    }

    @NotNull
    public final String getSubtype() {
        return this.subtype;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.type), 37, this.subtype);
        MenuCarouselInfo menuCarouselInfo = this.info;
        int iB2 = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iB + (menuCarouselInfo != null ? menuCarouselInfo.hashCode() : 0)) * 37, 37, this.banner_id), 37, this.creative_id), 37, this.creative_thumbnail), 37, this.title), 37, this.description), 37, this.font_color);
        Dish dish = this.dish;
        int iHashCode = iB2 + (dish != null ? dish.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("subtype=", Internal.sanitize(this.subtype), arrayList);
        MenuCarouselInfo menuCarouselInfo = this.info;
        if (menuCarouselInfo != null) {
            arrayList.add("info=" + menuCarouselInfo);
        }
        com.google.android.gms.internal.ads.a.v("banner_id=", Internal.sanitize(this.banner_id), arrayList);
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        com.google.android.gms.internal.ads.a.v("creative_thumbnail=", Internal.sanitize(this.creative_thumbnail), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("font_color=", Internal.sanitize(this.font_color), arrayList);
        Dish dish = this.dish;
        if (dish != null) {
            arrayList.add("dish=" + dish);
        }
        return CollectionsKt.b0(arrayList, ", ", "MenuCarouselItem{", "}", null, 56);
    }

    public MenuCarouselItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public MenuCarouselItem(@NotNull String str, @NotNull String str2, MenuCarouselInfo menuCarouselInfo, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, Dish dish, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.subtype = str2;
        this.info = menuCarouselInfo;
        this.banner_id = str3;
        this.creative_id = str4;
        this.creative_thumbnail = str5;
        this.title = str6;
        this.description = str7;
        this.font_color = str8;
        this.dish = dish;
    }
}
