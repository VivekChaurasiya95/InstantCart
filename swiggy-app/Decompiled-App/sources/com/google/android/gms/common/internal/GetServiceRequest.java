package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new androidx.databinding.o(16);
    public static final Scope[] o = new Scope[0];
    public static final Feature[] p = new Feature[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20725a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f20727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBinder f20728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Scope[] f20729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bundle f20730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Account f20731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Feature[] f20732i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Feature[] f20733j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f20734k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f20735l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f20736m;
    public final String n;

    public GetServiceRequest(int i2, int i3, int i4, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, Feature[] featureArr, Feature[] featureArr2, boolean z, int i5, boolean z2, String str2) {
        scopeArr = scopeArr == null ? o : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        Feature[] featureArr3 = p;
        featureArr = featureArr == null ? featureArr3 : featureArr;
        featureArr2 = featureArr2 == null ? featureArr3 : featureArr2;
        this.f20725a = i2;
        this.b = i3;
        this.f20726c = i4;
        if ("com.google.android.gms".equals(str)) {
            this.f20727d = "com.google.android.gms";
        } else {
            this.f20727d = str;
        }
        if (i2 < 2) {
            this.f20731h = iBinder != null ? a.k(a.d(iBinder)) : null;
        } else {
            this.f20728e = iBinder;
            this.f20731h = account;
        }
        this.f20729f = scopeArr;
        this.f20730g = bundle;
        this.f20732i = featureArr;
        this.f20733j = featureArr2;
        this.f20734k = z;
        this.f20735l = i5;
        this.f20736m = z2;
        this.n = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        androidx.databinding.o.a(this, parcel, i2);
    }
}
