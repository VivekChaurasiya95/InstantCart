package androidx.work.multiprocess.parcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.f;
import androidx.databinding.r;
import androidx.work.WorkInfo$State;
import com.facebook.internal.x;
import com.google.gson.internal.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.UUID;
import kotlin.collections.f0;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableWorkQuery implements Parcelable {
    public static final Parcelable.Creator<ParcelableWorkQuery> CREATOR = new r(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f12883a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    public ParcelableWorkQuery(Parcel parcel) {
        ?? arrayList = Collections.EMPTY_LIST;
        int i2 = parcel.readInt();
        if (i2 > 0) {
            arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 < i2; i3++) {
                arrayList.add(UUID.fromString(parcel.readString()));
            }
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
        ?? arrayList2 = Collections.EMPTY_LIST;
        int i4 = parcel.readInt();
        if (i4 > 0) {
            arrayList2 = new ArrayList(i4);
            for (int i5 = 0; i5 < i4; i5++) {
                arrayList2.add(x.i0(parcel.readInt()));
            }
        }
        ArrayList arrayListS = androidx.activity.a.s(arrayList);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        f0.u((Iterable) arrayList, arrayListS);
        arrayListCreateStringArrayList.getClass();
        f0.u(arrayListCreateStringArrayList, arrayList3);
        arrayListCreateStringArrayList2.getClass();
        f0.u(arrayListCreateStringArrayList2, arrayList4);
        arrayList2.getClass();
        f0.u((Iterable) arrayList2, arrayList5);
        if (arrayListS.isEmpty() && arrayList3.isEmpty() && arrayList4.isEmpty() && arrayList5.isEmpty()) {
            c.t("Must specify ids, uniqueNames, tags or states when building a WorkQuery");
            throw null;
        }
        this.f12883a = new f(arrayListS, arrayList3, arrayList4, arrayList5);
    }

    public final f a() {
        return this.f12883a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        f fVar = this.f12883a;
        ArrayList arrayList = (ArrayList) fVar.f370d;
        parcel.writeInt(arrayList.size());
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                parcel.writeString(((UUID) it.next()).toString());
            }
        }
        parcel.writeStringList((ArrayList) fVar.b);
        parcel.writeStringList((ArrayList) fVar.f369c);
        ArrayList arrayList2 = (ArrayList) fVar.f371e;
        parcel.writeInt(arrayList2.size());
        if (arrayList2.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            parcel.writeInt(x.H0((WorkInfo$State) it2.next()));
        }
    }
}
