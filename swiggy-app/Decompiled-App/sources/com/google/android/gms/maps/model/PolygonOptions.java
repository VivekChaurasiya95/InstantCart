package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class PolygonOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PolygonOptions> CREATOR = new j(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f21256a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f21257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f21260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f21263i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f21264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f21265k;

    public PolygonOptions() {
        this.f21257c = 10.0f;
        this.f21258d = -16777216;
        this.f21259e = 0;
        this.f21260f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f21261g = true;
        this.f21262h = false;
        this.f21263i = false;
        this.f21264j = 0;
        this.f21265k = null;
        this.f21256a = new ArrayList();
        this.b = new ArrayList();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 2, this.f21256a, false);
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            int iE2 = x.e1(3, parcel);
            parcel.writeList(arrayList);
            x.f1(iE2, parcel);
        }
        float f2 = this.f21257c;
        x.d1(parcel, 4, 4);
        parcel.writeFloat(f2);
        int i3 = this.f21258d;
        x.d1(parcel, 5, 4);
        parcel.writeInt(i3);
        int i4 = this.f21259e;
        x.d1(parcel, 6, 4);
        parcel.writeInt(i4);
        float f3 = this.f21260f;
        x.d1(parcel, 7, 4);
        parcel.writeFloat(f3);
        boolean z = this.f21261g;
        x.d1(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f21262h;
        x.d1(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.f21263i;
        x.d1(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        int i5 = this.f21264j;
        x.d1(parcel, 11, 4);
        parcel.writeInt(i5);
        x.c1(parcel, 12, this.f21265k, false);
        x.f1(iE1, parcel);
    }

    public PolygonOptions(ArrayList arrayList, ArrayList arrayList2, float f2, int i2, int i3, float f3, boolean z, boolean z2, boolean z3, int i4, ArrayList arrayList3) {
        this.f21256a = arrayList;
        this.b = arrayList2;
        this.f21257c = f2;
        this.f21258d = i2;
        this.f21259e = i3;
        this.f21260f = f3;
        this.f21261g = z;
        this.f21262h = z2;
        this.f21263i = z3;
        this.f21264j = i4;
        this.f21265k = arrayList3;
    }
}
