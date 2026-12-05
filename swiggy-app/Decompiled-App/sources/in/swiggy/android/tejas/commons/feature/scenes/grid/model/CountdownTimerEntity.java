package in.swiggy.android.tejas.commons.feature.scenes.grid.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u001fHÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006,"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/CountdownTimerEntity;", "Landroid/os/Parcelable;", "startTime", "", "countdownBoxStyle", "Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/CountDownTimerStyleEntity;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "itemSpacing", "", "containerStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "<init>", "(JLin/swiggy/android/tejas/commons/feature/scenes/grid/model/CountDownTimerStyleEntity;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;FLin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;)V", "getStartTime", "()J", "getCountdownBoxStyle", "()Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/CountDownTimerStyleEntity;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getItemSpacing", "()F", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CountdownTimerEntity implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CountdownTimerEntity> CREATOR = new Creator();
    private final AnalyticsData analytics;
    private final ContainerStyle containerStyle;
    private final CountDownTimerStyleEntity countdownBoxStyle;
    private final float itemSpacing;
    private final long startTime;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<CountdownTimerEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CountdownTimerEntity createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CountdownTimerEntity(parcel.readLong(), parcel.readInt() == 0 ? null : CountDownTimerStyleEntity.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AnalyticsData.CREATOR.createFromParcel(parcel), parcel.readFloat(), parcel.readInt() != 0 ? ContainerStyle.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CountdownTimerEntity[] newArray(int i2) {
            return new CountdownTimerEntity[i2];
        }
    }

    public /* synthetic */ CountdownTimerEntity(long j2, CountDownTimerStyleEntity countDownTimerStyleEntity, AnalyticsData analyticsData, float f2, ContainerStyle containerStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? null : countDownTimerStyleEntity, analyticsData, (i2 & 8) != 0 ? b.DEFAULT_ASPECT_RATIO : f2, (i2 & 16) != 0 ? null : containerStyle);
    }

    public static /* synthetic */ CountdownTimerEntity copy$default(CountdownTimerEntity countdownTimerEntity, long j2, CountDownTimerStyleEntity countDownTimerStyleEntity, AnalyticsData analyticsData, float f2, ContainerStyle containerStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = countdownTimerEntity.startTime;
        }
        long j3 = j2;
        if ((i2 & 2) != 0) {
            countDownTimerStyleEntity = countdownTimerEntity.countdownBoxStyle;
        }
        CountDownTimerStyleEntity countDownTimerStyleEntity2 = countDownTimerStyleEntity;
        if ((i2 & 4) != 0) {
            analyticsData = countdownTimerEntity.analytics;
        }
        AnalyticsData analyticsData2 = analyticsData;
        if ((i2 & 8) != 0) {
            f2 = countdownTimerEntity.itemSpacing;
        }
        float f3 = f2;
        if ((i2 & 16) != 0) {
            containerStyle = countdownTimerEntity.containerStyle;
        }
        return countdownTimerEntity.copy(j3, countDownTimerStyleEntity2, analyticsData2, f3, containerStyle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CountDownTimerStyleEntity getCountdownBoxStyle() {
        return this.countdownBoxStyle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getItemSpacing() {
        return this.itemSpacing;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ContainerStyle getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    public final CountdownTimerEntity copy(long startTime, CountDownTimerStyleEntity countdownBoxStyle, AnalyticsData analytics, float itemSpacing, ContainerStyle containerStyle) {
        return new CountdownTimerEntity(startTime, countdownBoxStyle, analytics, itemSpacing, containerStyle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CountdownTimerEntity)) {
            return false;
        }
        CountdownTimerEntity countdownTimerEntity = (CountdownTimerEntity) other;
        return this.startTime == countdownTimerEntity.startTime && Intrinsics.e(this.countdownBoxStyle, countdownTimerEntity.countdownBoxStyle) && Intrinsics.e(this.analytics, countdownTimerEntity.analytics) && Float.compare(this.itemSpacing, countdownTimerEntity.itemSpacing) == 0 && Intrinsics.e(this.containerStyle, countdownTimerEntity.containerStyle);
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final ContainerStyle getContainerStyle() {
        return this.containerStyle;
    }

    public final CountDownTimerStyleEntity getCountdownBoxStyle() {
        return this.countdownBoxStyle;
    }

    public final float getItemSpacing() {
        return this.itemSpacing;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.startTime) * 31;
        CountDownTimerStyleEntity countDownTimerStyleEntity = this.countdownBoxStyle;
        int iHashCode2 = (iHashCode + (countDownTimerStyleEntity == null ? 0 : countDownTimerStyleEntity.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iC = a1.c(this.itemSpacing, (iHashCode2 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31, 31);
        ContainerStyle containerStyle = this.containerStyle;
        return iC + (containerStyle != null ? containerStyle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CountdownTimerEntity(startTime=" + this.startTime + ", countdownBoxStyle=" + this.countdownBoxStyle + ", analytics=" + this.analytics + ", itemSpacing=" + this.itemSpacing + ", containerStyle=" + this.containerStyle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeLong(this.startTime);
        CountDownTimerStyleEntity countDownTimerStyleEntity = this.countdownBoxStyle;
        if (countDownTimerStyleEntity == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            countDownTimerStyleEntity.writeToParcel(dest, flags);
        }
        AnalyticsData analyticsData = this.analytics;
        if (analyticsData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            analyticsData.writeToParcel(dest, flags);
        }
        dest.writeFloat(this.itemSpacing);
        ContainerStyle containerStyle = this.containerStyle;
        if (containerStyle == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            containerStyle.writeToParcel(dest, flags);
        }
    }

    public CountdownTimerEntity(long j2, CountDownTimerStyleEntity countDownTimerStyleEntity, AnalyticsData analyticsData, float f2, ContainerStyle containerStyle) {
        this.startTime = j2;
        this.countdownBoxStyle = countDownTimerStyleEntity;
        this.analytics = analyticsData;
        this.itemSpacing = f2;
        this.containerStyle = containerStyle;
    }
}
