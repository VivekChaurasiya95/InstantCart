package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class WakeLockEvent extends StatsEvent {

    @NonNull
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new com.google.android.gms.common.moduleinstall.a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20878a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f20881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f20882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f20883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f20884h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f20885i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f20886j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f20887k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f20888l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f20889m;
    public final long n;
    public final boolean o;

    public WakeLockEvent(int i2, long j2, int i3, String str, int i4, ArrayList arrayList, String str2, long j3, int i5, String str3, String str4, float f2, long j4, String str5, boolean z) {
        this.f20878a = i2;
        this.b = j2;
        this.f20879c = i3;
        this.f20880d = str;
        this.f20881e = str3;
        this.f20882f = str5;
        this.f20883g = i4;
        this.f20884h = arrayList;
        this.f20885i = str2;
        this.f20886j = j3;
        this.f20887k = i5;
        this.f20888l = str4;
        this.f20889m = f2;
        this.n = j4;
        this.o = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20878a);
        x.d1(parcel, 2, 8);
        parcel.writeLong(this.b);
        x.Y0(parcel, 4, this.f20880d, false);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20883g);
        x.a1(parcel, 6, this.f20884h);
        x.d1(parcel, 8, 8);
        parcel.writeLong(this.f20886j);
        x.Y0(parcel, 10, this.f20881e, false);
        x.d1(parcel, 11, 4);
        parcel.writeInt(this.f20879c);
        x.Y0(parcel, 12, this.f20885i, false);
        x.Y0(parcel, 13, this.f20888l, false);
        x.d1(parcel, 14, 4);
        parcel.writeInt(this.f20887k);
        x.d1(parcel, 15, 4);
        parcel.writeFloat(this.f20889m);
        x.d1(parcel, 16, 8);
        parcel.writeLong(this.n);
        x.Y0(parcel, 17, this.f20882f, false);
        x.d1(parcel, 18, 4);
        parcel.writeInt(this.o ? 1 : 0);
        x.f1(iE1, parcel);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long zza() {
        return this.b;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int zzb() {
        return this.f20879c;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String zzc() {
        List list = this.f20884h;
        String strJoin = list == null ? "" : TextUtils.join(",", list);
        String str = this.f20880d;
        int length = String.valueOf(str).length();
        int i2 = this.f20883g;
        int length2 = String.valueOf(i2).length() + length + 2;
        int length3 = String.valueOf(strJoin).length();
        int i3 = this.f20887k;
        int length4 = String.valueOf(i3).length() + length2 + 1 + length3 + 1;
        String str2 = this.f20881e;
        if (str2 == null) {
            str2 = "";
        }
        int length5 = str2.length() + length4 + 1 + 1;
        String str3 = this.f20888l;
        if (str3 == null) {
            str3 = "";
        }
        int length6 = str3.length() + length5 + 1;
        float f2 = this.f20889m;
        int length7 = String.valueOf(f2).length() + length6 + 1;
        String str4 = this.f20882f;
        String str5 = str4 != null ? str4 : "";
        int length8 = str5.length() + length7 + 1;
        boolean z = this.o;
        StringBuilder sb = new StringBuilder(length8 + String.valueOf(z).length());
        sb.append("\t");
        sb.append(str);
        sb.append("\t");
        sb.append(i2);
        sb.append("\t");
        sb.append(strJoin);
        sb.append("\t");
        sb.append(i3);
        androidx.compose.ui.unit.a.z(sb, "\t", str2, "\t", str3);
        sb.append("\t");
        sb.append(f2);
        sb.append("\t");
        sb.append(str5);
        sb.append("\t");
        sb.append(z);
        return sb.toString();
    }
}
