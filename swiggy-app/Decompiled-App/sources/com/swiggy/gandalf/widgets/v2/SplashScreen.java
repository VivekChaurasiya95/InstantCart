package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import j$.time.Instant;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u00ad\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000f\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b$\u0010#R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b(\u0010'R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b,\u0010'R\"\u0010\u0010\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010-\u001a\u0004\b.\u0010/R\"\u0010\u0011\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b0\u0010/R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00104\u001a\u0004\b5\u00106R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00107\u001a\u0004\b\u0017\u00108R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00109\u001a\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SplashScreen;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextBanner;", "text_info", "", "screen_hold_time", "max_views", "", "image_id", "id", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "entity_type", "j$/time/Instant", "Lcom/squareup/wire/Instant;", "start_time", "end_time", "Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;", "dynamic_widget", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "", "is_manual_ads", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextBanner;IILjava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Ljava/lang/String;Lj$/time/Instant;Lj$/time/Instant;Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;Lcom/swiggy/gandalf/widgets/v2/Analytics;ZLcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextBanner;", "getText_info", "()Lcom/swiggy/gandalf/widgets/v2/TextBanner;", "I", "getScreen_hold_time", "()I", "getMax_views", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "getId", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getEntity_type", "Lj$/time/Instant;", "getStart_time", "()Lj$/time/Instant;", "getEnd_time", "Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;", "getDynamic_widget", "()Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SplashScreen extends Message {

    @NotNull
    public static final ProtoAdapter<SplashScreen> ADAPTER = new am(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SplashScreen.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SplashScreen", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/splash_screen.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final Cta action;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicWidget#ADAPTER", jsonName = "dynamicWidget", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final DynamicWidget dynamic_widget;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "endTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Instant end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final FrequencyCapping frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isManualAds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final boolean is_manual_ads;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxViews", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int max_views;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "screenHoldTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int screen_hold_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "startTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Instant start_time;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextBanner#ADAPTER", jsonName = "textInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextBanner text_info;

    public /* synthetic */ SplashScreen(TextBanner textBanner, int i2, int i3, String str, String str2, FrequencyCapping frequencyCapping, String str3, Instant instant, Instant instant2, DynamicWidget dynamicWidget, Analytics analytics, boolean z, Cta cta, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : textBanner, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? "" : str, (i4 & 16) != 0 ? "" : str2, (i4 & 32) != 0 ? null : frequencyCapping, (i4 & 64) == 0 ? str3 : "", (i4 & 128) != 0 ? null : instant, (i4 & 256) != 0 ? null : instant2, (i4 & 512) != 0 ? null : dynamicWidget, (i4 & 1024) != 0 ? null : analytics, (i4 & Barcode.FORMAT_PDF417) == 0 ? z : false, (i4 & 4096) == 0 ? cta : null, (i4 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static SplashScreen a(SplashScreen splashScreen, TextBanner textBanner, FrequencyCapping frequencyCapping, Instant instant, Instant instant2, DynamicWidget dynamicWidget, Analytics analytics, Cta cta, ByteString byteString) {
        int i2 = splashScreen.screen_hold_time;
        int i3 = splashScreen.max_views;
        String str = splashScreen.image_id;
        String str2 = splashScreen.id;
        String str3 = splashScreen.entity_type;
        boolean z = splashScreen.is_manual_ads;
        splashScreen.getClass();
        return new SplashScreen(textBanner, i2, i3, str, str2, frequencyCapping, str3, instant, instant2, dynamicWidget, analytics, z, cta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SplashScreen)) {
            return false;
        }
        SplashScreen splashScreen = (SplashScreen) obj;
        return Intrinsics.e(unknownFields(), splashScreen.unknownFields()) && Intrinsics.e(this.text_info, splashScreen.text_info) && this.screen_hold_time == splashScreen.screen_hold_time && this.max_views == splashScreen.max_views && Intrinsics.e(this.image_id, splashScreen.image_id) && Intrinsics.e(this.id, splashScreen.id) && Intrinsics.e(this.frequency_capping, splashScreen.frequency_capping) && Intrinsics.e(this.entity_type, splashScreen.entity_type) && Intrinsics.e(this.start_time, splashScreen.start_time) && Intrinsics.e(this.end_time, splashScreen.end_time) && Intrinsics.e(this.dynamic_widget, splashScreen.dynamic_widget) && Intrinsics.e(this.analytics, splashScreen.analytics) && this.is_manual_ads == splashScreen.is_manual_ads && Intrinsics.e(this.action, splashScreen.action);
    }

    public final Cta getAction() {
        return this.action;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final DynamicWidget getDynamic_widget() {
        return this.dynamic_widget;
    }

    public final Instant getEnd_time() {
        return this.end_time;
    }

    @NotNull
    public final String getEntity_type() {
        return this.entity_type;
    }

    public final FrequencyCapping getFrequency_capping() {
        return this.frequency_capping;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    public final int getMax_views() {
        return this.max_views;
    }

    public final int getScreen_hold_time() {
        return this.screen_hold_time;
    }

    public final Instant getStart_time() {
        return this.start_time;
    }

    public final TextBanner getText_info() {
        return this.text_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextBanner textBanner = this.text_info;
        int iB = defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.max_views, androidx.camera.camera2.internal.l.b(this.screen_hold_time, (iHashCode + (textBanner != null ? textBanner.hashCode() : 0)) * 37, 37), 37), 37, this.image_id), 37, this.id);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        int iB2 = defpackage.w.b((iB + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 37, 37, this.entity_type);
        Instant instant = this.start_time;
        int iHashCode2 = (iB2 + (instant != null ? instant.hashCode() : 0)) * 37;
        Instant instant2 = this.end_time;
        int iHashCode3 = (iHashCode2 + (instant2 != null ? instant2.hashCode() : 0)) * 37;
        DynamicWidget dynamicWidget = this.dynamic_widget;
        int iHashCode4 = (iHashCode3 + (dynamicWidget != null ? dynamicWidget.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iC = defpackage.w.c((iHashCode4 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.is_manual_ads);
        Cta cta = this.action;
        int iHashCode5 = iC + (cta != null ? cta.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    /* JADX INFO: renamed from: is_manual_ads, reason: from getter */
    public final boolean getIs_manual_ads() {
        return this.is_manual_ads;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TextBanner textBanner = this.text_info;
        if (textBanner != null) {
            arrayList.add("text_info=" + textBanner);
        }
        com.appsflyer.internal.k.q(this.screen_hold_time, "screen_hold_time=", arrayList);
        com.appsflyer.internal.k.q(this.max_views, "max_views=", arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        if (frequencyCapping != null) {
            com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        Instant instant = this.start_time;
        if (instant != null) {
            arrayList.add("start_time=" + instant);
        }
        Instant instant2 = this.end_time;
        if (instant2 != null) {
            arrayList.add("end_time=" + instant2);
        }
        DynamicWidget dynamicWidget = this.dynamic_widget;
        if (dynamicWidget != null) {
            arrayList.add("dynamic_widget=" + dynamicWidget);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.appsflyer.internal.k.y("is_manual_ads=", arrayList, this.is_manual_ads);
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "SplashScreen{", "}", null, 56);
    }

    public SplashScreen() {
        this(null, 0, 0, null, null, null, null, null, null, null, null, false, null, null, 16383, null);
    }

    public SplashScreen(TextBanner textBanner, int i2, int i3, @NotNull String str, @NotNull String str2, FrequencyCapping frequencyCapping, @NotNull String str3, Instant instant, Instant instant2, DynamicWidget dynamicWidget, Analytics analytics, boolean z, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text_info = textBanner;
        this.screen_hold_time = i2;
        this.max_views = i3;
        this.image_id = str;
        this.id = str2;
        this.frequency_capping = frequencyCapping;
        this.entity_type = str3;
        this.start_time = instant;
        this.end_time = instant2;
        this.dynamic_widget = dynamicWidget;
        this.analytics = analytics;
        this.is_manual_ads = z;
        this.action = cta;
    }
}
