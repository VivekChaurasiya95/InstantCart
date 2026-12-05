package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class o1 implements Parcelable.ClassLoaderCreator {
    public static ParcelableSnapshotMutableState a(Parcel parcel, ClassLoader classLoader) {
        w0 w0Var;
        if (classLoader == null) {
            classLoader = o1.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i2 = parcel.readInt();
        if (i2 == 0) {
            w0Var = w0.f6820c;
        } else if (i2 == 1) {
            w0Var = w0.f6823f;
        } else {
            if (i2 != 2) {
                defpackage.e.f(androidx.camera.camera2.internal.l.j(i2, "Unsupported MutableState policy ", " was restored"));
                return null;
            }
            w0Var = w0.f6821d;
        }
        return new ParcelableSnapshotMutableState(value, w0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new ParcelableSnapshotMutableState[i2];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }
}
