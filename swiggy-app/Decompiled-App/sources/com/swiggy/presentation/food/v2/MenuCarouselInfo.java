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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuCarouselInfo;", "Lcom/squareup/wire/Message;", "", "", "banner_id", "creative_id", "creative_thumbnail", "link_type", "link", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "font_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getBanner_id", "()Ljava/lang/String;", "getCreative_id", "getCreative_thumbnail", "getLink_type", "getLink", "getTitle", "getDescription", "getFont_color", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuCarouselInfo extends Message {

    @NotNull
    public static final ProtoAdapter<MenuCarouselInfo> ADAPTER = new y6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MenuCarouselInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.MenuCarouselInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_carousel.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bannerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String banner_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeThumbnail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String creative_thumbnail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fontColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String font_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String link;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "linkType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String link_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String title;

    public /* synthetic */ MenuCarouselInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? "" : str8, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static MenuCarouselInfo a(MenuCarouselInfo menuCarouselInfo, ByteString byteString) {
        String str = menuCarouselInfo.banner_id;
        String str2 = menuCarouselInfo.creative_id;
        String str3 = menuCarouselInfo.creative_thumbnail;
        String str4 = menuCarouselInfo.link_type;
        String str5 = menuCarouselInfo.link;
        String str6 = menuCarouselInfo.title;
        String str7 = menuCarouselInfo.description;
        String str8 = menuCarouselInfo.font_color;
        menuCarouselInfo.getClass();
        return new MenuCarouselInfo(str, str2, str3, str4, str5, str6, str7, str8, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MenuCarouselInfo)) {
            return false;
        }
        MenuCarouselInfo menuCarouselInfo = (MenuCarouselInfo) obj;
        return Intrinsics.e(unknownFields(), menuCarouselInfo.unknownFields()) && Intrinsics.e(this.banner_id, menuCarouselInfo.banner_id) && Intrinsics.e(this.creative_id, menuCarouselInfo.creative_id) && Intrinsics.e(this.creative_thumbnail, menuCarouselInfo.creative_thumbnail) && Intrinsics.e(this.link_type, menuCarouselInfo.link_type) && Intrinsics.e(this.link, menuCarouselInfo.link) && Intrinsics.e(this.title, menuCarouselInfo.title) && Intrinsics.e(this.description, menuCarouselInfo.description) && Intrinsics.e(this.font_color, menuCarouselInfo.font_color);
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

    @NotNull
    public final String getFont_color() {
        return this.font_color;
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final String getLink_type() {
        return this.link_type;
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
        int iHashCode = this.font_color.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.banner_id), 37, this.creative_id), 37, this.creative_thumbnail), 37, this.link_type), 37, this.link), 37, this.title), 37, this.description);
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
        com.google.android.gms.internal.ads.a.v("banner_id=", Internal.sanitize(this.banner_id), arrayList);
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        com.google.android.gms.internal.ads.a.v("creative_thumbnail=", Internal.sanitize(this.creative_thumbnail), arrayList);
        com.google.android.gms.internal.ads.a.v("link_type=", Internal.sanitize(this.link_type), arrayList);
        com.google.android.gms.internal.ads.a.v("link=", Internal.sanitize(this.link), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("font_color=", Internal.sanitize(this.font_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "MenuCarouselInfo{", "}", null, 56);
    }

    public MenuCarouselInfo() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public MenuCarouselInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.banner_id = str;
        this.creative_id = str2;
        this.creative_thumbnail = str3;
        this.link_type = str4;
        this.link = str5;
        this.title = str6;
        this.description = str7;
        this.font_color = str8;
    }
}
