package androidx.compose.runtime.snapshots;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout$SavedState;
import com.google.android.material.internal.ParcelableSparseArray;
import com.google.android.material.stateful.ExtendableSavedState;
import in.swiggy.android.commonsui.ui.view.VerticalViewPager$SavedState;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6787a;

    public /* synthetic */ w(int i2) {
        this.f6787a = i2;
    }

    public static SnapshotStateSet a(Parcel parcel, ClassLoader classLoader) {
        SnapshotStateSet snapshotStateSet = new SnapshotStateSet();
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b.f6504e;
        g0 g0Var = new g0(m.j().g(), bVar);
        if (m.b.j() != null) {
            g0Var.b = new g0(1L, bVar);
        }
        snapshotStateSet.f6692a = g0Var;
        if (classLoader == null) {
            classLoader = SnapshotStateSet.class.getClassLoader();
        }
        int i2 = parcel.readInt();
        for (int i3 = 0; i3 < i2; i3++) {
            snapshotStateSet.add(parcel.readValue(classLoader));
        }
        return snapshotStateSet;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f6787a) {
            case 0:
                return a(parcel, classLoader);
            case 1:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbsSavedState.b;
                }
                defpackage.e.f("superState must be null");
                return null;
            case 2:
                return new DrawerLayout$SavedState(parcel, classLoader);
            case 3:
                return new ParcelableSparseArray(parcel, classLoader);
            case 4:
                return new ExtendableSavedState(parcel, classLoader);
            default:
                return new VerticalViewPager$SavedState(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f6787a) {
            case 0:
                return new SnapshotStateSet[i2];
            case 1:
                return new AbsSavedState[i2];
            case 2:
                return new DrawerLayout$SavedState[i2];
            case 3:
                return new ParcelableSparseArray[i2];
            case 4:
                return new ExtendableSavedState[i2];
            default:
                return new VerticalViewPager$SavedState[i2];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f6787a) {
            case 0:
                return a(parcel, null);
            case 1:
                if (parcel.readParcelable(null) == null) {
                    return AbsSavedState.b;
                }
                defpackage.e.f("superState must be null");
                return null;
            case 2:
                return new DrawerLayout$SavedState(parcel, null);
            case 3:
                return new ParcelableSparseArray(parcel, null);
            case 4:
                return new ExtendableSavedState(parcel, null);
            default:
                return new VerticalViewPager$SavedState(parcel, null);
        }
    }
}
