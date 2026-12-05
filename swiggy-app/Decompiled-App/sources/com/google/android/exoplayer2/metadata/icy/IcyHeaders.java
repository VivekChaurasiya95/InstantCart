package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.internal.k;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.c;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.y0;
import com.google.android.gms.maps.model.j;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new j(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17973a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17977f;

    public IcyHeaders(Parcel parcel) {
        this.f17973a = parcel.readInt();
        this.b = parcel.readString();
        this.f17974c = parcel.readString();
        this.f17975d = parcel.readString();
        int i2 = x.f19759a;
        this.f17976e = parcel.readInt() != 0;
        this.f17977f = parcel.readInt();
    }

    public static IcyHeaders a(Map map) {
        boolean z;
        int i2;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i3;
        List list = (List) map.get("icy-br");
        boolean z2 = true;
        int i4 = -1;
        if (list != null) {
            String str4 = (String) list.get(0);
            try {
                i3 = Integer.parseInt(str4) * 1000;
                if (i3 > 0) {
                    z = true;
                } else {
                    try {
                        String strValueOf = String.valueOf(str4);
                        LogInstrumentation.w("IcyHeaders", strValueOf.length() != 0 ? "Invalid bitrate: ".concat(strValueOf) : new String("Invalid bitrate: "));
                        z = false;
                        i3 = -1;
                    } catch (NumberFormatException unused) {
                        String strValueOf2 = String.valueOf(str4);
                        LogInstrumentation.w("IcyHeaders", strValueOf2.length() != 0 ? "Invalid bitrate header: ".concat(strValueOf2) : new String("Invalid bitrate header: "));
                        z = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i3 = -1;
            }
            i2 = i3;
        } else {
            z = false;
            i2 = -1;
        }
        List list2 = (List) map.get("icy-genre");
        if (list2 != null) {
            str = (String) list2.get(0);
            z = true;
        } else {
            str = null;
        }
        List list3 = (List) map.get("icy-name");
        if (list3 != null) {
            str2 = (String) list3.get(0);
            z = true;
        } else {
            str2 = null;
        }
        List list4 = (List) map.get("icy-url");
        if (list4 != null) {
            str3 = (String) list4.get(0);
            z = true;
        } else {
            str3 = null;
        }
        List list5 = (List) map.get("icy-pub");
        if (list5 != null) {
            zEquals = ((String) list5.get(0)).equals("1");
            z = true;
        } else {
            zEquals = false;
        }
        List list6 = (List) map.get("icy-metaint");
        if (list6 != null) {
            String str5 = (String) list6.get(0);
            try {
                int i5 = Integer.parseInt(str5);
                if (i5 > 0) {
                    i4 = i5;
                } else {
                    try {
                        String strValueOf3 = String.valueOf(str5);
                        LogInstrumentation.w("IcyHeaders", strValueOf3.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf3) : new String("Invalid metadata interval: "));
                        z2 = z;
                    } catch (NumberFormatException unused3) {
                        i4 = i5;
                        String strValueOf4 = String.valueOf(str5);
                        LogInstrumentation.w("IcyHeaders", strValueOf4.length() != 0 ? "Invalid metadata interval: ".concat(strValueOf4) : new String("Invalid metadata interval: "));
                    }
                }
                z = z2;
            } catch (NumberFormatException unused4) {
            }
        }
        if (z) {
            return new IcyHeaders(i2, i4, str, str2, str3, zEquals);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && IcyHeaders.class == obj.getClass()) {
            IcyHeaders icyHeaders = (IcyHeaders) obj;
            if (this.f17973a == icyHeaders.f17973a && x.a(this.b, icyHeaders.b) && x.a(this.f17974c, icyHeaders.f17974c) && x.a(this.f17975d, icyHeaders.f17975d) && this.f17976e == icyHeaders.f17976e && this.f17977f == icyHeaders.f17977f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = (527 + this.f17973a) * 31;
        String str = this.b;
        int iHashCode = (i2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f17974c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f17975d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f17976e ? 1 : 0)) * 31) + this.f17977f;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public final void k0(y0 y0Var) {
        String str = this.f17974c;
        if (str != null) {
            y0Var.E = str;
        }
        String str2 = this.b;
        if (str2 != null) {
            y0Var.C = str2;
        }
    }

    public final String toString() {
        String str = this.f17974c;
        int iB = k.b(80, str);
        String str2 = this.b;
        StringBuilder sb = new StringBuilder(k.b(iB, str2));
        sb.append("IcyHeaders: name=\"");
        sb.append(str);
        sb.append("\", genre=\"");
        sb.append(str2);
        sb.append("\", bitrate=");
        sb.append(this.f17973a);
        sb.append(", metadataInterval=");
        sb.append(this.f17977f);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f17973a);
        parcel.writeString(this.b);
        parcel.writeString(this.f17974c);
        parcel.writeString(this.f17975d);
        int i3 = x.f19759a;
        parcel.writeInt(this.f17976e ? 1 : 0);
        parcel.writeInt(this.f17977f);
    }

    public IcyHeaders(int i2, int i3, String str, String str2, String str3, boolean z) {
        c.e(i3 == -1 || i3 > 0);
        this.f17973a = i2;
        this.b = str;
        this.f17974c = str2;
        this.f17975d = str3;
        this.f17976e = z;
        this.f17977f = i3;
    }
}
