package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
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
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0004KLMNBÁ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010%R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b-\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00104\u001a\u0004\b5\u00106R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00107\u001a\u0004\b8\u00109R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0015\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010*\u001a\u0004\b=\u0010,R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u0018\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010'\u001a\u0004\bA\u0010)R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010B\u001a\u0004\bC\u0010DR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010E\u001a\u0004\bF\u0010GR\u001a\u0010\u001e\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010H\u001a\u0004\bI\u0010J¨\u0006O"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton;", "Lcom/squareup/wire/Message;", "", "", "min_progress", "max_progress", "", "progress_on_selection", "", "center_icon", "diameter", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "stroke_config", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$IconBackgroundConfig;", "icon_background_config", "Lcom/swiggy/gandalf/widgets/v2/Margin;", "margin", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "time", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$Button;", "button", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant;", "mode", "Lokio/ByteString;", "unknownFields", "<init>", "(IIFLjava/lang/String;ILcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$IconBackgroundConfig;Lcom/swiggy/gandalf/widgets/v2/Margin;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;FLcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$Button;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant;Lokio/ByteString;)V", "I", "getMin_progress", "()I", "getMax_progress", "F", "getProgress_on_selection", "()F", "Ljava/lang/String;", "getCenter_icon", "()Ljava/lang/String;", "getDiameter", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "getStroke_config", "()Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$IconBackgroundConfig;", "getIcon_background_config", "()Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$IconBackgroundConfig;", "Lcom/swiggy/gandalf/widgets/v2/Margin;", "getMargin", "()Lcom/swiggy/gandalf/widgets/v2/Margin;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getWidget_id", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTime", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$Button;", "getButton", "()Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$Button;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant;", "getMode", "()Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant;", "StrokeConfig", "IconBackgroundConfig", "Button", "ButtonMeta", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FloatingProgressButton extends Message {

    @NotNull
    public static final ProtoAdapter<FloatingProgressButton> ADAPTER = new z7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FloatingProgressButton.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FloatingProgressButton", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/floating_button.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingProgressButton$Button#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final Button button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "centerIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String center_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int diameter;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingProgressButton$IconBackgroundConfig#ADAPTER", jsonName = "iconBackgroundConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final IconBackgroundConfig icon_background_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Margin#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Margin margin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", jsonName = "maxProgress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int max_progress;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", jsonName = "minProgress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int min_progress;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingProgressButtonVariant#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final FloatingProgressButtonVariant mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "progressOnSelection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final float progress_on_selection;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingProgressButton$StrokeConfig#ADAPTER", jsonName = "strokeConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final StrokeConfig stroke_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final TextInfo text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final float time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String widget_id;

    public /* synthetic */ FloatingProgressButton(int i2, int i3, float f2, String str, int i4, StrokeConfig strokeConfig, IconBackgroundConfig iconBackgroundConfig, Margin margin, Cta cta, Analytics analytics, String str2, TextInfo textInfo, float f3, Button button, ContainerStyle containerStyle, FloatingProgressButtonVariant floatingProgressButtonVariant, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? 0.0f : f2, (i5 & 8) != 0 ? "" : str, (i5 & 16) == 0 ? i4 : 0, (i5 & 32) != 0 ? null : strokeConfig, (i5 & 64) != 0 ? null : iconBackgroundConfig, (i5 & 128) != 0 ? null : margin, (i5 & 256) != 0 ? null : cta, (i5 & 512) != 0 ? null : analytics, (i5 & 1024) == 0 ? str2 : "", (i5 & Barcode.FORMAT_PDF417) != 0 ? null : textInfo, (i5 & 4096) == 0 ? f3 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (i5 & 8192) != 0 ? null : button, (i5 & 16384) != 0 ? null : containerStyle, (i5 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? FloatingProgressButtonVariant.FLOATING_PROGRESS_BUTTON_VARIANT_INVALID.INSTANCE : floatingProgressButtonVariant, (i5 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ByteString.f88811d : byteString);
    }

    public static FloatingProgressButton a(FloatingProgressButton floatingProgressButton, StrokeConfig strokeConfig, IconBackgroundConfig iconBackgroundConfig, Margin margin, Cta cta, Analytics analytics, TextInfo textInfo, Button button, ContainerStyle containerStyle, ByteString byteString) {
        int i2 = floatingProgressButton.min_progress;
        int i3 = floatingProgressButton.max_progress;
        float f2 = floatingProgressButton.progress_on_selection;
        String str = floatingProgressButton.center_icon;
        int i4 = floatingProgressButton.diameter;
        String str2 = floatingProgressButton.widget_id;
        float f3 = floatingProgressButton.time;
        FloatingProgressButtonVariant floatingProgressButtonVariant = floatingProgressButton.mode;
        floatingProgressButton.getClass();
        return new FloatingProgressButton(i2, i3, f2, str, i4, strokeConfig, iconBackgroundConfig, margin, cta, analytics, str2, textInfo, f3, button, containerStyle, floatingProgressButtonVariant, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FloatingProgressButton)) {
            return false;
        }
        FloatingProgressButton floatingProgressButton = (FloatingProgressButton) obj;
        return Intrinsics.e(unknownFields(), floatingProgressButton.unknownFields()) && this.min_progress == floatingProgressButton.min_progress && this.max_progress == floatingProgressButton.max_progress && this.progress_on_selection == floatingProgressButton.progress_on_selection && Intrinsics.e(this.center_icon, floatingProgressButton.center_icon) && this.diameter == floatingProgressButton.diameter && Intrinsics.e(this.stroke_config, floatingProgressButton.stroke_config) && Intrinsics.e(this.icon_background_config, floatingProgressButton.icon_background_config) && Intrinsics.e(this.margin, floatingProgressButton.margin) && Intrinsics.e(this.cta, floatingProgressButton.cta) && Intrinsics.e(this.analytics, floatingProgressButton.analytics) && Intrinsics.e(this.widget_id, floatingProgressButton.widget_id) && Intrinsics.e(this.text, floatingProgressButton.text) && this.time == floatingProgressButton.time && Intrinsics.e(this.button, floatingProgressButton.button) && Intrinsics.e(this.container_style, floatingProgressButton.container_style) && Intrinsics.e(this.mode, floatingProgressButton.mode);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Button getButton() {
        return this.button;
    }

    @NotNull
    public final String getCenter_icon() {
        return this.center_icon;
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final int getDiameter() {
        return this.diameter;
    }

    public final IconBackgroundConfig getIcon_background_config() {
        return this.icon_background_config;
    }

    public final Margin getMargin() {
        return this.margin;
    }

    public final int getMax_progress() {
        return this.max_progress;
    }

    public final int getMin_progress() {
        return this.min_progress;
    }

    @NotNull
    public final FloatingProgressButtonVariant getMode() {
        return this.mode;
    }

    public final float getProgress_on_selection() {
        return this.progress_on_selection;
    }

    public final StrokeConfig getStroke_config() {
        return this.stroke_config;
    }

    public final TextInfo getText() {
        return this.text;
    }

    public final float getTime() {
        return this.time;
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
        int iB = androidx.camera.camera2.internal.l.b(this.diameter, defpackage.w.b(androidx.appcompat.widget.a1.c(this.progress_on_selection, androidx.camera.camera2.internal.l.b(this.max_progress, androidx.camera.camera2.internal.l.b(this.min_progress, unknownFields().hashCode() * 37, 37), 37), 37), 37, this.center_icon), 37);
        StrokeConfig strokeConfig = this.stroke_config;
        int iHashCode = (iB + (strokeConfig != null ? strokeConfig.hashCode() : 0)) * 37;
        IconBackgroundConfig iconBackgroundConfig = this.icon_background_config;
        int iHashCode2 = (iHashCode + (iconBackgroundConfig != null ? iconBackgroundConfig.hashCode() : 0)) * 37;
        Margin margin = this.margin;
        int iHashCode3 = (iHashCode2 + (margin != null ? margin.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode4 = (iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iB2 = defpackage.w.b((iHashCode4 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.widget_id);
        TextInfo textInfo = this.text;
        int iC = androidx.appcompat.widget.a1.c(this.time, (iB2 + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37);
        Button button = this.button;
        int iHashCode5 = (iC + (button != null ? button.hashCode() : 0)) * 37;
        ContainerStyle containerStyle = this.container_style;
        int iHashCode6 = this.mode.hashCode() + ((iHashCode5 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.q(this.min_progress, "min_progress=", arrayList);
        com.appsflyer.internal.k.q(this.max_progress, "max_progress=", arrayList);
        com.google.android.gms.internal.ads.a.p("progress_on_selection=", this.progress_on_selection, arrayList);
        com.google.android.gms.internal.ads.a.v("center_icon=", Internal.sanitize(this.center_icon), arrayList);
        com.appsflyer.internal.k.q(this.diameter, "diameter=", arrayList);
        StrokeConfig strokeConfig = this.stroke_config;
        if (strokeConfig != null) {
            arrayList.add("stroke_config=" + strokeConfig);
        }
        IconBackgroundConfig iconBackgroundConfig = this.icon_background_config;
        if (iconBackgroundConfig != null) {
            arrayList.add("icon_background_config=" + iconBackgroundConfig);
        }
        Margin margin = this.margin;
        if (margin != null) {
            arrayList.add("margin=" + margin);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        TextInfo textInfo = this.text;
        if (textInfo != null) {
            h.z("text=", textInfo, arrayList);
        }
        com.google.android.gms.internal.ads.a.p("time=", this.time, arrayList);
        Button button = this.button;
        if (button != null) {
            arrayList.add("button=" + button);
        }
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        arrayList.add("mode=" + this.mode);
        return CollectionsKt.b0(arrayList, ", ", "FloatingProgressButton{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$IconBackgroundConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "incomplete_progress", "complete_progress", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "getIncomplete_progress", "()Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "getComplete_progress", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class IconBackgroundConfig extends Message {

        @NotNull
        public static final ProtoAdapter<IconBackgroundConfig> ADAPTER = new a8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(IconBackgroundConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FloatingProgressButton.IconBackgroundConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/floating_button.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundDetails#ADAPTER", jsonName = "completeProgress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final BackgroundDetails complete_progress;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundDetails#ADAPTER", jsonName = "incompleteProgress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final BackgroundDetails incomplete_progress;

        public /* synthetic */ IconBackgroundConfig(BackgroundDetails backgroundDetails, BackgroundDetails backgroundDetails2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : backgroundDetails, (i2 & 2) != 0 ? null : backgroundDetails2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof IconBackgroundConfig)) {
                return false;
            }
            IconBackgroundConfig iconBackgroundConfig = (IconBackgroundConfig) obj;
            return Intrinsics.e(unknownFields(), iconBackgroundConfig.unknownFields()) && Intrinsics.e(this.incomplete_progress, iconBackgroundConfig.incomplete_progress) && Intrinsics.e(this.complete_progress, iconBackgroundConfig.complete_progress);
        }

        public final BackgroundDetails getComplete_progress() {
            return this.complete_progress;
        }

        public final BackgroundDetails getIncomplete_progress() {
            return this.incomplete_progress;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            BackgroundDetails backgroundDetails = this.incomplete_progress;
            int iHashCode2 = (iHashCode + (backgroundDetails != null ? backgroundDetails.hashCode() : 0)) * 37;
            BackgroundDetails backgroundDetails2 = this.complete_progress;
            int iHashCode3 = iHashCode2 + (backgroundDetails2 != null ? backgroundDetails2.hashCode() : 0);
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
            BackgroundDetails backgroundDetails = this.incomplete_progress;
            if (backgroundDetails != null) {
                arrayList.add("incomplete_progress=" + backgroundDetails);
            }
            BackgroundDetails backgroundDetails2 = this.complete_progress;
            if (backgroundDetails2 != null) {
                arrayList.add("complete_progress=" + backgroundDetails2);
            }
            return CollectionsKt.b0(arrayList, ", ", "IconBackgroundConfig{", "}", null, 56);
        }

        public IconBackgroundConfig() {
            this(null, null, null, 7, null);
        }

        public IconBackgroundConfig(BackgroundDetails backgroundDetails, BackgroundDetails backgroundDetails2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.incomplete_progress = backgroundDetails;
            this.complete_progress = backgroundDetails2;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$Button;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "corner_radius", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$ButtonMeta;", "meta", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;ILcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$ButtonMeta;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "I", "getCorner_radius", "()I", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$ButtonMeta;", "getMeta", "()Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$ButtonMeta;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Button extends Message {

        @NotNull
        public static final ProtoAdapter<Button> ADAPTER = new x7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Button.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FloatingProgressButton.Button", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/floating_button.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final int corner_radius;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FloatingProgressButton$ButtonMeta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final ButtonMeta meta;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final TextInfo text;

        public /* synthetic */ Button(TextInfo textInfo, int i2, ButtonMeta buttonMeta, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : textInfo, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : buttonMeta, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static Button a(Button button, TextInfo textInfo, ButtonMeta buttonMeta, ByteString byteString) {
            int i2 = button.corner_radius;
            button.getClass();
            return new Button(textInfo, i2, buttonMeta, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Button)) {
                return false;
            }
            Button button = (Button) obj;
            return Intrinsics.e(unknownFields(), button.unknownFields()) && Intrinsics.e(this.text, button.text) && this.corner_radius == button.corner_radius && Intrinsics.e(this.meta, button.meta);
        }

        public final int getCorner_radius() {
            return this.corner_radius;
        }

        public final ButtonMeta getMeta() {
            return this.meta;
        }

        public final TextInfo getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            TextInfo textInfo = this.text;
            int iB = androidx.camera.camera2.internal.l.b(this.corner_radius, (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37);
            ButtonMeta buttonMeta = this.meta;
            int iHashCode2 = iB + (buttonMeta != null ? buttonMeta.hashCode() : 0);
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
            TextInfo textInfo = this.text;
            if (textInfo != null) {
                h.z("text=", textInfo, arrayList);
            }
            com.appsflyer.internal.k.q(this.corner_radius, "corner_radius=", arrayList);
            ButtonMeta buttonMeta = this.meta;
            if (buttonMeta != null) {
                arrayList.add("meta=" + buttonMeta);
            }
            return CollectionsKt.b0(arrayList, ", ", "Button{", "}", null, 56);
        }

        public Button() {
            this(null, 0, null, null, 15, null);
        }

        public Button(TextInfo textInfo, int i2, ButtonMeta buttonMeta, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = textInfo;
            this.corner_radius = i2;
            this.meta = buttonMeta;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$ButtonMeta;", "Lcom/squareup/wire/Message;", "", "", "icon", "", "dismiss_delay", "Lcom/swiggy/gandalf/widgets/v2/ButtonStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;FLcom/swiggy/gandalf/widgets/v2/ButtonStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "F", "getDismiss_delay", "()F", "Lcom/swiggy/gandalf/widgets/v2/ButtonStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ButtonStyle;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ButtonMeta extends Message {

        @NotNull
        public static final ProtoAdapter<ButtonMeta> ADAPTER = new y7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ButtonMeta.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FloatingProgressButton.ButtonMeta", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/floating_button.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "dismissDelay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final float dismiss_delay;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String icon;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ButtonStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final ButtonStyle style;

        public /* synthetic */ ButtonMeta(String str, float f2, ButtonStyle buttonStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 4) != 0 ? ButtonStyle.BUTTON_STYLE_INVALID.INSTANCE : buttonStyle, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static ButtonMeta a(ButtonMeta buttonMeta, ByteString byteString) {
            String str = buttonMeta.icon;
            float f2 = buttonMeta.dismiss_delay;
            ButtonStyle buttonStyle = buttonMeta.style;
            buttonMeta.getClass();
            return new ButtonMeta(str, f2, buttonStyle, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ButtonMeta)) {
                return false;
            }
            ButtonMeta buttonMeta = (ButtonMeta) obj;
            return Intrinsics.e(unknownFields(), buttonMeta.unknownFields()) && Intrinsics.e(this.icon, buttonMeta.icon) && this.dismiss_delay == buttonMeta.dismiss_delay && Intrinsics.e(this.style, buttonMeta.style);
        }

        public final float getDismiss_delay() {
            return this.dismiss_delay;
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        @NotNull
        public final ButtonStyle getStyle() {
            return this.style;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.style.hashCode() + androidx.appcompat.widget.a1.c(this.dismiss_delay, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon), 37);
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
            com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
            com.google.android.gms.internal.ads.a.p("dismiss_delay=", this.dismiss_delay, arrayList);
            arrayList.add("style=" + this.style);
            return CollectionsKt.b0(arrayList, ", ", "ButtonMeta{", "}", null, 56);
        }

        public ButtonMeta() {
            this(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }

        public ButtonMeta(@NotNull String str, float f2, @NotNull ButtonStyle buttonStyle, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.icon = str;
            this.dismiss_delay = f2;
            this.style = buttonStyle;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "Lcom/squareup/wire/Message;", "", "", "stroke_default_color", "stroke_progress_color", "", "stroke_width", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILokio/ByteString;)V", "Ljava/lang/String;", "getStroke_default_color", "()Ljava/lang/String;", "getStroke_progress_color", "I", "getStroke_width", "()I", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class StrokeConfig extends Message {

        @NotNull
        public static final ProtoAdapter<StrokeConfig> ADAPTER = new b8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StrokeConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FloatingProgressButton.StrokeConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/floating_button.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "strokeDefaultColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String stroke_default_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "strokeProgressColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String stroke_progress_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "strokeWidth", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int stroke_width;

        public /* synthetic */ StrokeConfig(String str, String str2, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static StrokeConfig a(StrokeConfig strokeConfig, ByteString byteString) {
            String str = strokeConfig.stroke_default_color;
            String str2 = strokeConfig.stroke_progress_color;
            int i2 = strokeConfig.stroke_width;
            strokeConfig.getClass();
            return new StrokeConfig(str, str2, i2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StrokeConfig)) {
                return false;
            }
            StrokeConfig strokeConfig = (StrokeConfig) obj;
            return Intrinsics.e(unknownFields(), strokeConfig.unknownFields()) && Intrinsics.e(this.stroke_default_color, strokeConfig.stroke_default_color) && Intrinsics.e(this.stroke_progress_color, strokeConfig.stroke_progress_color) && this.stroke_width == strokeConfig.stroke_width;
        }

        @NotNull
        public final String getStroke_default_color() {
            return this.stroke_default_color;
        }

        @NotNull
        public final String getStroke_progress_color() {
            return this.stroke_progress_color;
        }

        public final int getStroke_width() {
            return this.stroke_width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Integer.hashCode(this.stroke_width) + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.stroke_default_color), 37, this.stroke_progress_color);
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
            com.google.android.gms.internal.ads.a.v("stroke_default_color=", Internal.sanitize(this.stroke_default_color), arrayList);
            com.google.android.gms.internal.ads.a.v("stroke_progress_color=", Internal.sanitize(this.stroke_progress_color), arrayList);
            com.appsflyer.internal.k.q(this.stroke_width, "stroke_width=", arrayList);
            return CollectionsKt.b0(arrayList, ", ", "StrokeConfig{", "}", null, 56);
        }

        public StrokeConfig() {
            this(null, null, 0, null, 15, null);
        }

        public StrokeConfig(@NotNull String str, @NotNull String str2, int i2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.stroke_default_color = str;
            this.stroke_progress_color = str2;
            this.stroke_width = i2;
        }
    }

    public FloatingProgressButton() {
        this(0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 0, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, 131071, null);
    }

    public FloatingProgressButton(int i2, int i3, float f2, @NotNull String str, int i4, StrokeConfig strokeConfig, IconBackgroundConfig iconBackgroundConfig, Margin margin, Cta cta, Analytics analytics, @NotNull String str2, TextInfo textInfo, float f3, Button button, ContainerStyle containerStyle, @NotNull FloatingProgressButtonVariant floatingProgressButtonVariant, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.min_progress = i2;
        this.max_progress = i3;
        this.progress_on_selection = f2;
        this.center_icon = str;
        this.diameter = i4;
        this.stroke_config = strokeConfig;
        this.icon_background_config = iconBackgroundConfig;
        this.margin = margin;
        this.cta = cta;
        this.analytics = analytics;
        this.widget_id = str2;
        this.text = textInfo;
        this.time = f3;
        this.button = button;
        this.container_style = containerStyle;
        this.mode = floatingProgressButtonVariant;
    }
}
