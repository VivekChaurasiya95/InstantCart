package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import androidx.work.WorkInfo$State;
import androidx.work.d0;
import androidx.work.e;
import androidx.work.g;
import com.facebook.internal.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableWorkInfo implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f12881a;
    public static final String[] b = new String[0];
    public static final Parcelable.Creator<ParcelableWorkInfo> CREATOR = new r(11);

    public ParcelableWorkInfo(Parcel parcel) {
        UUID uuidFromString = UUID.fromString(parcel.readString());
        WorkInfo$State workInfo$StateI0 = x.i0(parcel.readInt());
        ParcelableData parcelableData = new ParcelableData(parcel);
        HashSet hashSet = new HashSet(Arrays.asList(parcel.createStringArray()));
        ParcelableData parcelableData2 = new ParcelableData(parcel);
        int i2 = parcel.readInt();
        int i3 = parcel.readInt();
        uuidFromString.getClass();
        workInfo$StateI0.getClass();
        g gVar = parcelableData.f12873a;
        gVar.getClass();
        g gVar2 = parcelableData2.f12873a;
        gVar2.getClass();
        this.f12881a = new d0(uuidFromString, workInfo$StateI0, hashSet, gVar, gVar2, i2, i3, e.f12377j, 0L, null, Long.MAX_VALUE, -256);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        d0 d0Var = this.f12881a;
        parcel.writeString(d0Var.f12366a.toString());
        parcel.writeInt(x.H0(d0Var.b));
        new ParcelableData(d0Var.f12368d).writeToParcel(parcel, i2);
        parcel.writeStringArray((String[]) new ArrayList(d0Var.f12367c).toArray(b));
        new ParcelableData(d0Var.f12369e).writeToParcel(parcel, i2);
        parcel.writeInt(d0Var.f12370f);
        parcel.writeInt(d0Var.f12371g);
    }

    public ParcelableWorkInfo(d0 d0Var) {
        this.f12881a = d0Var;
    }
}
