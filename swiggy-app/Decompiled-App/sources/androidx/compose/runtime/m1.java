package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class m1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        double d2 = parcel.readDouble();
        ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState = new ParcelableSnapshotMutableDoubleState();
        androidx.compose.runtime.snapshots.f fVarJ = androidx.compose.runtime.snapshots.m.j();
        n2 n2Var = new n2(fVarJ.g(), d2);
        if (!(fVarJ instanceof androidx.compose.runtime.snapshots.a)) {
            n2Var.b = new n2(1L, d2);
        }
        parcelableSnapshotMutableDoubleState.b = n2Var;
        return parcelableSnapshotMutableDoubleState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new ParcelableSnapshotMutableDoubleState[i2];
    }
}
