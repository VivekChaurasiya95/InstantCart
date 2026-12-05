package androidx.versionedparcelable;

import android.os.Parcel;
import android.util.SparseIntArray;
import androidx.camera.camera2.internal.l;
import androidx.collection.g;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f12222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f12223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f12226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12229k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new g(0), new g(0), new g(0));
    }

    @Override // androidx.versionedparcelable.a
    public final b a() {
        Parcel parcel = this.f12223e;
        int iDataPosition = parcel.dataPosition();
        int i2 = this.f12228j;
        if (i2 == this.f12224f) {
            i2 = this.f12225g;
        }
        return new b(parcel, iDataPosition, i2, l.v(new StringBuilder(), this.f12226h, "  "), this.f12220a, this.b, this.f12221c);
    }

    @Override // androidx.versionedparcelable.a
    public final boolean e(int i2) {
        while (true) {
            int i3 = this.f12228j;
            int i4 = this.f12229k;
            if (i3 >= this.f12225g) {
                return i4 == i2;
            }
            if (i4 == i2) {
                return true;
            }
            if (String.valueOf(i4).compareTo(String.valueOf(i2)) > 0) {
                return false;
            }
            int i5 = this.f12228j;
            Parcel parcel = this.f12223e;
            parcel.setDataPosition(i5);
            int i6 = parcel.readInt();
            this.f12229k = parcel.readInt();
            this.f12228j += i6;
        }
    }

    @Override // androidx.versionedparcelable.a
    public final void i(int i2) {
        int i3 = this.f12227i;
        SparseIntArray sparseIntArray = this.f12222d;
        Parcel parcel = this.f12223e;
        if (i3 >= 0) {
            int i4 = sparseIntArray.get(i3);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i4);
            parcel.writeInt(iDataPosition - i4);
            parcel.setDataPosition(iDataPosition);
        }
        this.f12227i = i2;
        sparseIntArray.put(i2, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i2);
    }

    public b(Parcel parcel, int i2, int i3, String str, g gVar, g gVar2, g gVar3) {
        super(gVar, gVar2, gVar3);
        this.f12222d = new SparseIntArray();
        this.f12227i = -1;
        this.f12229k = -1;
        this.f12223e = parcel;
        this.f12224f = i2;
        this.f12225g = i3;
        this.f12228j = i2;
        this.f12226h = str;
    }
}
