package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class PolylineOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PolylineOptions> CREATOR = new com.google.android.gms.identity.intents.model.b(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f21266a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f21268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Cap f21272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Cap f21273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f21274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f21275k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f21276l;

    public PolylineOptions(ArrayList arrayList, float f2, int i2, float f3, boolean z, boolean z2, boolean z3, Cap cap, Cap cap2, int i3, ArrayList arrayList2, ArrayList arrayList3) {
        this.b = 10.0f;
        this.f21267c = -16777216;
        this.f21268d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f21269e = true;
        this.f21270f = false;
        this.f21271g = false;
        this.f21272h = new ButtCap();
        this.f21273i = new ButtCap();
        this.f21274j = 0;
        this.f21275k = null;
        this.f21276l = new ArrayList();
        this.f21266a = arrayList;
        this.b = f2;
        this.f21267c = i2;
        this.f21268d = f3;
        this.f21269e = z;
        this.f21270f = z2;
        this.f21271g = z3;
        if (cap != null) {
            this.f21272h = cap;
        }
        if (cap2 != null) {
            this.f21273i = cap2;
        }
        this.f21274j = i3;
        this.f21275k = arrayList2;
        if (arrayList3 != null) {
            this.f21276l = arrayList3;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 2, this.f21266a, false);
        float f2 = this.b;
        x.d1(parcel, 3, 4);
        parcel.writeFloat(f2);
        int i3 = this.f21267c;
        x.d1(parcel, 4, 4);
        parcel.writeInt(i3);
        float f3 = this.f21268d;
        x.d1(parcel, 5, 4);
        parcel.writeFloat(f3);
        boolean z = this.f21269e;
        x.d1(parcel, 6, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f21270f;
        x.d1(parcel, 7, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.f21271g;
        x.d1(parcel, 8, 4);
        parcel.writeInt(z3 ? 1 : 0);
        x.X0(parcel, 9, this.f21272h.a(), i2, false);
        x.X0(parcel, 10, this.f21273i.a(), i2, false);
        int i4 = this.f21274j;
        x.d1(parcel, 11, 4);
        parcel.writeInt(i4);
        x.c1(parcel, 12, this.f21275k, false);
        List<StyleSpan> list = this.f21276l;
        ArrayList arrayList = new ArrayList(list.size());
        for (StyleSpan styleSpan : list) {
            StrokeStyle strokeStyle = styleSpan.f21289a;
            float f4 = strokeStyle.f21285a;
            Pair pair = new Pair(Integer.valueOf(strokeStyle.b), Integer.valueOf(strokeStyle.f21286c));
            arrayList.add(new StyleSpan(new StrokeStyle(this.b, ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), this.f21269e, strokeStyle.f21288e), styleSpan.b));
        }
        x.c1(parcel, 13, arrayList, false);
        x.f1(iE1, parcel);
    }

    public PolylineOptions() {
        this.b = 10.0f;
        this.f21267c = -16777216;
        this.f21268d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f21269e = true;
        this.f21270f = false;
        this.f21271g = false;
        this.f21272h = new ButtCap();
        this.f21273i = new ButtCap();
        this.f21274j = 0;
        this.f21275k = null;
        this.f21276l = new ArrayList();
        this.f21266a = new ArrayList();
    }
}
