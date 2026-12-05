package in.swiggy.android.tejas.commons.listing.cta.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.AnyMessage;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0095\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u00104\u001a\u00020\u0004HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0097\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÆ\u0001J\u0006\u0010?\u001a\u00020@J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0003J\t\u0010E\u001a\u00020@HÖ\u0001J\t\u0010F\u001a\u00020\u0004HÖ\u0001J\u0016\u0010G\u001a\u00020+2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020@R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R*\u0010)\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010*X\u0086\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006K"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "link", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "type", "subText", "meta", "Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo;", "strikethroughText", "ctaInfo", "Lcom/squareup/wire/AnyMessage;", "disabledText", "tooltip", "Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "creativeId", ComposeSessionReplayConstants.CSS.HEIGHT, "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo;Ljava/lang/String;Lcom/squareup/wire/AnyMessage;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;)V", "getLink", "()Ljava/lang/String;", "getText", "getType", "getSubText", "getMeta", "()Lin/swiggy/android/tejas/commons/feature/listing/cta/model/CtaMetaInfo;", "getStrikethroughText", "getCtaInfo", "()Lcom/squareup/wire/AnyMessage;", "getDisabledText", "getTooltip", "()Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getCreativeId", "getHeight", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "onClick", "Lkotlin/Function0;", "", "getOnClick$annotations", "()V", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "setOnClick", "(Lkotlin/jvm/functions/Function0;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CTA implements Serializable, Parcelable {

    @NotNull
    public static final Parcelable.Creator<CTA> CREATOR = new Creator();
    private final AnalyticsData analytics;

    @SerializedName("creativeId")
    private final String creativeId;
    private final AnyMessage ctaInfo;
    private final String disabledText;
    private final Dimension height;

    @SerializedName("link")
    private final String link;
    private final CtaMetaInfo meta;
    private Function0<Unit> onClick;

    @SerializedName("strikethroughText")
    private final String strikethroughText;

    @SerializedName("subtext")
    private final String subText;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;
    private final ToolTipInfoEntity tooltip;

    @SerializedName("type")
    @NotNull
    private final String type;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<CTA> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CTA createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CTA(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : CtaMetaInfo.CREATOR.createFromParcel(parcel), parcel.readString(), (AnyMessage) parcel.readSerializable(), parcel.readString(), parcel.readInt() == 0 ? null : ToolTipInfoEntity.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AnalyticsData.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() != 0 ? Dimension.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CTA[] newArray(int i2) {
            return new CTA[i2];
        }
    }

    public /* synthetic */ CTA(String str, String str2, String str3, String str4, CtaMetaInfo ctaMetaInfo, String str5, AnyMessage anyMessage, String str6, ToolTipInfoEntity toolTipInfoEntity, AnalyticsData analyticsData, String str7, Dimension dimension, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : ctaMetaInfo, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : anyMessage, (i2 & 128) != 0 ? null : str6, (i2 & 256) != 0 ? null : toolTipInfoEntity, (i2 & 512) != 0 ? null : analyticsData, (i2 & 1024) != 0 ? null : str7, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : dimension);
    }

    public static /* synthetic */ CTA copy$default(CTA cta, String str, String str2, String str3, String str4, CtaMetaInfo ctaMetaInfo, String str5, AnyMessage anyMessage, String str6, ToolTipInfoEntity toolTipInfoEntity, AnalyticsData analyticsData, String str7, Dimension dimension, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cta.link;
        }
        if ((i2 & 2) != 0) {
            str2 = cta.text;
        }
        if ((i2 & 4) != 0) {
            str3 = cta.type;
        }
        if ((i2 & 8) != 0) {
            str4 = cta.subText;
        }
        if ((i2 & 16) != 0) {
            ctaMetaInfo = cta.meta;
        }
        if ((i2 & 32) != 0) {
            str5 = cta.strikethroughText;
        }
        if ((i2 & 64) != 0) {
            anyMessage = cta.ctaInfo;
        }
        if ((i2 & 128) != 0) {
            str6 = cta.disabledText;
        }
        if ((i2 & 256) != 0) {
            toolTipInfoEntity = cta.tooltip;
        }
        if ((i2 & 512) != 0) {
            analyticsData = cta.analytics;
        }
        if ((i2 & 1024) != 0) {
            str7 = cta.creativeId;
        }
        if ((i2 & Barcode.FORMAT_PDF417) != 0) {
            dimension = cta.height;
        }
        String str8 = str7;
        Dimension dimension2 = dimension;
        ToolTipInfoEntity toolTipInfoEntity2 = toolTipInfoEntity;
        AnalyticsData analyticsData2 = analyticsData;
        AnyMessage anyMessage2 = anyMessage;
        String str9 = str6;
        CtaMetaInfo ctaMetaInfo2 = ctaMetaInfo;
        String str10 = str5;
        return cta.copy(str, str2, str3, str4, ctaMetaInfo2, str10, anyMessage2, str9, toolTipInfoEntity2, analyticsData2, str8, dimension2);
    }

    public static /* synthetic */ void getOnClick$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCreativeId() {
        return this.creativeId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Dimension getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CtaMetaInfo getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStrikethroughText() {
        return this.strikethroughText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AnyMessage getCtaInfo() {
        return this.ctaInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDisabledText() {
        return this.disabledText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ToolTipInfoEntity getTooltip() {
        return this.tooltip;
    }

    @NotNull
    public final CTA copy(String link, String text, @NotNull String type, String subText, CtaMetaInfo meta, String strikethroughText, AnyMessage ctaInfo, String disabledText, ToolTipInfoEntity tooltip, AnalyticsData analytics, String creativeId, Dimension height) {
        type.getClass();
        return new CTA(link, text, type, subText, meta, strikethroughText, ctaInfo, disabledText, tooltip, analytics, creativeId, height);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CTA)) {
            return false;
        }
        CTA cta = (CTA) other;
        return Intrinsics.e(this.link, cta.link) && Intrinsics.e(this.text, cta.text) && Intrinsics.e(this.type, cta.type) && Intrinsics.e(this.subText, cta.subText) && Intrinsics.e(this.meta, cta.meta) && Intrinsics.e(this.strikethroughText, cta.strikethroughText) && Intrinsics.e(this.ctaInfo, cta.ctaInfo) && Intrinsics.e(this.disabledText, cta.disabledText) && Intrinsics.e(this.tooltip, cta.tooltip) && Intrinsics.e(this.analytics, cta.analytics) && Intrinsics.e(this.creativeId, cta.creativeId) && Intrinsics.e(this.height, cta.height);
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final AnyMessage getCtaInfo() {
        return this.ctaInfo;
    }

    public final String getDisabledText() {
        return this.disabledText;
    }

    public final Dimension getHeight() {
        return this.height;
    }

    public final String getLink() {
        return this.link;
    }

    public final CtaMetaInfo getMeta() {
        return this.meta;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public final String getStrikethroughText() {
        return this.strikethroughText;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getText() {
        return this.text;
    }

    public final ToolTipInfoEntity getTooltip() {
        return this.tooltip;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.link;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iB = w.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.type);
        String str3 = this.subText;
        int iHashCode2 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        CtaMetaInfo ctaMetaInfo = this.meta;
        int iHashCode3 = (iHashCode2 + (ctaMetaInfo == null ? 0 : ctaMetaInfo.hashCode())) * 31;
        String str4 = this.strikethroughText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        AnyMessage anyMessage = this.ctaInfo;
        int iHashCode5 = (iHashCode4 + (anyMessage == null ? 0 : anyMessage.hashCode())) * 31;
        String str5 = this.disabledText;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ToolTipInfoEntity toolTipInfoEntity = this.tooltip;
        int iHashCode7 = (iHashCode6 + (toolTipInfoEntity == null ? 0 : toolTipInfoEntity.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode8 = (iHashCode7 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str6 = this.creativeId;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Dimension dimension = this.height;
        return iHashCode9 + (dimension != null ? dimension.hashCode() : 0);
    }

    public final void setOnClick(Function0<Unit> function0) {
        this.onClick = function0;
    }

    @NotNull
    public String toString() {
        String str = this.link;
        String str2 = this.text;
        String str3 = this.type;
        String str4 = this.subText;
        CtaMetaInfo ctaMetaInfo = this.meta;
        String str5 = this.strikethroughText;
        AnyMessage anyMessage = this.ctaInfo;
        String str6 = this.disabledText;
        ToolTipInfoEntity toolTipInfoEntity = this.tooltip;
        AnalyticsData analyticsData = this.analytics;
        String str7 = this.creativeId;
        Dimension dimension = this.height;
        StringBuilder sbW = w.w("CTA(link=", str, ", text=", str2, ", type=");
        a.z(sbW, str3, ", subText=", str4, ", meta=");
        sbW.append(ctaMetaInfo);
        sbW.append(", strikethroughText=");
        sbW.append(str5);
        sbW.append(", ctaInfo=");
        sbW.append(anyMessage);
        sbW.append(", disabledText=");
        sbW.append(str6);
        sbW.append(", tooltip=");
        sbW.append(toolTipInfoEntity);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", creativeId=");
        sbW.append(str7);
        sbW.append(", height=");
        sbW.append(dimension);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.link);
        dest.writeString(this.text);
        dest.writeString(this.type);
        dest.writeString(this.subText);
        CtaMetaInfo ctaMetaInfo = this.meta;
        if (ctaMetaInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            ctaMetaInfo.writeToParcel(dest, flags);
        }
        dest.writeString(this.strikethroughText);
        dest.writeSerializable(this.ctaInfo);
        dest.writeString(this.disabledText);
        ToolTipInfoEntity toolTipInfoEntity = this.tooltip;
        if (toolTipInfoEntity == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            toolTipInfoEntity.writeToParcel(dest, flags);
        }
        AnalyticsData analyticsData = this.analytics;
        if (analyticsData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            analyticsData.writeToParcel(dest, flags);
        }
        dest.writeString(this.creativeId);
        Dimension dimension = this.height;
        if (dimension == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dimension.writeToParcel(dest, flags);
        }
    }

    public CTA(String str, String str2, @NotNull String str3, String str4, CtaMetaInfo ctaMetaInfo, String str5, AnyMessage anyMessage, String str6, ToolTipInfoEntity toolTipInfoEntity, AnalyticsData analyticsData, String str7, Dimension dimension) {
        str3.getClass();
        this.link = str;
        this.text = str2;
        this.type = str3;
        this.subText = str4;
        this.meta = ctaMetaInfo;
        this.strikethroughText = str5;
        this.ctaInfo = anyMessage;
        this.disabledText = str6;
        this.tooltip = toolTipInfoEntity;
        this.analytics = analyticsData;
        this.creativeId = str7;
        this.height = dimension;
    }

    public CTA() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }
}
