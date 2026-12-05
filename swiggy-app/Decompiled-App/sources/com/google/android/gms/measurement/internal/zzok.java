package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class zzok extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzok> CREATOR = new com.google.android.gms.identity.intents.model.a(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21752a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f21753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f21754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f21755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f21756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Double f21757g;

    public zzok(long j2, Object obj, String str, String str2) {
        com.google.android.gms.common.internal.c0.f(str);
        this.f21752a = 2;
        this.b = str;
        this.f21753c = j2;
        this.f21756f = str2;
        if (obj == null) {
            this.f21754d = null;
            this.f21757g = null;
            this.f21755e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f21754d = (Long) obj;
            this.f21757g = null;
            this.f21755e = null;
        } else if (obj instanceof String) {
            this.f21754d = null;
            this.f21757g = null;
            this.f21755e = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                com.google.gson.internal.c.t("User attribute given of un-supported type");
                throw null;
            }
            this.f21754d = null;
            this.f21757g = (Double) obj;
            this.f21755e = null;
        }
    }

    public final Object a() {
        Long l2 = this.f21754d;
        if (l2 != null) {
            return l2;
        }
        Double d2 = this.f21757g;
        if (d2 != null) {
            return d2;
        }
        String str = this.f21755e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21752a);
        com.facebook.internal.x.Y0(parcel, 2, this.b, false);
        com.facebook.internal.x.d1(parcel, 3, 8);
        parcel.writeLong(this.f21753c);
        com.facebook.internal.x.W0(parcel, 4, this.f21754d);
        com.facebook.internal.x.Y0(parcel, 6, this.f21755e, false);
        com.facebook.internal.x.Y0(parcel, 7, this.f21756f, false);
        com.facebook.internal.x.R0(parcel, 8, this.f21757g);
        com.facebook.internal.x.f1(iE1, parcel);
    }

    public zzok(int i2, String str, long j2, Long l2, Float f2, String str2, String str3, Double d2) {
        this.f21752a = i2;
        this.b = str;
        this.f21753c = j2;
        this.f21754d = l2;
        if (i2 == 1) {
            this.f21757g = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
        } else {
            this.f21757g = d2;
        }
        this.f21755e = str2;
        this.f21756f = str3;
    }

    public zzok(y3 y3Var) {
        this(y3Var.f21728d, y3Var.f21729e, y3Var.f21727c, y3Var.b);
    }
}
