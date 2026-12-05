package in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.ranges.r;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/dynamicinfov2/ProgressBar;", "Landroid/os/Parcelable;", "currentCount", "", "totalCount", "<init>", "(FF)V", "getCurrentCount", "()F", "getTotalCount", "fraction", "getFraction", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ProgressBar implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ProgressBar> CREATOR = new Creator();
    private final float currentCount;
    private final float totalCount;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<ProgressBar> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProgressBar createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ProgressBar(parcel.readFloat(), parcel.readFloat());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProgressBar[] newArray(int i2) {
            return new ProgressBar[i2];
        }
    }

    public ProgressBar(float f2, float f3) {
        this.currentCount = f2;
        this.totalCount = f3;
    }

    public static /* synthetic */ ProgressBar copy$default(ProgressBar progressBar, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = progressBar.currentCount;
        }
        if ((i2 & 2) != 0) {
            f3 = progressBar.totalCount;
        }
        return progressBar.copy(f2, f3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getCurrentCount() {
        return this.currentCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTotalCount() {
        return this.totalCount;
    }

    @NotNull
    public final ProgressBar copy(float currentCount, float totalCount) {
        return new ProgressBar(currentCount, totalCount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgressBar)) {
            return false;
        }
        ProgressBar progressBar = (ProgressBar) other;
        return Float.compare(this.currentCount, progressBar.currentCount) == 0 && Float.compare(this.totalCount, progressBar.totalCount) == 0;
    }

    public final float getCurrentCount() {
        return this.currentCount;
    }

    public final float getFraction() {
        float f2 = this.totalCount;
        return f2 > b.DEFAULT_ASPECT_RATIO ? r.c(this.currentCount / f2, b.DEFAULT_ASPECT_RATIO, 1.0f) : b.DEFAULT_ASPECT_RATIO;
    }

    public final float getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        return Float.hashCode(this.totalCount) + (Float.hashCode(this.currentCount) * 31);
    }

    @NotNull
    public String toString() {
        return l.n("ProgressBar(currentCount=", this.currentCount, ", totalCount=", this.totalCount, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeFloat(this.currentCount);
        dest.writeFloat(this.totalCount);
    }
}
