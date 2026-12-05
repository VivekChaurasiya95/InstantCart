package in.swiggy.android.tejas.feature.home.model.pageconfig;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/pageconfig/PopUpPeriodicFrequencyCap;", "Landroid/os/Parcelable;", "", "txCount", "I", "b", "()I", "dyCount", "a", "", "endTimeStamp", "Ljava/lang/String;", "getEndTimeStamp", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PopUpPeriodicFrequencyCap implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PopUpPeriodicFrequencyCap> CREATOR = new a();
    private final int dyCount;

    @NotNull
    private final String endTimeStamp;
    private final int txCount;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PopUpPeriodicFrequencyCap(parcel.readInt(), parcel.readInt(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new PopUpPeriodicFrequencyCap[i2];
        }
    }

    public PopUpPeriodicFrequencyCap(int i2, int i3, String str) {
        str.getClass();
        this.txCount = i2;
        this.dyCount = i3;
        this.endTimeStamp = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getDyCount() {
        return this.dyCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getTxCount() {
        return this.txCount;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopUpPeriodicFrequencyCap)) {
            return false;
        }
        PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap = (PopUpPeriodicFrequencyCap) obj;
        return this.txCount == popUpPeriodicFrequencyCap.txCount && this.dyCount == popUpPeriodicFrequencyCap.dyCount && Intrinsics.e(this.endTimeStamp, popUpPeriodicFrequencyCap.endTimeStamp);
    }

    public final int hashCode() {
        return this.endTimeStamp.hashCode() + androidx.camera.camera2.internal.l.b(this.dyCount, Integer.hashCode(this.txCount) * 31, 31);
    }

    public final String toString() {
        int i2 = this.txCount;
        int i3 = this.dyCount;
        return androidx.camera.camera2.internal.l.v(w.u("PopUpPeriodicFrequencyCap(txCount=", ", dyCount=", i2, i3, ", endTimeStamp="), this.endTimeStamp, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.txCount);
        parcel.writeInt(this.dyCount);
        parcel.writeString(this.endTimeStamp);
    }
}
