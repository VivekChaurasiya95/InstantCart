package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.o;
import androidx.work.g0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableWorkRequests implements Parcelable {
    public static final Parcelable.Creator<ParcelableWorkRequests> CREATOR = new o(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f12885a;

    public ParcelableWorkRequests(Parcel parcel) {
        Parcelable[] parcelableArray = parcel.readParcelableArray(getClass().getClassLoader());
        this.f12885a = new ArrayList(parcelableArray.length);
        for (Parcelable parcelable : parcelableArray) {
            this.f12885a.add(((ParcelableWorkRequest) parcelable).f12884a);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        List list = this.f12885a;
        ParcelableWorkRequest[] parcelableWorkRequestArr = new ParcelableWorkRequest[list.size()];
        for (int i3 = 0; i3 < list.size(); i3++) {
            parcelableWorkRequestArr[i3] = new ParcelableWorkRequest((g0) list.get(i3));
        }
        parcel.writeParcelableArray(parcelableWorkRequestArr, i2);
    }

    public ParcelableWorkRequests(List list) {
        this.f12885a = list;
    }
}
