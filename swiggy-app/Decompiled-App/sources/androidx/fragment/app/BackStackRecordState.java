package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f10645a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f10646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f10647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f10649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f10652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f10653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence f10654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f10655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f10656m;
    public final boolean n;

    public BackStackRecordState(a aVar) {
        int size = aVar.f10770a.size();
        this.f10645a = new int[size * 6];
        if (!aVar.f10775g) {
            defpackage.e.f("Not on back stack");
            throw null;
        }
        this.b = new ArrayList(size);
        this.f10646c = new int[size];
        this.f10647d = new int[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            p1 p1Var = (p1) aVar.f10770a.get(i3);
            int i4 = i2 + 1;
            this.f10645a[i2] = p1Var.f10760a;
            ArrayList arrayList = this.b;
            Fragment fragment = p1Var.b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f10645a;
            iArr[i4] = p1Var.f10761c ? 1 : 0;
            iArr[i2 + 2] = p1Var.f10762d;
            iArr[i2 + 3] = p1Var.f10763e;
            int i5 = i2 + 5;
            iArr[i2 + 4] = p1Var.f10764f;
            i2 += 6;
            iArr[i5] = p1Var.f10765g;
            this.f10646c[i3] = p1Var.f10766h.ordinal();
            this.f10647d[i3] = p1Var.f10767i.ordinal();
        }
        this.f10648e = aVar.f10774f;
        this.f10649f = aVar.f10777i;
        this.f10650g = aVar.t;
        this.f10651h = aVar.f10778j;
        this.f10652i = aVar.f10779k;
        this.f10653j = aVar.f10780l;
        this.f10654k = aVar.f10781m;
        this.f10655l = aVar.n;
        this.f10656m = aVar.o;
        this.n = aVar.p;
    }

    public final void a(a aVar) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = this.f10645a;
            boolean z = true;
            if (i2 >= iArr.length) {
                aVar.f10774f = this.f10648e;
                aVar.f10777i = this.f10649f;
                aVar.f10775g = true;
                aVar.f10778j = this.f10651h;
                aVar.f10779k = this.f10652i;
                aVar.f10780l = this.f10653j;
                aVar.f10781m = this.f10654k;
                aVar.n = this.f10655l;
                aVar.o = this.f10656m;
                aVar.p = this.n;
                return;
            }
            p1 p1Var = new p1();
            int i4 = i2 + 1;
            p1Var.f10760a = iArr[i2];
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v(FragmentManager.TAG, "Instantiate " + aVar + " op #" + i3 + " base fragment #" + iArr[i4]);
            }
            p1Var.f10766h = Lifecycle.State.values()[this.f10646c[i3]];
            p1Var.f10767i = Lifecycle.State.values()[this.f10647d[i3]];
            int i5 = i2 + 2;
            if (iArr[i4] == 0) {
                z = false;
            }
            p1Var.f10761c = z;
            int i6 = iArr[i5];
            p1Var.f10762d = i6;
            int i7 = iArr[i2 + 3];
            p1Var.f10763e = i7;
            int i8 = i2 + 5;
            int i9 = iArr[i2 + 4];
            p1Var.f10764f = i9;
            i2 += 6;
            int i10 = iArr[i8];
            p1Var.f10765g = i10;
            aVar.b = i6;
            aVar.f10771c = i7;
            aVar.f10772d = i9;
            aVar.f10773e = i10;
            aVar.b(p1Var);
            i3++;
        }
    }

    public final a b(FragmentManager fragmentManager) {
        a aVar = new a(fragmentManager);
        a(aVar);
        aVar.t = this.f10650g;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                aVar.o(1);
                return aVar;
            }
            String str = (String) arrayList.get(i2);
            if (str != null) {
                ((p1) aVar.f10770a.get(i2)).b = fragmentManager.findActiveFragment(str);
            }
            i2++;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeIntArray(this.f10645a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.f10646c);
        parcel.writeIntArray(this.f10647d);
        parcel.writeInt(this.f10648e);
        parcel.writeString(this.f10649f);
        parcel.writeInt(this.f10650g);
        parcel.writeInt(this.f10651h);
        TextUtils.writeToParcel(this.f10652i, parcel, 0);
        parcel.writeInt(this.f10653j);
        TextUtils.writeToParcel(this.f10654k, parcel, 0);
        parcel.writeStringList(this.f10655l);
        parcel.writeStringList(this.f10656m);
        parcel.writeInt(this.n ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.f10645a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.f10646c = parcel.createIntArray();
        this.f10647d = parcel.createIntArray();
        this.f10648e = parcel.readInt();
        this.f10649f = parcel.readString();
        this.f10650g = parcel.readInt();
        this.f10651h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f10652i = (CharSequence) creator.createFromParcel(parcel);
        this.f10653j = parcel.readInt();
        this.f10654k = (CharSequence) creator.createFromParcel(parcel);
        this.f10655l = parcel.createStringArrayList();
        this.f10656m = parcel.createStringArrayList();
        this.n = parcel.readInt() != 0;
    }
}
