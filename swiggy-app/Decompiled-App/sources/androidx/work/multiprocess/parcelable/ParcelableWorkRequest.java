package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.o;
import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.e;
import androidx.work.g;
import androidx.work.g0;
import androidx.work.impl.model.s;
import com.facebook.internal.x;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableWorkRequest implements Parcelable {
    public static final Parcelable.Creator<ParcelableWorkRequest> CREATOR = new o(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f12884a;

    public ParcelableWorkRequest(Parcel parcel) {
        String string = parcel.readString();
        HashSet hashSet = new HashSet(parcel.createStringArrayList());
        String string2 = parcel.readString();
        string.getClass();
        string2.getClass();
        s sVar = new s(string, (WorkInfo$State) null, string2, (String) null, (g) null, (g) null, 0L, 0L, 0L, (e) null, 0, (BackoffPolicy) null, 0L, 0L, 0L, 0L, false, (OutOfQuotaPolicy) null, 0, 0L, 0, 0, (String) null, 16777210);
        sVar.f12656d = parcel.readString();
        sVar.b = x.i0(parcel.readInt());
        sVar.f12657e = new ParcelableData(parcel).f12873a;
        sVar.f12658f = new ParcelableData(parcel).f12873a;
        sVar.f12659g = parcel.readLong();
        sVar.f12660h = parcel.readLong();
        sVar.f12661i = parcel.readLong();
        sVar.f12663k = parcel.readInt();
        sVar.f12662j = ((ParcelableConstraints) parcel.readParcelable(getClass().getClassLoader())).f12872a;
        sVar.f12664l = x.f0(parcel.readInt());
        sVar.f12665m = parcel.readLong();
        sVar.o = parcel.readLong();
        sVar.p = parcel.readLong();
        sVar.q = parcel.readInt() == 1;
        sVar.r = x.h0(parcel.readInt());
        sVar.x = parcel.readString();
        this.f12884a = new androidx.work.impl.s(UUID.fromString(string), sVar, hashSet);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        g0 g0Var = this.f12884a;
        String string = g0Var.f12391a.toString();
        string.getClass();
        parcel.writeString(string);
        parcel.writeStringList(new ArrayList(g0Var.f12392c));
        s sVar = g0Var.b;
        parcel.writeString(sVar.f12655c);
        parcel.writeString(sVar.f12656d);
        parcel.writeInt(x.H0(sVar.b));
        new ParcelableData(sVar.f12657e).writeToParcel(parcel, i2);
        new ParcelableData(sVar.f12658f).writeToParcel(parcel, i2);
        parcel.writeLong(sVar.f12659g);
        parcel.writeLong(sVar.f12660h);
        parcel.writeLong(sVar.f12661i);
        parcel.writeInt(sVar.f12663k);
        parcel.writeParcelable(new ParcelableConstraints(sVar.f12662j), i2);
        parcel.writeInt(x.n(sVar.f12664l));
        parcel.writeLong(sVar.f12665m);
        parcel.writeLong(sVar.o);
        parcel.writeLong(sVar.p);
        parcel.writeInt(sVar.q ? 1 : 0);
        parcel.writeInt(x.s0(sVar.r));
        parcel.writeString(sVar.x);
    }

    public ParcelableWorkRequest(g0 g0Var) {
        this.f12884a = g0Var;
    }
}
