package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import androidx.work.g;
import androidx.work.m;
import androidx.work.n;
import androidx.work.o;
import androidx.work.p;
import com.facebook.appevents.h;
import com.google.android.gms.maps.model.j;
import defpackage.e;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableResult implements Parcelable {
    public static final Parcelable.Creator<ParcelableResult> CREATOR = new j(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f12877a;

    public ParcelableResult(Parcel parcel) {
        p mVar;
        int i2 = parcel.readInt();
        ParcelableData parcelableData = new ParcelableData(parcel);
        if (i2 == 1) {
            mVar = new n();
        } else {
            g gVar = parcelableData.f12873a;
            if (i2 == 2) {
                mVar = new o(gVar);
            } else {
                if (i2 != 3) {
                    e.f(l.i(i2, "Unknown result type "));
                    throw null;
                }
                mVar = new m(gVar);
            }
        }
        this.f12877a = mVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int i3;
        p pVar = this.f12877a;
        if (pVar instanceof n) {
            i3 = 1;
        } else if (pVar instanceof o) {
            i3 = 2;
        } else {
            if (!(pVar instanceof m)) {
                h.j(pVar, "Unknown Result ");
                return;
            }
            i3 = 3;
        }
        parcel.writeInt(i3);
        new ParcelableData(pVar.a()).writeToParcel(parcel, i2);
    }
}
