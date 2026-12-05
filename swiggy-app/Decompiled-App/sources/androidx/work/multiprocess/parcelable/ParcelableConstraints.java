package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.contextmenu.internal.z;
import androidx.databinding.o;
import androidx.work.NetworkType;
import androidx.work.d;
import androidx.work.e;
import androidx.work.impl.utils.j;
import androidx.work.impl.utils.k;
import androidx.work.impl.utils.n;
import com.facebook.internal.x;
import com.google.gson.internal.c;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableConstraints implements Parcelable {
    public static final Parcelable.Creator<ParcelableConstraints> CREATOR = new o(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f12872a;

    public ParcelableConstraints(Parcel parcel) {
        NetworkType networkType;
        k kVar;
        NetworkType networkType2 = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkTypeG0 = x.g0(parcel.readInt());
        networkTypeG0.getClass();
        k kVar2 = new k(null);
        boolean z = parcel.readInt() == 1;
        boolean z2 = parcel.readInt() == 1;
        boolean z3 = parcel.readInt() == 1;
        boolean z4 = parcel.readInt() == 1;
        if (parcel.readInt() == 1) {
            for (d dVar : x.x(parcel.createByteArray())) {
                Uri uriA = dVar.a();
                boolean zB = dVar.b();
                uriA.getClass();
                linkedHashSet.add(new d(zB, uriA));
            }
        }
        long j2 = parcel.readLong();
        TimeUnit.MILLISECONDS.getClass();
        long j3 = parcel.readLong();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 28 || parcel.readInt() != 1) {
            networkType = networkTypeG0;
            kVar = kVar2;
        } else {
            NetworkRequest networkRequestO = z.o(parcel.createIntArray(), parcel.createIntArray());
            NetworkType networkType3 = NetworkType.NOT_REQUIRED;
            networkType3.getClass();
            if (i2 >= 28) {
                if (i2 >= 31 && j.a(networkRequestO) != null) {
                    c.t("NetworkRequests with NetworkSpecifiers set aren't supported.");
                    throw null;
                }
                kVar2 = new k(networkRequestO);
            }
            kVar = kVar2;
            networkType = networkType3;
        }
        this.f12872a = new e(kVar, networkType, z2, z4, z, z3, j3, j2, CollectionsKt.I0(linkedHashSet));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        e eVar = this.f12872a;
        parcel.writeInt(x.r0(eVar.f12378a));
        parcel.writeInt(eVar.f12381e ? 1 : 0);
        parcel.writeInt(eVar.f12379c ? 1 : 0);
        parcel.writeInt(eVar.f12382f ? 1 : 0);
        parcel.writeInt(eVar.f12380d ? 1 : 0);
        boolean zB = eVar.b();
        parcel.writeInt(zB ? 1 : 0);
        if (zB) {
            parcel.writeByteArray(x.E0(eVar.f12385i));
        }
        parcel.writeLong(eVar.f12384h);
        parcel.writeLong(eVar.f12383g);
        if (Build.VERSION.SDK_INT >= 28) {
            NetworkRequest networkRequestA = eVar.a();
            int i3 = networkRequestA != null ? 1 : 0;
            parcel.writeInt(i3);
            if (i3 != 0) {
                parcel.writeIntArray(n.e(networkRequestA));
                parcel.writeIntArray(n.f(networkRequestA));
            }
        }
    }

    public ParcelableConstraints(e eVar) {
        this.f12872a = eVar;
    }
}
