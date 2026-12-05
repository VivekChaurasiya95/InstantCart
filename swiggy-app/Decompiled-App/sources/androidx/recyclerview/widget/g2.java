package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class g2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        StaggeredGridLayoutManager.SavedState savedState = new StaggeredGridLayoutManager.SavedState();
        savedState.f11363a = parcel.readInt();
        savedState.b = parcel.readInt();
        int i2 = parcel.readInt();
        savedState.f11364c = i2;
        if (i2 > 0) {
            int[] iArr = new int[i2];
            savedState.f11365d = iArr;
            parcel.readIntArray(iArr);
        }
        int i3 = parcel.readInt();
        savedState.f11366e = i3;
        if (i3 > 0) {
            int[] iArr2 = new int[i3];
            savedState.f11367f = iArr2;
            parcel.readIntArray(iArr2);
        }
        savedState.f11369h = parcel.readInt() == 1;
        savedState.f11370i = parcel.readInt() == 1;
        savedState.f11371j = parcel.readInt() == 1;
        savedState.f11368g = parcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new StaggeredGridLayoutManager.SavedState[i2];
    }
}
