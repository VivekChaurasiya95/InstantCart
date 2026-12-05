package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/SkuData;", "Landroid/os/Parcelable;", "info", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/SkuInfoData;", "primaryCta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/SkuInfoData;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/SkuInfoData;", "getPrimaryCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SkuData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SkuData> CREATOR = new Creator();
    private final AnalyticsData analyticsData;
    private final SkuInfoData info;
    private final CTA primaryCta;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<SkuData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SkuData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new SkuData(parcel.readInt() == 0 ? null : SkuInfoData.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : CTA.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? AnalyticsData.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SkuData[] newArray(int i2) {
            return new SkuData[i2];
        }
    }

    public SkuData(SkuInfoData skuInfoData, CTA cta, AnalyticsData analyticsData) {
        this.info = skuInfoData;
        this.primaryCta = cta;
        this.analyticsData = analyticsData;
    }

    public static /* synthetic */ SkuData copy$default(SkuData skuData, SkuInfoData skuInfoData, CTA cta, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            skuInfoData = skuData.info;
        }
        if ((i2 & 2) != 0) {
            cta = skuData.primaryCta;
        }
        if ((i2 & 4) != 0) {
            analyticsData = skuData.analyticsData;
        }
        return skuData.copy(skuInfoData, cta, analyticsData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SkuInfoData getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    public final SkuData copy(SkuInfoData info, CTA primaryCta, AnalyticsData analyticsData) {
        return new SkuData(info, primaryCta, analyticsData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkuData)) {
            return false;
        }
        SkuData skuData = (SkuData) other;
        return Intrinsics.e(this.info, skuData.info) && Intrinsics.e(this.primaryCta, skuData.primaryCta) && Intrinsics.e(this.analyticsData, skuData.analyticsData);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final SkuInfoData getInfo() {
        return this.info;
    }

    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    public int hashCode() {
        SkuInfoData skuInfoData = this.info;
        int iHashCode = (skuInfoData == null ? 0 : skuInfoData.hashCode()) * 31;
        CTA cta = this.primaryCta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        SkuInfoData skuInfoData = this.info;
        CTA cta = this.primaryCta;
        AnalyticsData analyticsData = this.analyticsData;
        StringBuilder sb = new StringBuilder("SkuData(info=");
        sb.append(skuInfoData);
        sb.append(", primaryCta=");
        sb.append(cta);
        sb.append(", analyticsData=");
        return x0.m(sb, analyticsData, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        SkuInfoData skuInfoData = this.info;
        if (skuInfoData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            skuInfoData.writeToParcel(dest, flags);
        }
        CTA cta = this.primaryCta;
        if (cta == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cta.writeToParcel(dest, flags);
        }
        AnalyticsData analyticsData = this.analyticsData;
        if (analyticsData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            analyticsData.writeToParcel(dest, flags);
        }
    }
}
