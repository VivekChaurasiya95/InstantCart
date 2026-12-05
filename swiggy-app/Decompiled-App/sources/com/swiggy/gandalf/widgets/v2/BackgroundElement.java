package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BÇ\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\f\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b+\u0010*R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b/\u0010*R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u0011\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b3\u0010*R\u001a\u0010\u0012\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b4\u0010*R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0015\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010(\u001a\u0004\b8\u0010*R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00109\u001a\u0004\b:\u0010;R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010?\u001a\u0004\b@\u0010AR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010B\u001a\u0004\bC\u0010DR \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010B\u001a\u0004\bE\u0010D¨\u0006F"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BackgroundElement;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "", "show_bottom_rounded_corners", "", "account_icon", "id", "", "aspect_ratio", "", "widget_ids", "child_widget_direction", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;", CollectionLinkProcessor.THEME, "entity_id", "entity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "item_id", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$ThemeConfig;", "theme_config", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/RiveEventAction;", "rive_event_actions", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;ZLjava/lang/String;Ljava/lang/String;FLjava/util/List;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/BottomBar$ThemeConfig;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "getBackground", "()Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "Z", "getShow_bottom_rounded_corners", "()Z", "Ljava/lang/String;", "getAccount_icon", "()Ljava/lang/String;", "getId", "F", "getAspect_ratio", "()F", "getChild_widget_direction", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;", "getTheme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme$ThemeInfo$ThemeType;", "getEntity_id", "getEntity_type", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getItem_id", "Lcom/swiggy/gandalf/widgets/v2/BottomBar$ThemeConfig;", "getTheme_config", "()Lcom/swiggy/gandalf/widgets/v2/BottomBar$ThemeConfig;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getWidget_ids", "()Ljava/util/List;", "getRive_event_actions", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BackgroundElement extends Message {

    @NotNull
    public static final ProtoAdapter<BackgroundElement> ADAPTER = new k0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BackgroundElement.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BackgroundElement", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/background_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "accountIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String account_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final Cta action;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final float aspect_ratio;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundDetails#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final BackgroundDetails background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "childWidgetDirection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String child_widget_direction;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String entity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final FrequencyCapping frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String item_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RiveEventAction#ADAPTER", jsonName = "riveEventActions", label = WireField.Label.REPEATED, schemaIndex = 15, tag = 16)
    @NotNull
    private final List<RiveEventAction> rive_event_actions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showBottomRoundedCorners", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean show_bottom_rounded_corners;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme$ThemeInfo$ThemeType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final Layout.Theme.ThemeInfo.ThemeType theme;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BottomBar$ThemeConfig#ADAPTER", jsonName = "themeConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final BottomBar.ThemeConfig theme_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetIds", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<String> widget_ids;

    public BackgroundElement(BackgroundDetails backgroundDetails, boolean z, String str, String str2, float f2, List list, String str3, Layout.Theme.ThemeInfo.ThemeType themeType, String str4, String str5, FrequencyCapping frequencyCapping, String str6, BottomBar.ThemeConfig themeConfig, Cta cta, Analytics analytics, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : backgroundDetails, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_INVALID.INSTANCE : themeType, (i2 & 256) != 0 ? "" : str4, (i2 & 512) != 0 ? "" : str5, (i2 & 1024) != 0 ? null : frequencyCapping, (i2 & Barcode.FORMAT_PDF417) == 0 ? str6 : "", (i2 & 4096) != 0 ? null : themeConfig, (i2 & 8192) != 0 ? null : cta, (i2 & 16384) != 0 ? null : analytics, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? EmptyList.f87280a : list2, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ByteString.f88811d : byteString);
    }

    public static BackgroundElement a(BackgroundElement backgroundElement, BackgroundDetails backgroundDetails, FrequencyCapping frequencyCapping, BottomBar.ThemeConfig themeConfig, Cta cta, Analytics analytics, List list, ByteString byteString) {
        boolean z = backgroundElement.show_bottom_rounded_corners;
        String str = backgroundElement.account_icon;
        String str2 = backgroundElement.id;
        float f2 = backgroundElement.aspect_ratio;
        List<String> list2 = backgroundElement.widget_ids;
        String str3 = backgroundElement.child_widget_direction;
        Layout.Theme.ThemeInfo.ThemeType themeType = backgroundElement.theme;
        String str4 = backgroundElement.entity_id;
        String str5 = backgroundElement.entity_type;
        String str6 = backgroundElement.item_id;
        backgroundElement.getClass();
        return new BackgroundElement(backgroundDetails, z, str, str2, f2, list2, str3, themeType, str4, str5, frequencyCapping, str6, themeConfig, cta, analytics, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackgroundElement)) {
            return false;
        }
        BackgroundElement backgroundElement = (BackgroundElement) obj;
        return Intrinsics.e(unknownFields(), backgroundElement.unknownFields()) && Intrinsics.e(this.background, backgroundElement.background) && this.show_bottom_rounded_corners == backgroundElement.show_bottom_rounded_corners && Intrinsics.e(this.account_icon, backgroundElement.account_icon) && Intrinsics.e(this.id, backgroundElement.id) && this.aspect_ratio == backgroundElement.aspect_ratio && Intrinsics.e(this.widget_ids, backgroundElement.widget_ids) && Intrinsics.e(this.child_widget_direction, backgroundElement.child_widget_direction) && Intrinsics.e(this.theme, backgroundElement.theme) && Intrinsics.e(this.entity_id, backgroundElement.entity_id) && Intrinsics.e(this.entity_type, backgroundElement.entity_type) && Intrinsics.e(this.frequency_capping, backgroundElement.frequency_capping) && Intrinsics.e(this.item_id, backgroundElement.item_id) && Intrinsics.e(this.theme_config, backgroundElement.theme_config) && Intrinsics.e(this.action, backgroundElement.action) && Intrinsics.e(this.analytics, backgroundElement.analytics) && Intrinsics.e(this.rive_event_actions, backgroundElement.rive_event_actions);
    }

    @NotNull
    public final String getAccount_icon() {
        return this.account_icon;
    }

    public final Cta getAction() {
        return this.action;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final float getAspect_ratio() {
        return this.aspect_ratio;
    }

    public final BackgroundDetails getBackground() {
        return this.background;
    }

    @NotNull
    public final String getChild_widget_direction() {
        return this.child_widget_direction;
    }

    @NotNull
    public final String getEntity_id() {
        return this.entity_id;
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
    public final String getItem_id() {
        return this.item_id;
    }

    @NotNull
    public final List<RiveEventAction> getRive_event_actions() {
        return this.rive_event_actions;
    }

    public final boolean getShow_bottom_rounded_corners() {
        return this.show_bottom_rounded_corners;
    }

    @NotNull
    public final Layout.Theme.ThemeInfo.ThemeType getTheme() {
        return this.theme;
    }

    public final BottomBar.ThemeConfig getTheme_config() {
        return this.theme_config;
    }

    @NotNull
    public final List<String> getWidget_ids() {
        return this.widget_ids;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        BackgroundDetails backgroundDetails = this.background;
        int iB = defpackage.w.b(defpackage.w.b((this.theme.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.d(androidx.appcompat.widget.a1.c(this.aspect_ratio, defpackage.w.b(defpackage.w.b(defpackage.w.c((iHashCode + (backgroundDetails != null ? backgroundDetails.hashCode() : 0)) * 37, 37, this.show_bottom_rounded_corners), 37, this.account_icon), 37, this.id), 37), 37, this.widget_ids), 37, this.child_widget_direction)) * 37, 37, this.entity_id), 37, this.entity_type);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        int iB2 = defpackage.w.b((iB + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 37, 37, this.item_id);
        BottomBar.ThemeConfig themeConfig = this.theme_config;
        int iHashCode2 = (iB2 + (themeConfig != null ? themeConfig.hashCode() : 0)) * 37;
        Cta cta = this.action;
        int iHashCode3 = (iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode4 = this.rive_event_actions.hashCode() + ((iHashCode3 + (analytics != null ? analytics.hashCode() : 0)) * 37);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        BackgroundDetails backgroundDetails = this.background;
        if (backgroundDetails != null) {
            arrayList.add("background=" + backgroundDetails);
        }
        com.appsflyer.internal.k.y("show_bottom_rounded_corners=", arrayList, this.show_bottom_rounded_corners);
        com.google.android.gms.internal.ads.a.v("account_icon=", Internal.sanitize(this.account_icon), arrayList);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.p("aspect_ratio=", this.aspect_ratio, arrayList);
        if (!this.widget_ids.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("widget_ids=", Internal.sanitize(this.widget_ids), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("child_widget_direction=", Internal.sanitize(this.child_widget_direction), arrayList);
        arrayList.add("theme=" + this.theme);
        com.google.android.gms.internal.ads.a.v("entity_id=", Internal.sanitize(this.entity_id), arrayList);
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        if (frequencyCapping != null) {
            com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("item_id=", Internal.sanitize(this.item_id), arrayList);
        BottomBar.ThemeConfig themeConfig = this.theme_config;
        if (themeConfig != null) {
            arrayList.add("theme_config=" + themeConfig);
        }
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        if (!this.rive_event_actions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("rive_event_actions=", arrayList, this.rive_event_actions);
        }
        return CollectionsKt.b0(arrayList, ", ", "BackgroundElement{", "}", null, 56);
    }

    public BackgroundElement() {
        this(null, false, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public BackgroundElement(BackgroundDetails backgroundDetails, boolean z, @NotNull String str, @NotNull String str2, float f2, @NotNull List<String> list, @NotNull String str3, @NotNull Layout.Theme.ThemeInfo.ThemeType themeType, @NotNull String str4, @NotNull String str5, FrequencyCapping frequencyCapping, @NotNull String str6, BottomBar.ThemeConfig themeConfig, Cta cta, Analytics analytics, @NotNull List<RiveEventAction> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.background = backgroundDetails;
        this.show_bottom_rounded_corners = z;
        this.account_icon = str;
        this.id = str2;
        this.aspect_ratio = f2;
        this.child_widget_direction = str3;
        this.theme = themeType;
        this.entity_id = str4;
        this.entity_type = str5;
        this.frequency_capping = frequencyCapping;
        this.item_id = str6;
        this.theme_config = themeConfig;
        this.action = cta;
        this.analytics = analytics;
        this.widget_ids = Internal.immutableCopyOf("widget_ids", list);
        this.rive_event_actions = Internal.immutableCopyOf("rive_event_actions", list2);
    }
}
