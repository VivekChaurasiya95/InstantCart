package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002/0B\u008d\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b#\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b'\u0010\u001aR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b+\u0010*R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "banner_id", "Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$TextStyle;", "greeting_text", "main_text", "Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;", "timer", "image_id", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "cta_image", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "text_cta", "bottom_cta", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "frequency_capping_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$TextStyle;Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$TextStyle;Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "getBanner_id", "Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$TextStyle;", "getGreeting_text", "()Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$TextStyle;", "getMain_text", "Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;", "getTimer", "()Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;", "getImage_id", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getCta_image", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getText_cta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getBottom_cta", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getFrequency_capping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "Timer", "TextStyle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WelcomeWidget extends Message {

    @NotNull
    public static final ProtoAdapter<WelcomeWidget> ADAPTER = new zq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(WelcomeWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.WelcomeWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/welcome_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bannerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String banner_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "bottomCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Cta bottom_cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String cta_image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo#ADAPTER", jsonName = "frequencyCappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final FrequencyCappingInfo frequency_capping_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.WelcomeWidget$TextStyle#ADAPTER", jsonName = "greetingText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextStyle greeting_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.WelcomeWidget$TextStyle#ADAPTER", jsonName = "mainText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TextStyle main_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "textCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Cta text_cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.WelcomeWidget$Timer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Timer timer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String widget_id;

    public /* synthetic */ WelcomeWidget(String str, String str2, TextStyle textStyle, TextStyle textStyle2, Timer timer, String str3, ImageInfoLayoutCard.Accessibility accessibility, String str4, Cta cta, Cta cta2, FrequencyCappingInfo frequencyCappingInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : textStyle, (i2 & 8) != 0 ? null : textStyle2, (i2 & 16) != 0 ? null : timer, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? null : accessibility, (i2 & 128) == 0 ? str4 : "", (i2 & 256) != 0 ? null : cta, (i2 & 512) != 0 ? null : cta2, (i2 & 1024) == 0 ? frequencyCappingInfo : null, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static WelcomeWidget a(WelcomeWidget welcomeWidget, TextStyle textStyle, TextStyle textStyle2, Timer timer, ImageInfoLayoutCard.Accessibility accessibility, Cta cta, Cta cta2, FrequencyCappingInfo frequencyCappingInfo, ByteString byteString) {
        String str = welcomeWidget.widget_id;
        String str2 = welcomeWidget.banner_id;
        String str3 = welcomeWidget.image_id;
        String str4 = welcomeWidget.cta_image;
        welcomeWidget.getClass();
        return new WelcomeWidget(str, str2, textStyle, textStyle2, timer, str3, accessibility, str4, cta, cta2, frequencyCappingInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WelcomeWidget)) {
            return false;
        }
        WelcomeWidget welcomeWidget = (WelcomeWidget) obj;
        return Intrinsics.e(unknownFields(), welcomeWidget.unknownFields()) && Intrinsics.e(this.widget_id, welcomeWidget.widget_id) && Intrinsics.e(this.banner_id, welcomeWidget.banner_id) && Intrinsics.e(this.greeting_text, welcomeWidget.greeting_text) && Intrinsics.e(this.main_text, welcomeWidget.main_text) && Intrinsics.e(this.timer, welcomeWidget.timer) && Intrinsics.e(this.image_id, welcomeWidget.image_id) && Intrinsics.e(this.accessibility, welcomeWidget.accessibility) && Intrinsics.e(this.cta_image, welcomeWidget.cta_image) && Intrinsics.e(this.text_cta, welcomeWidget.text_cta) && Intrinsics.e(this.bottom_cta, welcomeWidget.bottom_cta) && Intrinsics.e(this.frequency_capping_info, welcomeWidget.frequency_capping_info);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final String getBanner_id() {
        return this.banner_id;
    }

    public final Cta getBottom_cta() {
        return this.bottom_cta;
    }

    @NotNull
    public final String getCta_image() {
        return this.cta_image;
    }

    public final FrequencyCappingInfo getFrequency_capping_info() {
        return this.frequency_capping_info;
    }

    public final TextStyle getGreeting_text() {
        return this.greeting_text;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    public final TextStyle getMain_text() {
        return this.main_text;
    }

    public final Cta getText_cta() {
        return this.text_cta;
    }

    public final Timer getTimer() {
        return this.timer;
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
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.widget_id), 37, this.banner_id);
        TextStyle textStyle = this.greeting_text;
        int iHashCode = (iB + (textStyle != null ? textStyle.hashCode() : 0)) * 37;
        TextStyle textStyle2 = this.main_text;
        int iHashCode2 = (iHashCode + (textStyle2 != null ? textStyle2.hashCode() : 0)) * 37;
        Timer timer = this.timer;
        int iB2 = defpackage.w.b((iHashCode2 + (timer != null ? timer.hashCode() : 0)) * 37, 37, this.image_id);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iB3 = defpackage.w.b((iB2 + (accessibility != null ? accessibility.hashCode() : 0)) * 37, 37, this.cta_image);
        Cta cta = this.text_cta;
        int iHashCode3 = (iB3 + (cta != null ? cta.hashCode() : 0)) * 37;
        Cta cta2 = this.bottom_cta;
        int iHashCode4 = (iHashCode3 + (cta2 != null ? cta2.hashCode() : 0)) * 37;
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        int iHashCode5 = iHashCode4 + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("banner_id=", Internal.sanitize(this.banner_id), arrayList);
        TextStyle textStyle = this.greeting_text;
        if (textStyle != null) {
            arrayList.add("greeting_text=" + textStyle);
        }
        TextStyle textStyle2 = this.main_text;
        if (textStyle2 != null) {
            arrayList.add("main_text=" + textStyle2);
        }
        Timer timer = this.timer;
        if (timer != null) {
            arrayList.add("timer=" + timer);
        }
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            h.y("accessibility=", accessibility, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("cta_image=", Internal.sanitize(this.cta_image), arrayList);
        Cta cta = this.text_cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("text_cta=", cta, arrayList);
        }
        Cta cta2 = this.bottom_cta;
        if (cta2 != null) {
            com.appsflyer.internal.k.u("bottom_cta=", cta2, arrayList);
        }
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        if (frequencyCappingInfo != null) {
            arrayList.add("frequency_capping_info=" + frequencyCappingInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "WelcomeWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$TextStyle;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TextStyle extends Message {

        @NotNull
        public static final ProtoAdapter<TextStyle> ADAPTER = new ar(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.WelcomeWidget.TextStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/welcome_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String text_color;

        public /* synthetic */ TextStyle(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static TextStyle a(TextStyle textStyle, ByteString byteString) {
            String str = textStyle.text;
            String str2 = textStyle.text_color;
            textStyle.getClass();
            return new TextStyle(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TextStyle)) {
                return false;
            }
            TextStyle textStyle = (TextStyle) obj;
            return Intrinsics.e(unknownFields(), textStyle.unknownFields()) && Intrinsics.e(this.text, textStyle.text) && Intrinsics.e(this.text_color, textStyle.text_color);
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
            int iHashCode = this.text_color.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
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
            return CollectionsKt.b0(arrayList, ", ", "TextStyle{", "}", null, 56);
        }

        public TextStyle() {
            this(null, null, null, 7, null);
        }

        public TextStyle(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = str;
            this.text_color = str2;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0004\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019¨\u0006 "}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/WelcomeWidget$Timer;", "Lcom/squareup/wire/Message;", "", "", "is_timer_enabled", "", "expires_in_seconds", "", "color", "prefix_text", "background_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "font", "icon", "Lokio/ByteString;", "unknownFields", "<init>", "(ZJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;Ljava/lang/String;Lokio/ByteString;)V", "Z", "()Z", "J", "getExpires_in_seconds", "()J", "Ljava/lang/String;", "getColor", "()Ljava/lang/String;", "getPrefix_text", "getBackground_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getFont", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getIcon", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Timer extends Message {

        @NotNull
        public static final ProtoAdapter<Timer> ADAPTER = new br(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Timer.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.WelcomeWidget.Timer", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/welcome_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "expiresInSeconds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final long expires_in_seconds;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final FontName font;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final String icon;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isTimerEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean is_timer_enabled;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "prefixText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String prefix_text;

        public /* synthetic */ Timer(boolean z, long j2, String str, String str2, String str3, FontName fontName, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
        }

        public static Timer a(Timer timer, ByteString byteString) {
            boolean z = timer.is_timer_enabled;
            long j2 = timer.expires_in_seconds;
            String str = timer.color;
            String str2 = timer.prefix_text;
            String str3 = timer.background_color;
            FontName fontName = timer.font;
            String str4 = timer.icon;
            timer.getClass();
            return new Timer(z, j2, str, str2, str3, fontName, str4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Timer)) {
                return false;
            }
            Timer timer = (Timer) obj;
            return Intrinsics.e(unknownFields(), timer.unknownFields()) && this.is_timer_enabled == timer.is_timer_enabled && this.expires_in_seconds == timer.expires_in_seconds && Intrinsics.e(this.color, timer.color) && Intrinsics.e(this.prefix_text, timer.prefix_text) && Intrinsics.e(this.background_color, timer.background_color) && Intrinsics.e(this.font, timer.font) && Intrinsics.e(this.icon, timer.icon);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        @NotNull
        public final String getColor() {
            return this.color;
        }

        public final long getExpires_in_seconds() {
            return this.expires_in_seconds;
        }

        @NotNull
        public final FontName getFont() {
            return this.font;
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final String getPrefix_text() {
            return this.prefix_text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.icon.hashCode() + com.swiggy.assure.v1.x0.a(this.font, defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.c(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_timer_enabled), 37, this.expires_in_seconds), 37, this.color), 37, this.prefix_text), 37, this.background_color), 37);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        /* JADX INFO: renamed from: is_timer_enabled, reason: from getter */
        public final boolean getIs_timer_enabled() {
            return this.is_timer_enabled;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.appsflyer.internal.k.y("is_timer_enabled=", arrayList, this.is_timer_enabled);
            com.google.android.gms.internal.ads.a.o(this.expires_in_seconds, "expires_in_seconds=", arrayList);
            com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
            com.google.android.gms.internal.ads.a.v("prefix_text=", Internal.sanitize(this.prefix_text), arrayList);
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            com.google.android.gms.internal.ads.a.s("font=", this.font, arrayList);
            com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Timer{", "}", null, 56);
        }

        public Timer() {
            this(false, 0L, null, null, null, null, null, null, 255, null);
        }

        public Timer(boolean z, long j2, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull FontName fontName, @NotNull String str4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.is_timer_enabled = z;
            this.expires_in_seconds = j2;
            this.color = str;
            this.prefix_text = str2;
            this.background_color = str3;
            this.font = fontName;
            this.icon = str4;
        }
    }

    public WelcomeWidget() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public WelcomeWidget(@NotNull String str, @NotNull String str2, TextStyle textStyle, TextStyle textStyle2, Timer timer, @NotNull String str3, ImageInfoLayoutCard.Accessibility accessibility, @NotNull String str4, Cta cta, Cta cta2, FrequencyCappingInfo frequencyCappingInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_id = str;
        this.banner_id = str2;
        this.greeting_text = textStyle;
        this.main_text = textStyle2;
        this.timer = timer;
        this.image_id = str3;
        this.accessibility = accessibility;
        this.cta_image = str4;
        this.text_cta = cta;
        this.bottom_cta = cta2;
        this.frequency_capping_info = frequencyCappingInfo;
    }
}
