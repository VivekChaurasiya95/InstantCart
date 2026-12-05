package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import androidx.work.impl.model.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableRuntimeExtras implements Parcelable {
    public static final Parcelable.Creator<ParcelableRuntimeExtras> CREATOR = new r(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f12878a;

    public ParcelableRuntimeExtras(Parcel parcel) {
        ArrayList arrayList;
        ClassLoader classLoader = getClass().getClassLoader();
        Network network = parcel.readInt() == 1 ? (Network) parcel.readParcelable(classLoader) : null;
        if (parcel.readInt() == 1) {
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            arrayList = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add((Uri) parcelable);
            }
        } else {
            arrayList = null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.readInt() == 1 ? parcel.createStringArrayList() : null;
        z zVar = new z((byte) 0, 9);
        this.f12878a = zVar;
        if (Build.VERSION.SDK_INT >= 28) {
            zVar.f12686d = network;
        }
        if (arrayList != null) {
            zVar.f12685c = arrayList;
        }
        if (arrayListCreateStringArrayList != null) {
            zVar.b = arrayListCreateStringArrayList;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        z zVar = this.f12878a;
        Network network = Build.VERSION.SDK_INT >= 28 ? (Network) zVar.f12686d : null;
        int i3 = 0;
        int i4 = network != null ? 1 : 0;
        parcel.writeInt(i4);
        if (i4 != 0) {
            parcel.writeParcelable(network, i2);
        }
        List list = (List) zVar.f12685c;
        List<String> list2 = (List) zVar.b;
        int i5 = (list == null || list.isEmpty()) ? 0 : 1;
        parcel.writeInt(i5);
        if (i5 != 0) {
            int size = list.size();
            Uri[] uriArr = new Uri[size];
            for (int i6 = 0; i6 < size; i6++) {
                uriArr[i6] = (Uri) list.get(i6);
            }
            parcel.writeParcelableArray(uriArr, i2);
        }
        if (list2 != null && !list2.isEmpty()) {
            i3 = 1;
        }
        parcel.writeInt(i3);
        if (i3 != 0) {
            parcel.writeStringList(list2);
        }
    }
}
