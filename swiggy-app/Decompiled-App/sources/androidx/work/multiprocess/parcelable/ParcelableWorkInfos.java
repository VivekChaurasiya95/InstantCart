package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.d0;
import com.google.android.gms.maps.model.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableWorkInfos implements Parcelable {
    public static final Parcelable.Creator<ParcelableWorkInfos> CREATOR = new j(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f12882a;

    public ParcelableWorkInfos(Parcel parcel) {
        Parcelable[] parcelableArray = parcel.readParcelableArray(getClass().getClassLoader());
        this.f12882a = new ArrayList(parcelableArray.length);
        for (Parcelable parcelable : parcelableArray) {
            this.f12882a.add(((ParcelableWorkInfo) parcelable).f12881a);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        List list = this.f12882a;
        ParcelableWorkInfo[] parcelableWorkInfoArr = new ParcelableWorkInfo[list.size()];
        for (int i3 = 0; i3 < list.size(); i3++) {
            parcelableWorkInfoArr[i3] = new ParcelableWorkInfo((d0) list.get(i3));
        }
        parcel.writeParcelableArray(parcelableWorkInfoArr, i2);
    }

    public ParcelableWorkInfos(List list) {
        this.f12882a = list;
    }
}
