package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u0013\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b0\u0010#¨\u00061"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DiscoveryWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Engagement;", "engagement", "Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "dismiss_button", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "", "creative_id", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "creative_type", "", "aspect_ratio", "", "auto_close_time", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "frequency_capping_info", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Engagement;Lcom/swiggy/gandalf/widgets/v2/DismissButton;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CreativeType;FJLcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Engagement;", "getEngagement", "()Lcom/swiggy/gandalf/widgets/v2/Engagement;", "Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "getDismiss_button", "()Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/lang/String;", "getCreative_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getCreative_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "F", "getAspect_ratio", "()F", "J", "getAuto_close_time", "()J", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getFrequency_capping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getWidget_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscoveryWidget extends Message {

    @NotNull
    public static final ProtoAdapter<DiscoveryWidget> ADAPTER = new t5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DiscoveryWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.DiscoveryWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/discovery_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "aspectRatio", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final float aspect_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "autoCloseTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final long auto_close_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "creativeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final CreativeType creative_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DismissButton#ADAPTER", jsonName = "dismissButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final DismissButton dismiss_button;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Engagement#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Engagement engagement;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo#ADAPTER", jsonName = "frequencyCappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final FrequencyCappingInfo frequency_capping_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String widget_id;

    public /* synthetic */ DiscoveryWidget(Engagement engagement, DismissButton dismissButton, Cta cta, String str, CreativeType creativeType, float f2, long j2, FrequencyCappingInfo frequencyCappingInfo, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : engagement, (i2 & 2) != 0 ? null : dismissButton, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 32) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 64) != 0 ? 0L : j2, (i2 & 128) != 0 ? null : frequencyCappingInfo, (i2 & 256) != 0 ? "" : str2, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static DiscoveryWidget a(DiscoveryWidget discoveryWidget, Engagement engagement, DismissButton dismissButton, Cta cta, FrequencyCappingInfo frequencyCappingInfo, ByteString byteString) {
        String str = discoveryWidget.creative_id;
        CreativeType creativeType = discoveryWidget.creative_type;
        float f2 = discoveryWidget.aspect_ratio;
        long j2 = discoveryWidget.auto_close_time;
        String str2 = discoveryWidget.widget_id;
        discoveryWidget.getClass();
        return new DiscoveryWidget(engagement, dismissButton, cta, str, creativeType, f2, j2, frequencyCappingInfo, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiscoveryWidget)) {
            return false;
        }
        DiscoveryWidget discoveryWidget = (DiscoveryWidget) obj;
        return Intrinsics.e(unknownFields(), discoveryWidget.unknownFields()) && Intrinsics.e(this.engagement, discoveryWidget.engagement) && Intrinsics.e(this.dismiss_button, discoveryWidget.dismiss_button) && Intrinsics.e(this.action, discoveryWidget.action) && Intrinsics.e(this.creative_id, discoveryWidget.creative_id) && Intrinsics.e(this.creative_type, discoveryWidget.creative_type) && this.aspect_ratio == discoveryWidget.aspect_ratio && this.auto_close_time == discoveryWidget.auto_close_time && Intrinsics.e(this.frequency_capping_info, discoveryWidget.frequency_capping_info) && Intrinsics.e(this.widget_id, discoveryWidget.widget_id);
    }

    public final Cta getAction() {
        return this.action;
    }

    public final float getAspect_ratio() {
        return this.aspect_ratio;
    }

    public final long getAuto_close_time() {
        return this.auto_close_time;
    }

    @NotNull
    public final String getCreative_id() {
        return this.creative_id;
    }

    @NotNull
    public final CreativeType getCreative_type() {
        return this.creative_type;
    }

    public final DismissButton getDismiss_button() {
        return this.dismiss_button;
    }

    public final Engagement getEngagement() {
        return this.engagement;
    }

    public final FrequencyCappingInfo getFrequency_capping_info() {
        return this.frequency_capping_info;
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
        int iHashCode = unknownFields().hashCode() * 37;
        Engagement engagement = this.engagement;
        int iHashCode2 = (iHashCode + (engagement != null ? engagement.hashCode() : 0)) * 37;
        DismissButton dismissButton = this.dismiss_button;
        int iHashCode3 = (iHashCode2 + (dismissButton != null ? dismissButton.hashCode() : 0)) * 37;
        Cta cta = this.action;
        int iC = androidx.camera.camera2.internal.l.c(androidx.appcompat.widget.a1.c(this.aspect_ratio, (this.creative_type.hashCode() + defpackage.w.b((iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.creative_id)) * 37, 37), 37, this.auto_close_time);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        int iHashCode4 = this.widget_id.hashCode() + ((iC + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0)) * 37);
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
        Engagement engagement = this.engagement;
        if (engagement != null) {
            arrayList.add("engagement=" + engagement);
        }
        DismissButton dismissButton = this.dismiss_button;
        if (dismissButton != null) {
            arrayList.add("dismiss_button=" + dismissButton);
        }
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        arrayList.add("creative_type=" + this.creative_type);
        com.google.android.gms.internal.ads.a.p("aspect_ratio=", this.aspect_ratio, arrayList);
        com.google.android.gms.internal.ads.a.o(this.auto_close_time, "auto_close_time=", arrayList);
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        if (frequencyCappingInfo != null) {
            arrayList.add("frequency_capping_info=" + frequencyCappingInfo);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DiscoveryWidget{", "}", null, 56);
    }

    public DiscoveryWidget() {
        this(null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, null, null, null, 1023, null);
    }

    public DiscoveryWidget(Engagement engagement, DismissButton dismissButton, Cta cta, @NotNull String str, @NotNull CreativeType creativeType, float f2, long j2, FrequencyCappingInfo frequencyCappingInfo, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.engagement = engagement;
        this.dismiss_button = dismissButton;
        this.action = cta;
        this.creative_id = str;
        this.creative_type = creativeType;
        this.aspect_ratio = f2;
        this.auto_close_time = j2;
        this.frequency_capping_info = frequencyCappingInfo;
        this.widget_id = str2;
    }
}
