package androidx.compose.runtime;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/runtime/ParcelableSnapshotMutableState;", "T", "Landroidx/compose/runtime/w2;", "Landroid/os/Parcelable;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"BanParcelableUsage"})
final class ParcelableSnapshotMutableState<T> extends w2 implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ParcelableSnapshotMutableState<Object>> CREATOR = new o1();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int i3;
        parcel.writeValue(getValue());
        w0 w0Var = w0.f6820c;
        w0 w0Var2 = this.b;
        if (Intrinsics.e(w0Var2, w0Var)) {
            i3 = 0;
        } else if (Intrinsics.e(w0Var2, w0.f6823f)) {
            i3 = 1;
        } else {
            if (!Intrinsics.e(w0Var2, w0.f6821d)) {
                defpackage.e.f("Only known types of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i3 = 2;
        }
        parcel.writeInt(i3);
    }
}
