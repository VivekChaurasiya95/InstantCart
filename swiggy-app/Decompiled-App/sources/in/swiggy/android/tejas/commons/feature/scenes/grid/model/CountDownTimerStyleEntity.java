package in.swiggy.android.tejas.commons.feature.scenes.grid.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/CountDownTimerStyleEntity;", "Landroid/os/Parcelable;", "day", "Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/ContentBoxEntity;", "hour", "minute", "second", "<init>", "(Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/ContentBoxEntity;Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/ContentBoxEntity;Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/ContentBoxEntity;Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/ContentBoxEntity;)V", "getDay", "()Lin/swiggy/android/tejas/commons/feature/scenes/grid/model/ContentBoxEntity;", "getHour", "getMinute", "getSecond", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CountDownTimerStyleEntity implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CountDownTimerStyleEntity> CREATOR = new Creator();
    private final ContentBoxEntity day;
    private final ContentBoxEntity hour;
    private final ContentBoxEntity minute;
    private final ContentBoxEntity second;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<CountDownTimerStyleEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CountDownTimerStyleEntity createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CountDownTimerStyleEntity(parcel.readInt() == 0 ? null : ContentBoxEntity.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : ContentBoxEntity.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : ContentBoxEntity.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? ContentBoxEntity.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CountDownTimerStyleEntity[] newArray(int i2) {
            return new CountDownTimerStyleEntity[i2];
        }
    }

    public /* synthetic */ CountDownTimerStyleEntity(ContentBoxEntity contentBoxEntity, ContentBoxEntity contentBoxEntity2, ContentBoxEntity contentBoxEntity3, ContentBoxEntity contentBoxEntity4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : contentBoxEntity, (i2 & 2) != 0 ? null : contentBoxEntity2, (i2 & 4) != 0 ? null : contentBoxEntity3, (i2 & 8) != 0 ? null : contentBoxEntity4);
    }

    public static /* synthetic */ CountDownTimerStyleEntity copy$default(CountDownTimerStyleEntity countDownTimerStyleEntity, ContentBoxEntity contentBoxEntity, ContentBoxEntity contentBoxEntity2, ContentBoxEntity contentBoxEntity3, ContentBoxEntity contentBoxEntity4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            contentBoxEntity = countDownTimerStyleEntity.day;
        }
        if ((i2 & 2) != 0) {
            contentBoxEntity2 = countDownTimerStyleEntity.hour;
        }
        if ((i2 & 4) != 0) {
            contentBoxEntity3 = countDownTimerStyleEntity.minute;
        }
        if ((i2 & 8) != 0) {
            contentBoxEntity4 = countDownTimerStyleEntity.second;
        }
        return countDownTimerStyleEntity.copy(contentBoxEntity, contentBoxEntity2, contentBoxEntity3, contentBoxEntity4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContentBoxEntity getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentBoxEntity getHour() {
        return this.hour;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContentBoxEntity getMinute() {
        return this.minute;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContentBoxEntity getSecond() {
        return this.second;
    }

    @NotNull
    public final CountDownTimerStyleEntity copy(ContentBoxEntity day, ContentBoxEntity hour, ContentBoxEntity minute, ContentBoxEntity second) {
        return new CountDownTimerStyleEntity(day, hour, minute, second);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CountDownTimerStyleEntity)) {
            return false;
        }
        CountDownTimerStyleEntity countDownTimerStyleEntity = (CountDownTimerStyleEntity) other;
        return Intrinsics.e(this.day, countDownTimerStyleEntity.day) && Intrinsics.e(this.hour, countDownTimerStyleEntity.hour) && Intrinsics.e(this.minute, countDownTimerStyleEntity.minute) && Intrinsics.e(this.second, countDownTimerStyleEntity.second);
    }

    public final ContentBoxEntity getDay() {
        return this.day;
    }

    public final ContentBoxEntity getHour() {
        return this.hour;
    }

    public final ContentBoxEntity getMinute() {
        return this.minute;
    }

    public final ContentBoxEntity getSecond() {
        return this.second;
    }

    public int hashCode() {
        ContentBoxEntity contentBoxEntity = this.day;
        int iHashCode = (contentBoxEntity == null ? 0 : contentBoxEntity.hashCode()) * 31;
        ContentBoxEntity contentBoxEntity2 = this.hour;
        int iHashCode2 = (iHashCode + (contentBoxEntity2 == null ? 0 : contentBoxEntity2.hashCode())) * 31;
        ContentBoxEntity contentBoxEntity3 = this.minute;
        int iHashCode3 = (iHashCode2 + (contentBoxEntity3 == null ? 0 : contentBoxEntity3.hashCode())) * 31;
        ContentBoxEntity contentBoxEntity4 = this.second;
        return iHashCode3 + (contentBoxEntity4 != null ? contentBoxEntity4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CountDownTimerStyleEntity(day=" + this.day + ", hour=" + this.hour + ", minute=" + this.minute + ", second=" + this.second + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        ContentBoxEntity contentBoxEntity = this.day;
        if (contentBoxEntity == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            contentBoxEntity.writeToParcel(dest, flags);
        }
        ContentBoxEntity contentBoxEntity2 = this.hour;
        if (contentBoxEntity2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            contentBoxEntity2.writeToParcel(dest, flags);
        }
        ContentBoxEntity contentBoxEntity3 = this.minute;
        if (contentBoxEntity3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            contentBoxEntity3.writeToParcel(dest, flags);
        }
        ContentBoxEntity contentBoxEntity4 = this.second;
        if (contentBoxEntity4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            contentBoxEntity4.writeToParcel(dest, flags);
        }
    }

    public CountDownTimerStyleEntity(ContentBoxEntity contentBoxEntity, ContentBoxEntity contentBoxEntity2, ContentBoxEntity contentBoxEntity3, ContentBoxEntity contentBoxEntity4) {
        this.day = contentBoxEntity;
        this.hour = contentBoxEntity2;
        this.minute = contentBoxEntity3;
        this.second = contentBoxEntity4;
    }

    public CountDownTimerStyleEntity() {
        this(null, null, null, null, 15, null);
    }
}
