package in.swiggy.android.tejas.commons.widgets.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J[\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016¨\u0006,"}, d2 = {"Lin/swiggy/android/tejas/commons/widgets/model/NudgeData;", "", FirebaseAnalytics.Param.CONTENT, "Lin/swiggy/android/tejas/commons/widgets/model/NudgeContent;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "nudgeId", "", "nudgeFrequency", "Lin/swiggy/android/tejas/commons/widgets/model/NudgeFrequency;", "autoHide", "Lin/swiggy/android/tejas/commons/widgets/model/AutoHide;", "secondaryCta", "<init>", "(Lin/swiggy/android/tejas/commons/widgets/model/NudgeContent;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;Lin/swiggy/android/tejas/commons/widgets/model/NudgeFrequency;Lin/swiggy/android/tejas/commons/widgets/model/AutoHide;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "getContent", "()Lin/swiggy/android/tejas/commons/widgets/model/NudgeContent;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getNudgeId", "()Ljava/lang/String;", "getNudgeFrequency", "()Lin/swiggy/android/tejas/commons/widgets/model/NudgeFrequency;", "getAutoHide", "()Lin/swiggy/android/tejas/commons/widgets/model/AutoHide;", "getSecondaryCta", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NudgeData {
    private final AnalyticsData analyticsData;
    private final AutoHide autoHide;
    private final NudgeContent content;
    private final CTA cta;
    private final NudgeFrequency nudgeFrequency;

    @NotNull
    private final String nudgeId;
    private final CTA secondaryCta;

    public NudgeData(NudgeContent nudgeContent, AnalyticsData analyticsData, CTA cta, @NotNull String str, NudgeFrequency nudgeFrequency, AutoHide autoHide, CTA cta2) {
        str.getClass();
        this.content = nudgeContent;
        this.analyticsData = analyticsData;
        this.cta = cta;
        this.nudgeId = str;
        this.nudgeFrequency = nudgeFrequency;
        this.autoHide = autoHide;
        this.secondaryCta = cta2;
    }

    public static /* synthetic */ NudgeData copy$default(NudgeData nudgeData, NudgeContent nudgeContent, AnalyticsData analyticsData, CTA cta, String str, NudgeFrequency nudgeFrequency, AutoHide autoHide, CTA cta2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            nudgeContent = nudgeData.content;
        }
        if ((i2 & 2) != 0) {
            analyticsData = nudgeData.analyticsData;
        }
        if ((i2 & 4) != 0) {
            cta = nudgeData.cta;
        }
        if ((i2 & 8) != 0) {
            str = nudgeData.nudgeId;
        }
        if ((i2 & 16) != 0) {
            nudgeFrequency = nudgeData.nudgeFrequency;
        }
        if ((i2 & 32) != 0) {
            autoHide = nudgeData.autoHide;
        }
        if ((i2 & 64) != 0) {
            cta2 = nudgeData.secondaryCta;
        }
        AutoHide autoHide2 = autoHide;
        CTA cta3 = cta2;
        NudgeFrequency nudgeFrequency2 = nudgeFrequency;
        CTA cta4 = cta;
        return nudgeData.copy(nudgeContent, analyticsData, cta4, str, nudgeFrequency2, autoHide2, cta3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NudgeContent getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNudgeId() {
        return this.nudgeId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final NudgeFrequency getNudgeFrequency() {
        return this.nudgeFrequency;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AutoHide getAutoHide() {
        return this.autoHide;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    @NotNull
    public final NudgeData copy(NudgeContent content, AnalyticsData analyticsData, CTA cta, @NotNull String nudgeId, NudgeFrequency nudgeFrequency, AutoHide autoHide, CTA secondaryCta) {
        nudgeId.getClass();
        return new NudgeData(content, analyticsData, cta, nudgeId, nudgeFrequency, autoHide, secondaryCta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NudgeData)) {
            return false;
        }
        NudgeData nudgeData = (NudgeData) other;
        return Intrinsics.e(this.content, nudgeData.content) && Intrinsics.e(this.analyticsData, nudgeData.analyticsData) && Intrinsics.e(this.cta, nudgeData.cta) && Intrinsics.e(this.nudgeId, nudgeData.nudgeId) && Intrinsics.e(this.nudgeFrequency, nudgeData.nudgeFrequency) && Intrinsics.e(this.autoHide, nudgeData.autoHide) && Intrinsics.e(this.secondaryCta, nudgeData.secondaryCta);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final AutoHide getAutoHide() {
        return this.autoHide;
    }

    public final NudgeContent getContent() {
        return this.content;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final NudgeFrequency getNudgeFrequency() {
        return this.nudgeFrequency;
    }

    @NotNull
    public final String getNudgeId() {
        return this.nudgeId;
    }

    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    public int hashCode() {
        NudgeContent nudgeContent = this.content;
        int iHashCode = (nudgeContent == null ? 0 : nudgeContent.hashCode()) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        CTA cta = this.cta;
        int iB = w.b((iHashCode2 + (cta == null ? 0 : cta.hashCode())) * 31, 31, this.nudgeId);
        NudgeFrequency nudgeFrequency = this.nudgeFrequency;
        int iHashCode3 = (iB + (nudgeFrequency == null ? 0 : nudgeFrequency.hashCode())) * 31;
        AutoHide autoHide = this.autoHide;
        int iHashCode4 = (iHashCode3 + (autoHide == null ? 0 : autoHide.hashCode())) * 31;
        CTA cta2 = this.secondaryCta;
        return iHashCode4 + (cta2 != null ? cta2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NudgeData(content=" + this.content + ", analyticsData=" + this.analyticsData + ", cta=" + this.cta + ", nudgeId=" + this.nudgeId + ", nudgeFrequency=" + this.nudgeFrequency + ", autoHide=" + this.autoHide + ", secondaryCta=" + this.secondaryCta + ")";
    }

    public /* synthetic */ NudgeData(NudgeContent nudgeContent, AnalyticsData analyticsData, CTA cta, String str, NudgeFrequency nudgeFrequency, AutoHide autoHide, CTA cta2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(nudgeContent, analyticsData, cta, str, (i2 & 16) != 0 ? null : nudgeFrequency, (i2 & 32) != 0 ? null : autoHide, (i2 & 64) != 0 ? null : cta2);
    }
}
