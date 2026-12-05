package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0085\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b#\u0010\"R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiCTAPopUp;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "banner_id", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "subtitle", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "primary_cta", "secondary_cta", "Lcom/swiggy/gandalf/widgets/v2/RibbonAsset;", "banner_asset", "Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "dismiss_button", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "frequency_capping_info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/RibbonAsset;Lcom/swiggy/gandalf/widgets/v2/DismissButton;Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "getBanner_id", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtitle", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getPrimary_cta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getSecondary_cta", "Lcom/swiggy/gandalf/widgets/v2/RibbonAsset;", "getBanner_asset", "()Lcom/swiggy/gandalf/widgets/v2/RibbonAsset;", "Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "getDismiss_button", "()Lcom/swiggy/gandalf/widgets/v2/DismissButton;", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getFrequency_capping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiCTAPopUp extends Message {

    @NotNull
    public static final ProtoAdapter<MultiCTAPopUp> ADAPTER = new ff(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MultiCTAPopUp.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MultiCTAPopUp", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/multi_cta_popup.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RibbonAsset#ADAPTER", jsonName = "bannerAsset", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final RibbonAsset banner_asset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bannerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String banner_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DismissButton#ADAPTER", jsonName = "dismissButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final DismissButton dismiss_button;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo#ADAPTER", jsonName = "frequencyCappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final FrequencyCappingInfo frequency_capping_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "primaryCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta primary_cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "secondaryCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Cta secondary_cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TextInfo subtitle;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextInfo title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String widget_id;

    public /* synthetic */ MultiCTAPopUp(String str, String str2, TextInfo textInfo, TextInfo textInfo2, Cta cta, Cta cta2, RibbonAsset ribbonAsset, DismissButton dismissButton, FrequencyCappingInfo frequencyCappingInfo, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : textInfo, (i2 & 8) != 0 ? null : textInfo2, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : cta2, (i2 & 64) != 0 ? null : ribbonAsset, (i2 & 128) != 0 ? null : dismissButton, (i2 & 256) != 0 ? null : frequencyCappingInfo, (i2 & 512) != 0 ? null : analytics, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static MultiCTAPopUp a(MultiCTAPopUp multiCTAPopUp, TextInfo textInfo, TextInfo textInfo2, Cta cta, Cta cta2, RibbonAsset ribbonAsset, DismissButton dismissButton, FrequencyCappingInfo frequencyCappingInfo, Analytics analytics, ByteString byteString) {
        String str = multiCTAPopUp.widget_id;
        String str2 = multiCTAPopUp.banner_id;
        multiCTAPopUp.getClass();
        return new MultiCTAPopUp(str, str2, textInfo, textInfo2, cta, cta2, ribbonAsset, dismissButton, frequencyCappingInfo, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MultiCTAPopUp)) {
            return false;
        }
        MultiCTAPopUp multiCTAPopUp = (MultiCTAPopUp) obj;
        return Intrinsics.e(unknownFields(), multiCTAPopUp.unknownFields()) && Intrinsics.e(this.widget_id, multiCTAPopUp.widget_id) && Intrinsics.e(this.banner_id, multiCTAPopUp.banner_id) && Intrinsics.e(this.title, multiCTAPopUp.title) && Intrinsics.e(this.subtitle, multiCTAPopUp.subtitle) && Intrinsics.e(this.primary_cta, multiCTAPopUp.primary_cta) && Intrinsics.e(this.secondary_cta, multiCTAPopUp.secondary_cta) && Intrinsics.e(this.banner_asset, multiCTAPopUp.banner_asset) && Intrinsics.e(this.dismiss_button, multiCTAPopUp.dismiss_button) && Intrinsics.e(this.frequency_capping_info, multiCTAPopUp.frequency_capping_info) && Intrinsics.e(this.analytics, multiCTAPopUp.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final RibbonAsset getBanner_asset() {
        return this.banner_asset;
    }

    @NotNull
    public final String getBanner_id() {
        return this.banner_id;
    }

    public final DismissButton getDismiss_button() {
        return this.dismiss_button;
    }

    public final FrequencyCappingInfo getFrequency_capping_info() {
        return this.frequency_capping_info;
    }

    public final Cta getPrimary_cta() {
        return this.primary_cta;
    }

    public final Cta getSecondary_cta() {
        return this.secondary_cta;
    }

    public final TextInfo getSubtitle() {
        return this.subtitle;
    }

    public final TextInfo getTitle() {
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
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.widget_id), 37, this.banner_id);
        TextInfo textInfo = this.title;
        int iHashCode = (iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.subtitle;
        int iHashCode2 = (iHashCode + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
        Cta cta = this.primary_cta;
        int iHashCode3 = (iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37;
        Cta cta2 = this.secondary_cta;
        int iHashCode4 = (iHashCode3 + (cta2 != null ? cta2.hashCode() : 0)) * 37;
        RibbonAsset ribbonAsset = this.banner_asset;
        int iHashCode5 = (iHashCode4 + (ribbonAsset != null ? ribbonAsset.hashCode() : 0)) * 37;
        DismissButton dismissButton = this.dismiss_button;
        int iHashCode6 = (iHashCode5 + (dismissButton != null ? dismissButton.hashCode() : 0)) * 37;
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        int iHashCode7 = (iHashCode6 + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode8 = iHashCode7 + (analytics != null ? analytics.hashCode() : 0);
        this.hashCode = iHashCode8;
        return iHashCode8;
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
        TextInfo textInfo = this.title;
        if (textInfo != null) {
            h.z("title=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.subtitle;
        if (textInfo2 != null) {
            h.z("subtitle=", textInfo2, arrayList);
        }
        Cta cta = this.primary_cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("primary_cta=", cta, arrayList);
        }
        Cta cta2 = this.secondary_cta;
        if (cta2 != null) {
            com.appsflyer.internal.k.u("secondary_cta=", cta2, arrayList);
        }
        RibbonAsset ribbonAsset = this.banner_asset;
        if (ribbonAsset != null) {
            arrayList.add("banner_asset=" + ribbonAsset);
        }
        DismissButton dismissButton = this.dismiss_button;
        if (dismissButton != null) {
            arrayList.add("dismiss_button=" + dismissButton);
        }
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        if (frequencyCappingInfo != null) {
            arrayList.add("frequency_capping_info=" + frequencyCappingInfo);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "MultiCTAPopUp{", "}", null, 56);
    }

    public MultiCTAPopUp() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public MultiCTAPopUp(@NotNull String str, @NotNull String str2, TextInfo textInfo, TextInfo textInfo2, Cta cta, Cta cta2, RibbonAsset ribbonAsset, DismissButton dismissButton, FrequencyCappingInfo frequencyCappingInfo, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_id = str;
        this.banner_id = str2;
        this.title = textInfo;
        this.subtitle = textInfo2;
        this.primary_cta = cta;
        this.secondary_cta = cta2;
        this.banner_asset = ribbonAsset;
        this.dismiss_button = dismissButton;
        this.frequency_capping_info = frequencyCappingInfo;
        this.analytics = analytics;
    }
}
