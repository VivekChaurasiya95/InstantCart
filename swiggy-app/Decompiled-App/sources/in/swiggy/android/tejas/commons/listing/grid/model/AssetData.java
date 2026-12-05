package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.activity.a;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JG\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/AssetData;", "", "imageUrl", "", ComposeSessionReplayConstants.CSS.WIDTH, "", ComposeSessionReplayConstants.CSS.HEIGHT, ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/AssetStyle;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Ljava/lang/String;IILin/swiggy/android/tejas/commons/listing/grid/model/AssetStyle;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getImageUrl", "()Ljava/lang/String;", "getWidth", "()I", "getHeight", "getStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/AssetStyle;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AssetData {
    private final AnalyticsData analyticsData;

    @NotNull
    private final CTA cta;
    private final int height;

    @NotNull
    private final String imageUrl;

    @NotNull
    private final AssetStyle style;
    private final int width;

    public AssetData(@NotNull String str, int i2, int i3, @NotNull AssetStyle assetStyle, @NotNull CTA cta, AnalyticsData analyticsData) {
        str.getClass();
        assetStyle.getClass();
        cta.getClass();
        this.imageUrl = str;
        this.width = i2;
        this.height = i3;
        this.style = assetStyle;
        this.cta = cta;
        this.analyticsData = analyticsData;
    }

    public static /* synthetic */ AssetData copy$default(AssetData assetData, String str, int i2, int i3, AssetStyle assetStyle, CTA cta, AnalyticsData analyticsData, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = assetData.imageUrl;
        }
        if ((i4 & 2) != 0) {
            i2 = assetData.width;
        }
        if ((i4 & 4) != 0) {
            i3 = assetData.height;
        }
        if ((i4 & 8) != 0) {
            assetStyle = assetData.style;
        }
        if ((i4 & 16) != 0) {
            cta = assetData.cta;
        }
        if ((i4 & 32) != 0) {
            analyticsData = assetData.analyticsData;
        }
        CTA cta2 = cta;
        AnalyticsData analyticsData2 = analyticsData;
        return assetData.copy(str, i2, i3, assetStyle, cta2, analyticsData2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AssetStyle getStyle() {
        return this.style;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final AssetData copy(@NotNull String imageUrl, int width, int height, @NotNull AssetStyle style, @NotNull CTA cta, AnalyticsData analyticsData) {
        imageUrl.getClass();
        style.getClass();
        cta.getClass();
        return new AssetData(imageUrl, width, height, style, cta, analyticsData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetData)) {
            return false;
        }
        AssetData assetData = (AssetData) other;
        return Intrinsics.e(this.imageUrl, assetData.imageUrl) && this.width == assetData.width && this.height == assetData.height && Intrinsics.e(this.style, assetData.style) && Intrinsics.e(this.cta, assetData.cta) && Intrinsics.e(this.analyticsData, assetData.analyticsData);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final CTA getCta() {
        return this.cta;
    }

    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final AssetStyle getStyle() {
        return this.style;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = (this.cta.hashCode() + ((this.style.hashCode() + l.b(this.height, l.b(this.width, this.imageUrl.hashCode() * 31, 31), 31)) * 31)) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.imageUrl;
        int i2 = this.width;
        int i3 = this.height;
        AssetStyle assetStyle = this.style;
        CTA cta = this.cta;
        AnalyticsData analyticsData = this.analyticsData;
        StringBuilder sbR = a.r(i2, "AssetData(imageUrl=", str, ", width=", ", height=");
        sbR.append(i3);
        sbR.append(", style=");
        sbR.append(assetStyle);
        sbR.append(", cta=");
        sbR.append(cta);
        sbR.append(", analyticsData=");
        sbR.append(analyticsData);
        sbR.append(")");
        return sbR.toString();
    }

    public /* synthetic */ AssetData(String str, int i2, int i3, AssetStyle assetStyle, CTA cta, AnalyticsData analyticsData, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, i3, assetStyle, cta, (i4 & 32) != 0 ? null : analyticsData);
    }
}
