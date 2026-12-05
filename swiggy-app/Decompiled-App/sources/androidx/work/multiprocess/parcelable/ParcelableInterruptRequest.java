package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.j;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/work/multiprocess/parcelable/ParcelableInterruptRequest;", "Landroid/os/Parcelable;", "work-multiprocess_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"BanParcelableUsage"})
public final /* data */ class ParcelableInterruptRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ParcelableInterruptRequest> CREATOR = new j(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12875a;
    public final int b;

    public ParcelableInterruptRequest(String str, int i2) {
        str.getClass();
        this.f12875a = str;
        this.b = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParcelableInterruptRequest)) {
            return false;
        }
        ParcelableInterruptRequest parcelableInterruptRequest = (ParcelableInterruptRequest) obj;
        return Intrinsics.e(this.f12875a, parcelableInterruptRequest.f12875a) && this.b == parcelableInterruptRequest.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f12875a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParcelableInterruptRequest(id=");
        sb.append(this.f12875a);
        sb.append(", stopReason=");
        return w.o(sb, this.b, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f12875a);
        parcel.writeInt(this.b);
    }
}
