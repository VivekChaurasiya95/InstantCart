package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001:B¥\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b&\u0010\u001fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b'\u0010%R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00104\u001a\u0004\b5\u00106R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MenuImages;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "restaurant_name", "", "Lcom/swiggy/gandalf/widgets/v2/MediaCard;", "media_cards", CollectionLinkProcessor.THEME, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "bg_image", "search_cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics_info", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "widget_theme", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType;", "type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getDescription", "getRestaurant_name", "getTheme", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getBg_image", "getSearch_cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics_info", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getWidget_theme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType;", "Ljava/util/List;", "getMedia_cards", "()Ljava/util/List;", "MenuImagesType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuImages extends Message {

    @NotNull
    public static final ProtoAdapter<MenuImages> ADAPTER = new ze(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MenuImages.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MenuImages", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "analyticsInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 10)
    private final Analytics analytics_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String bg_image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 12)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaCard#ADAPTER", jsonName = "mediaCards", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<MediaCard> media_cards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = EntityTileTextContainer.RX_NAME, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String restaurant_name;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 13)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "searchCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Cta search_cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String theme;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MenuImages$MenuImagesType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 14)
    @NotNull
    private final MenuImagesType type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", jsonName = "widgetTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 11)
    private final Layout.Theme widget_theme;

    public MenuImages(String str, String str2, String str3, List list, String str4, Cta cta, String str5, Cta cta2, Analytics analytics, Layout.Theme theme, ContainerStyle containerStyle, ScrollAnchor scrollAnchor, MenuImagesType menuImagesType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? null : cta, (i2 & 64) == 0 ? str5 : "", (i2 & 128) != 0 ? null : cta2, (i2 & 256) != 0 ? null : analytics, (i2 & 512) != 0 ? null : theme, (i2 & 1024) != 0 ? null : containerStyle, (i2 & Barcode.FORMAT_PDF417) == 0 ? scrollAnchor : null, (i2 & 4096) != 0 ? MenuImagesType.MENU_IMAGES_TYPE_INVALID.INSTANCE : menuImagesType, (i2 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static MenuImages a(MenuImages menuImages, List list, Cta cta, Cta cta2, Analytics analytics, Layout.Theme theme, ContainerStyle containerStyle, ScrollAnchor scrollAnchor, ByteString byteString) {
        String str = menuImages.title;
        String str2 = menuImages.description;
        String str3 = menuImages.restaurant_name;
        String str4 = menuImages.theme;
        String str5 = menuImages.bg_image;
        MenuImagesType menuImagesType = menuImages.type;
        menuImages.getClass();
        return new MenuImages(str, str2, str3, list, str4, cta, str5, cta2, analytics, theme, containerStyle, scrollAnchor, menuImagesType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MenuImages)) {
            return false;
        }
        MenuImages menuImages = (MenuImages) obj;
        return Intrinsics.e(unknownFields(), menuImages.unknownFields()) && Intrinsics.e(this.title, menuImages.title) && Intrinsics.e(this.description, menuImages.description) && Intrinsics.e(this.restaurant_name, menuImages.restaurant_name) && Intrinsics.e(this.media_cards, menuImages.media_cards) && Intrinsics.e(this.theme, menuImages.theme) && Intrinsics.e(this.cta, menuImages.cta) && Intrinsics.e(this.bg_image, menuImages.bg_image) && Intrinsics.e(this.search_cta, menuImages.search_cta) && Intrinsics.e(this.analytics_info, menuImages.analytics_info) && Intrinsics.e(this.widget_theme, menuImages.widget_theme) && Intrinsics.e(this.container_style, menuImages.container_style) && Intrinsics.e(this.scroll_anchor, menuImages.scroll_anchor) && Intrinsics.e(this.type, menuImages.type);
    }

    public final Analytics getAnalytics_info() {
        return this.analytics_info;
    }

    @NotNull
    public final String getBg_image() {
        return this.bg_image;
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<MediaCard> getMedia_cards() {
        return this.media_cards;
    }

    @NotNull
    public final String getRestaurant_name() {
        return this.restaurant_name;
    }

    public final ScrollAnchor getScroll_anchor() {
        return this.scroll_anchor;
    }

    public final Cta getSearch_cta() {
        return this.search_cta;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final MenuImagesType getType() {
        return this.type;
    }

    public final Layout.Theme getWidget_theme() {
        return this.widget_theme;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.description), 37, this.restaurant_name), 37, this.media_cards), 37, this.theme);
        Cta cta = this.cta;
        int iB2 = defpackage.w.b((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.bg_image);
        Cta cta2 = this.search_cta;
        int iHashCode = (iB2 + (cta2 != null ? cta2.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics_info;
        int iHashCode2 = (iHashCode + (analytics != null ? analytics.hashCode() : 0)) * 37;
        Layout.Theme theme = this.widget_theme;
        int iHashCode3 = (iHashCode2 + (theme != null ? theme.hashCode() : 0)) * 37;
        ContainerStyle containerStyle = this.container_style;
        int iHashCode4 = (iHashCode3 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iHashCode5 = this.type.hashCode() + ((iHashCode4 + (scrollAnchor != null ? scrollAnchor.hashCode() : 0)) * 37);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("restaurant_name=", Internal.sanitize(this.restaurant_name), arrayList);
        if (!this.media_cards.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("media_cards=", arrayList, this.media_cards);
        }
        com.google.android.gms.internal.ads.a.v("theme=", Internal.sanitize(this.theme), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("bg_image=", Internal.sanitize(this.bg_image), arrayList);
        Cta cta2 = this.search_cta;
        if (cta2 != null) {
            com.appsflyer.internal.k.u("search_cta=", cta2, arrayList);
        }
        Analytics analytics = this.analytics_info;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics_info=", analytics, arrayList);
        }
        Layout.Theme theme = this.widget_theme;
        if (theme != null) {
            arrayList.add("widget_theme=" + theme);
        }
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        arrayList.add("type=" + this.type);
        return CollectionsKt.b0(arrayList, ", ", "MenuImages{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "MENU_IMAGES_TYPE_INVALID", "MENU_IMAGES_TYPE_DINEOUT_RESTAURANT", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType$MENU_IMAGES_TYPE_DINEOUT_RESTAURANT;", "Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType$MENU_IMAGES_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class MenuImagesType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<MenuImagesType> ADAPTER = new af(kotlin.jvm.internal.q.a(MenuImagesType.class), Syntax.PROTO_3, MENU_IMAGES_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26769a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType$MENU_IMAGES_TYPE_DINEOUT_RESTAURANT;", "Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MENU_IMAGES_TYPE_DINEOUT_RESTAURANT extends MenuImagesType {

            @NotNull
            public static final MENU_IMAGES_TYPE_DINEOUT_RESTAURANT INSTANCE = new MENU_IMAGES_TYPE_DINEOUT_RESTAURANT();

            private MENU_IMAGES_TYPE_DINEOUT_RESTAURANT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MENU_IMAGES_TYPE_DINEOUT_RESTAURANT);
            }

            public final int hashCode() {
                return -265926497;
            }

            public final String toString() {
                return "MENU_IMAGES_TYPE_DINEOUT_RESTAURANT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType$MENU_IMAGES_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MENU_IMAGES_TYPE_INVALID extends MenuImagesType {

            @NotNull
            public static final MENU_IMAGES_TYPE_INVALID INSTANCE = new MENU_IMAGES_TYPE_INVALID();

            private MENU_IMAGES_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MENU_IMAGES_TYPE_INVALID);
            }

            public final int hashCode() {
                return 454181186;
            }

            public final String toString() {
                return "MENU_IMAGES_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/MenuImages$MenuImagesType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends MenuImagesType {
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

            @Override // com.swiggy.gandalf.widgets.v2.MenuImages.MenuImagesType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26766a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private MenuImagesType(int i2) {
            this.f26769a = i2;
        }

        @NotNull
        public static final MenuImagesType fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : MENU_IMAGES_TYPE_DINEOUT_RESTAURANT.INSTANCE;
            }
            return MENU_IMAGES_TYPE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26766a() {
            return this.f26769a;
        }

        public /* synthetic */ MenuImagesType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public MenuImages() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public MenuImages(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<MediaCard> list, @NotNull String str4, Cta cta, @NotNull String str5, Cta cta2, Analytics analytics, Layout.Theme theme, ContainerStyle containerStyle, ScrollAnchor scrollAnchor, @NotNull MenuImagesType menuImagesType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.description = str2;
        this.restaurant_name = str3;
        this.theme = str4;
        this.cta = cta;
        this.bg_image = str5;
        this.search_cta = cta2;
        this.analytics_info = analytics;
        this.widget_theme = theme;
        this.container_style = containerStyle;
        this.scroll_anchor = scrollAnchor;
        this.type = menuImagesType;
        this.media_cards = Internal.immutableCopyOf("media_cards", list);
    }
}
