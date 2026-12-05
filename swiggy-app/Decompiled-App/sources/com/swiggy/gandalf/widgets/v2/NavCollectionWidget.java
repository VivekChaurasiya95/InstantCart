package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)Bm\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/NavCollectionWidget;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$TextStyle;", EntityTileTextContainer.TITLE, "sub_title", "background_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lcom/swiggy/gandalf/widgets/v2/NavCollectionWidget$SlaPill;", "sla_pill", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "Lcom/swiggy/gandalf/widgets/v2/ItemBanner;", "carousel", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$TextStyle;Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$TextStyle;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/NavCollectionWidget$SlaPill;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Lcom/swiggy/gandalf/widgets/v2/ItemBanner;Lokio/ByteString;)V", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$TextStyle;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$TextStyle;", "getSub_title", "getBackground_color", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/NavCollectionWidget$SlaPill;", "getSla_pill", "()Lcom/swiggy/gandalf/widgets/v2/NavCollectionWidget$SlaPill;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "Lcom/swiggy/gandalf/widgets/v2/ItemBanner;", "getCarousel", "()Lcom/swiggy/gandalf/widgets/v2/ItemBanner;", "SlaPill", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NavCollectionWidget extends Message {

    @NotNull
    public static final ProtoAdapter<NavCollectionWidget> ADAPTER = new yf(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NavCollectionWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.NavCollectionWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/nav_collection_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ItemBanner#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ItemBanner carousel;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.NavCollectionWidget$SlaPill#ADAPTER", jsonName = "slaPill", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final SlaPill sla_pill;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.WelcomeWidget$TextStyle#ADAPTER", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final WelcomeWidget.TextStyle sub_title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.WelcomeWidget$TextStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final WelcomeWidget.TextStyle title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String widget_id;

    public /* synthetic */ NavCollectionWidget(String str, WelcomeWidget.TextStyle textStyle, WelcomeWidget.TextStyle textStyle2, String str2, Cta cta, SlaPill slaPill, ImageInfoLayoutCard.Accessibility accessibility, ItemBanner itemBanner, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : textStyle, (i2 & 4) != 0 ? null : textStyle2, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : slaPill, (i2 & 64) != 0 ? null : accessibility, (i2 & 128) != 0 ? null : itemBanner, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static NavCollectionWidget a(NavCollectionWidget navCollectionWidget, WelcomeWidget.TextStyle textStyle, WelcomeWidget.TextStyle textStyle2, Cta cta, SlaPill slaPill, ImageInfoLayoutCard.Accessibility accessibility, ItemBanner itemBanner, ByteString byteString) {
        String str = navCollectionWidget.widget_id;
        String str2 = navCollectionWidget.background_color;
        navCollectionWidget.getClass();
        return new NavCollectionWidget(str, textStyle, textStyle2, str2, cta, slaPill, accessibility, itemBanner, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NavCollectionWidget)) {
            return false;
        }
        NavCollectionWidget navCollectionWidget = (NavCollectionWidget) obj;
        return Intrinsics.e(unknownFields(), navCollectionWidget.unknownFields()) && Intrinsics.e(this.widget_id, navCollectionWidget.widget_id) && Intrinsics.e(this.title, navCollectionWidget.title) && Intrinsics.e(this.sub_title, navCollectionWidget.sub_title) && Intrinsics.e(this.background_color, navCollectionWidget.background_color) && Intrinsics.e(this.action, navCollectionWidget.action) && Intrinsics.e(this.sla_pill, navCollectionWidget.sla_pill) && Intrinsics.e(this.accessibility, navCollectionWidget.accessibility) && Intrinsics.e(this.carousel, navCollectionWidget.carousel);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    public final Cta getAction() {
        return this.action;
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    public final ItemBanner getCarousel() {
        return this.carousel;
    }

    public final SlaPill getSla_pill() {
        return this.sla_pill;
    }

    public final WelcomeWidget.TextStyle getSub_title() {
        return this.sub_title;
    }

    public final WelcomeWidget.TextStyle getTitle() {
        return this.title;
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
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.widget_id);
        WelcomeWidget.TextStyle textStyle = this.title;
        int iHashCode = (iB + (textStyle != null ? textStyle.hashCode() : 0)) * 37;
        WelcomeWidget.TextStyle textStyle2 = this.sub_title;
        int iB2 = defpackage.w.b((iHashCode + (textStyle2 != null ? textStyle2.hashCode() : 0)) * 37, 37, this.background_color);
        Cta cta = this.action;
        int iHashCode2 = (iB2 + (cta != null ? cta.hashCode() : 0)) * 37;
        SlaPill slaPill = this.sla_pill;
        int iHashCode3 = (iHashCode2 + (slaPill != null ? slaPill.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iHashCode4 = (iHashCode3 + (accessibility != null ? accessibility.hashCode() : 0)) * 37;
        ItemBanner itemBanner = this.carousel;
        int iHashCode5 = iHashCode4 + (itemBanner != null ? itemBanner.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        WelcomeWidget.TextStyle textStyle = this.title;
        if (textStyle != null) {
            arrayList.add("title=" + textStyle);
        }
        WelcomeWidget.TextStyle textStyle2 = this.sub_title;
        if (textStyle2 != null) {
            arrayList.add("sub_title=" + textStyle2);
        }
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        SlaPill slaPill = this.sla_pill;
        if (slaPill != null) {
            arrayList.add("sla_pill=" + slaPill);
        }
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            h.y("accessibility=", accessibility, arrayList);
        }
        ItemBanner itemBanner = this.carousel;
        if (itemBanner != null) {
            arrayList.add("carousel=" + itemBanner);
        }
        return CollectionsKt.b0(arrayList, ", ", "NavCollectionWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/NavCollectionWidget$SlaPill;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "suffix_text", "suffix_text_color", "border_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText_color", "getSuffix_text", "getSuffix_text_color", "getBorder_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class SlaPill extends Message {

        @NotNull
        public static final ProtoAdapter<SlaPill> ADAPTER = new zf(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SlaPill.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.NavCollectionWidget.SlaPill", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/nav_collection_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "borderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String border_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "suffixText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String suffix_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "suffixTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String suffix_text_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String text_color;

        public /* synthetic */ SlaPill(String str, String str2, String str3, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static SlaPill a(SlaPill slaPill, ByteString byteString) {
            String str = slaPill.text;
            String str2 = slaPill.text_color;
            String str3 = slaPill.suffix_text;
            String str4 = slaPill.suffix_text_color;
            String str5 = slaPill.border_color;
            slaPill.getClass();
            return new SlaPill(str, str2, str3, str4, str5, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SlaPill)) {
                return false;
            }
            SlaPill slaPill = (SlaPill) obj;
            return Intrinsics.e(unknownFields(), slaPill.unknownFields()) && Intrinsics.e(this.text, slaPill.text) && Intrinsics.e(this.text_color, slaPill.text_color) && Intrinsics.e(this.suffix_text, slaPill.suffix_text) && Intrinsics.e(this.suffix_text_color, slaPill.suffix_text_color) && Intrinsics.e(this.border_color, slaPill.border_color);
        }

        @NotNull
        public final String getBorder_color() {
            return this.border_color;
        }

        @NotNull
        public final String getSuffix_text() {
            return this.suffix_text;
        }

        @NotNull
        public final String getSuffix_text_color() {
            return this.suffix_text_color;
        }

        @NotNull
        public final String getText() {
            return this.text;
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
            int iHashCode = this.border_color.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.text_color), 37, this.suffix_text), 37, this.suffix_text_color);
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
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("suffix_text=", Internal.sanitize(this.suffix_text), arrayList);
            com.google.android.gms.internal.ads.a.v("suffix_text_color=", Internal.sanitize(this.suffix_text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("border_color=", Internal.sanitize(this.border_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "SlaPill{", "}", null, 56);
        }

        public SlaPill() {
            this(null, null, null, null, null, null, 63, null);
        }

        public SlaPill(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = str;
            this.text_color = str2;
            this.suffix_text = str3;
            this.suffix_text_color = str4;
            this.border_color = str5;
        }
    }

    public NavCollectionWidget() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public NavCollectionWidget(@NotNull String str, WelcomeWidget.TextStyle textStyle, WelcomeWidget.TextStyle textStyle2, @NotNull String str2, Cta cta, SlaPill slaPill, ImageInfoLayoutCard.Accessibility accessibility, ItemBanner itemBanner, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_id = str;
        this.title = textStyle;
        this.sub_title = textStyle2;
        this.background_color = str2;
        this.action = cta;
        this.sla_pill = slaPill;
        this.accessibility = accessibility;
        this.carousel = itemBanner;
    }
}
