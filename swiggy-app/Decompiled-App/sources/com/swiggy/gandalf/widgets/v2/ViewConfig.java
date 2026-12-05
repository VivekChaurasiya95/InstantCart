package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0085\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010!\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b\n\u0010'R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00104\u001a\u0004\b5\u00106R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00107\u001a\u0004\b8\u00109¨\u0006:"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ViewConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/SolidBackgroundConfig;", "solid_background_config", "Lcom/swiggy/gandalf/widgets/v2/GradientBackgroundConfig;", "gradient_background_config", "Lcom/swiggy/gandalf/widgets/v2/BorderConfig;", "border", "", "is_visible", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/SolidBorderConfig;", "solid_border", "Lcom/swiggy/gandalf/widgets/v2/GradientBorderConfig;", "gradient_border", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "corner_radius", "Lcom/swiggy/gandalf/widgets/v2/CardVisibility;", "visibility", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/SolidBackgroundConfig;Lcom/swiggy/gandalf/widgets/v2/GradientBackgroundConfig;Lcom/swiggy/gandalf/widgets/v2/BorderConfig;ZLcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/SolidBorderConfig;Lcom/swiggy/gandalf/widgets/v2/GradientBorderConfig;Lcom/swiggy/gandalf/widgets/v2/CornerRadius;Lcom/swiggy/gandalf/widgets/v2/CardVisibility;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/SolidBackgroundConfig;", "getSolid_background_config", "()Lcom/swiggy/gandalf/widgets/v2/SolidBackgroundConfig;", "Lcom/swiggy/gandalf/widgets/v2/GradientBackgroundConfig;", "getGradient_background_config", "()Lcom/swiggy/gandalf/widgets/v2/GradientBackgroundConfig;", "Lcom/swiggy/gandalf/widgets/v2/BorderConfig;", "getBorder", "()Lcom/swiggy/gandalf/widgets/v2/BorderConfig;", "getBorder$annotations", "()V", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/SolidBorderConfig;", "getSolid_border", "()Lcom/swiggy/gandalf/widgets/v2/SolidBorderConfig;", "Lcom/swiggy/gandalf/widgets/v2/GradientBorderConfig;", "getGradient_border", "()Lcom/swiggy/gandalf/widgets/v2/GradientBorderConfig;", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "Lcom/swiggy/gandalf/widgets/v2/CardVisibility;", "getVisibility", "()Lcom/swiggy/gandalf/widgets/v2/CardVisibility;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ViewConfig extends Message {

    @NotNull
    public static final ProtoAdapter<ViewConfig> ADAPTER = new wq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ViewConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ViewConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/dynamic_creative_info_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 4)
    private final Cta action;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderConfig#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 2)
    private final BorderConfig border;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 8)
    private final CornerRadius corner_radius;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientBackgroundConfig#ADAPTER", jsonName = "gradientBackgroundConfig", oneofName = AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, schemaIndex = 1, tag = 9)
    private final GradientBackgroundConfig gradient_background_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientBorderConfig#ADAPTER", jsonName = "gradientBorder", oneofName = "border_style", schemaIndex = 7, tag = 7)
    private final GradientBorderConfig gradient_border;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isVisible", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 3)
    private final boolean is_visible;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SolidBackgroundConfig#ADAPTER", jsonName = "solidBackgroundConfig", oneofName = AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, schemaIndex = 0, tag = 1)
    private final SolidBackgroundConfig solid_background_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SolidBorderConfig#ADAPTER", jsonName = "solidBorder", oneofName = "border_style", schemaIndex = 6, tag = 6)
    private final SolidBorderConfig solid_border;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CardVisibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final CardVisibility visibility;

    public /* synthetic */ ViewConfig(SolidBackgroundConfig solidBackgroundConfig, GradientBackgroundConfig gradientBackgroundConfig, BorderConfig borderConfig, boolean z, Cta cta, Analytics analytics, SolidBorderConfig solidBorderConfig, GradientBorderConfig gradientBorderConfig, CornerRadius cornerRadius, CardVisibility cardVisibility, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : solidBackgroundConfig, (i2 & 2) != 0 ? null : gradientBackgroundConfig, (i2 & 4) != 0 ? null : borderConfig, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? null : solidBorderConfig, (i2 & 128) != 0 ? null : gradientBorderConfig, (i2 & 256) != 0 ? null : cornerRadius, (i2 & 512) != 0 ? CardVisibility.CARD_VISIBILITY_INVALID.INSTANCE : cardVisibility, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static ViewConfig a(ViewConfig viewConfig, SolidBackgroundConfig solidBackgroundConfig, GradientBackgroundConfig gradientBackgroundConfig, BorderConfig borderConfig, Cta cta, Analytics analytics, SolidBorderConfig solidBorderConfig, GradientBorderConfig gradientBorderConfig, CornerRadius cornerRadius, ByteString byteString) {
        boolean z = viewConfig.is_visible;
        CardVisibility cardVisibility = viewConfig.visibility;
        viewConfig.getClass();
        return new ViewConfig(solidBackgroundConfig, gradientBackgroundConfig, borderConfig, z, cta, analytics, solidBorderConfig, gradientBorderConfig, cornerRadius, cardVisibility, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getBorder$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ViewConfig)) {
            return false;
        }
        ViewConfig viewConfig = (ViewConfig) obj;
        return Intrinsics.e(unknownFields(), viewConfig.unknownFields()) && Intrinsics.e(this.solid_background_config, viewConfig.solid_background_config) && Intrinsics.e(this.gradient_background_config, viewConfig.gradient_background_config) && Intrinsics.e(this.border, viewConfig.border) && this.is_visible == viewConfig.is_visible && Intrinsics.e(this.action, viewConfig.action) && Intrinsics.e(this.analytics, viewConfig.analytics) && Intrinsics.e(this.solid_border, viewConfig.solid_border) && Intrinsics.e(this.gradient_border, viewConfig.gradient_border) && Intrinsics.e(this.corner_radius, viewConfig.corner_radius) && Intrinsics.e(this.visibility, viewConfig.visibility);
    }

    public final Cta getAction() {
        return this.action;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final BorderConfig getBorder() {
        return this.border;
    }

    public final CornerRadius getCorner_radius() {
        return this.corner_radius;
    }

    public final GradientBackgroundConfig getGradient_background_config() {
        return this.gradient_background_config;
    }

    public final GradientBorderConfig getGradient_border() {
        return this.gradient_border;
    }

    public final SolidBackgroundConfig getSolid_background_config() {
        return this.solid_background_config;
    }

    public final SolidBorderConfig getSolid_border() {
        return this.solid_border;
    }

    @NotNull
    public final CardVisibility getVisibility() {
        return this.visibility;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        SolidBackgroundConfig solidBackgroundConfig = this.solid_background_config;
        int iHashCode2 = (iHashCode + (solidBackgroundConfig != null ? solidBackgroundConfig.hashCode() : 0)) * 37;
        GradientBackgroundConfig gradientBackgroundConfig = this.gradient_background_config;
        int iHashCode3 = (iHashCode2 + (gradientBackgroundConfig != null ? gradientBackgroundConfig.hashCode() : 0)) * 37;
        BorderConfig borderConfig = this.border;
        int iC = defpackage.w.c((iHashCode3 + (borderConfig != null ? borderConfig.hashCode() : 0)) * 37, 37, this.is_visible);
        Cta cta = this.action;
        int iHashCode4 = (iC + (cta != null ? cta.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode5 = (iHashCode4 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        SolidBorderConfig solidBorderConfig = this.solid_border;
        int iHashCode6 = (iHashCode5 + (solidBorderConfig != null ? solidBorderConfig.hashCode() : 0)) * 37;
        GradientBorderConfig gradientBorderConfig = this.gradient_border;
        int iHashCode7 = (iHashCode6 + (gradientBorderConfig != null ? gradientBorderConfig.hashCode() : 0)) * 37;
        CornerRadius cornerRadius = this.corner_radius;
        int iHashCode8 = this.visibility.hashCode() + ((iHashCode7 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37);
        this.hashCode = iHashCode8;
        return iHashCode8;
    }

    /* JADX INFO: renamed from: is_visible, reason: from getter */
    public final boolean getIs_visible() {
        return this.is_visible;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        SolidBackgroundConfig solidBackgroundConfig = this.solid_background_config;
        if (solidBackgroundConfig != null) {
            arrayList.add("solid_background_config=" + solidBackgroundConfig);
        }
        GradientBackgroundConfig gradientBackgroundConfig = this.gradient_background_config;
        if (gradientBackgroundConfig != null) {
            arrayList.add("gradient_background_config=" + gradientBackgroundConfig);
        }
        BorderConfig borderConfig = this.border;
        if (borderConfig != null) {
            arrayList.add("border=" + borderConfig);
        }
        com.appsflyer.internal.k.y("is_visible=", arrayList, this.is_visible);
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        SolidBorderConfig solidBorderConfig = this.solid_border;
        if (solidBorderConfig != null) {
            arrayList.add("solid_border=" + solidBorderConfig);
        }
        GradientBorderConfig gradientBorderConfig = this.gradient_border;
        if (gradientBorderConfig != null) {
            arrayList.add("gradient_border=" + gradientBorderConfig);
        }
        CornerRadius cornerRadius = this.corner_radius;
        if (cornerRadius != null) {
            arrayList.add("corner_radius=" + cornerRadius);
        }
        arrayList.add("visibility=" + this.visibility);
        return CollectionsKt.b0(arrayList, ", ", "ViewConfig{", "}", null, 56);
    }

    public ViewConfig() {
        this(null, null, null, false, null, null, null, null, null, null, null, 2047, null);
    }

    public ViewConfig(SolidBackgroundConfig solidBackgroundConfig, GradientBackgroundConfig gradientBackgroundConfig, BorderConfig borderConfig, boolean z, Cta cta, Analytics analytics, SolidBorderConfig solidBorderConfig, GradientBorderConfig gradientBorderConfig, CornerRadius cornerRadius, @NotNull CardVisibility cardVisibility, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.solid_background_config = solidBackgroundConfig;
        this.gradient_background_config = gradientBackgroundConfig;
        this.border = borderConfig;
        this.is_visible = z;
        this.action = cta;
        this.analytics = analytics;
        this.solid_border = solidBorderConfig;
        this.gradient_border = gradientBorderConfig;
        this.corner_radius = cornerRadius;
        this.visibility = cardVisibility;
        if (Internal.countNonNull(solidBackgroundConfig, gradientBackgroundConfig) <= 1) {
            if (Internal.countNonNull(solidBorderConfig, gradientBorderConfig) <= 1) {
                return;
            }
            com.google.gson.internal.c.t("At most one of solid_border, gradient_border may be non-null");
            throw null;
        }
        com.google.gson.internal.c.t("At most one of solid_background_config, gradient_background_config may be non-null");
        throw null;
    }
}
