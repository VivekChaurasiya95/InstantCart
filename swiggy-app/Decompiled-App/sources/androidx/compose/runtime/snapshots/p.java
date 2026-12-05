package androidx.compose.runtime.snapshots;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Parcelable.ClassLoaderCreator {
    public static SnapshotStateList a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = p.class.getClassLoader();
        }
        int i2 = parcel.readInt();
        androidx.activity.compose.i iVar = new androidx.activity.compose.i(27, parcel, classLoader);
        if (i2 == 0) {
            return new SnapshotStateList();
        }
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.g gVarD = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.j.b.d();
        for (int i3 = 0; i3 < i2; i3++) {
            gVarD.add(iVar.invoke(Integer.valueOf(i3)));
        }
        return new SnapshotStateList(gVarD.a());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new SnapshotStateList[i2];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }
}
