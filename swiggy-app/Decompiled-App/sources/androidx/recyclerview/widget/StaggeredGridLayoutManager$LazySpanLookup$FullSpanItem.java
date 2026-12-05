package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
class StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem implements Parcelable {
    public static final Parcelable.Creator<StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> CREATOR = new e2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11360a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f11361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11362d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f11360a + ", mGapDir=" + this.b + ", mHasUnwantedGapAfter=" + this.f11362d + ", mGapPerSpan=" + Arrays.toString(this.f11361c) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f11360a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.f11362d ? 1 : 0);
        int[] iArr = this.f11361c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f11361c);
        }
    }
}
