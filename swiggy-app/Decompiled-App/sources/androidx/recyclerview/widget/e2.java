package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class e2 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem();
        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f11360a = parcel.readInt();
        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.b = parcel.readInt();
        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f11362d = parcel.readInt() == 1;
        int i2 = parcel.readInt();
        if (i2 > 0) {
            int[] iArr = new int[i2];
            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f11361c = iArr;
            parcel.readIntArray(iArr);
        }
        return staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem[i2];
    }
}
