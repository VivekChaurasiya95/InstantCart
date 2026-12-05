package com.google.android.exoplayer2;

import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements g {
    public static final o0 G = new o0(new n0());
    public static final coil.request.f H = new coil.request.f(15);
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18079a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f18083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f18084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f18085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f18086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Metadata f18087j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f18088k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f18089l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f18090m;
    public final List n;
    public final DrmInitData o;
    public final long p;
    public final int q;
    public final int r;
    public final float s;
    public final int t;
    public final float u;
    public final byte[] v;
    public final int w;
    public final com.google.android.exoplayer2.video.b x;
    public final int y;
    public final int z;

    public o0(n0 n0Var) {
        this.f18079a = n0Var.f18058a;
        this.b = n0Var.b;
        this.f18080c = com.google.android.exoplayer2.util.x.E(n0Var.f18059c);
        this.f18081d = n0Var.f18060d;
        this.f18082e = n0Var.f18061e;
        int i2 = n0Var.f18062f;
        this.f18083f = i2;
        int i3 = n0Var.f18063g;
        this.f18084g = i3;
        this.f18085h = i3 != -1 ? i3 : i2;
        this.f18086i = n0Var.f18064h;
        this.f18087j = n0Var.f18065i;
        this.f18088k = n0Var.f18066j;
        this.f18089l = n0Var.f18067k;
        this.f18090m = n0Var.f18068l;
        List list = n0Var.f18069m;
        this.n = list == null ? Collections.EMPTY_LIST : list;
        DrmInitData drmInitData = n0Var.n;
        this.o = drmInitData;
        this.p = n0Var.o;
        this.q = n0Var.p;
        this.r = n0Var.q;
        this.s = n0Var.r;
        int i4 = n0Var.s;
        this.t = i4 == -1 ? 0 : i4;
        float f2 = n0Var.t;
        this.u = f2 == -1.0f ? 1.0f : f2;
        this.v = n0Var.u;
        this.w = n0Var.v;
        this.x = n0Var.w;
        this.y = n0Var.x;
        this.z = n0Var.y;
        this.A = n0Var.z;
        int i5 = n0Var.A;
        this.B = i5 == -1 ? 0 : i5;
        int i6 = n0Var.B;
        this.C = i6 != -1 ? i6 : 0;
        this.D = n0Var.C;
        int i7 = n0Var.D;
        if (i7 != 0 || drmInitData == null) {
            this.E = i7;
        } else {
            this.E = 1;
        }
    }

    public final n0 a() {
        n0 n0Var = new n0();
        n0Var.f18058a = this.f18079a;
        n0Var.b = this.b;
        n0Var.f18059c = this.f18080c;
        n0Var.f18060d = this.f18081d;
        n0Var.f18061e = this.f18082e;
        n0Var.f18062f = this.f18083f;
        n0Var.f18063g = this.f18084g;
        n0Var.f18064h = this.f18086i;
        n0Var.f18065i = this.f18087j;
        n0Var.f18066j = this.f18088k;
        n0Var.f18067k = this.f18089l;
        n0Var.f18068l = this.f18090m;
        n0Var.f18069m = this.n;
        n0Var.n = this.o;
        n0Var.o = this.p;
        n0Var.p = this.q;
        n0Var.q = this.r;
        n0Var.r = this.s;
        n0Var.s = this.t;
        n0Var.t = this.u;
        n0Var.u = this.v;
        n0Var.v = this.w;
        n0Var.w = this.x;
        n0Var.x = this.y;
        n0Var.y = this.z;
        n0Var.z = this.A;
        n0Var.A = this.B;
        n0Var.B = this.C;
        n0Var.C = this.D;
        n0Var.D = this.E;
        return n0Var;
    }

    public final boolean b(o0 o0Var) {
        List list = this.n;
        if (list.size() != o0Var.n.size()) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!Arrays.equals((byte[]) list.get(i2), (byte[]) o0Var.n.get(i2))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0052  */
    public final o0 c(o0 o0Var) {
        String str;
        String str2;
        int i2;
        int i3;
        if (this == o0Var) {
            return this;
        }
        int iH = com.google.android.exoplayer2.util.m.h(this.f18089l);
        String str3 = o0Var.f18079a;
        String str4 = o0Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        if ((iH != 3 && iH != 1) || (str = o0Var.f18080c) == null) {
            str = this.f18080c;
        }
        int i4 = this.f18083f;
        if (i4 == -1) {
            i4 = o0Var.f18083f;
        }
        int i5 = this.f18084g;
        if (i5 == -1) {
            i5 = o0Var.f18084g;
        }
        String str5 = this.f18086i;
        if (str5 == null) {
            String strP = com.google.android.exoplayer2.util.x.p(iH, o0Var.f18086i);
            if (com.google.android.exoplayer2.util.x.L(strP).length == 1) {
                str5 = strP;
            }
        }
        Metadata metadata = o0Var.f18087j;
        Metadata metadata2 = this.f18087j;
        if (metadata2 != null) {
            if (metadata == null) {
                metadata = metadata2;
            } else {
                Metadata.Entry[] entryArr = metadata.f17953a;
                if (entryArr.length == 0) {
                    metadata = metadata2;
                } else {
                    Metadata.Entry[] entryArr2 = metadata2.f17953a;
                    int i6 = com.google.android.exoplayer2.util.x.f19759a;
                    Object[] objArrCopyOf = Arrays.copyOf(entryArr2, entryArr2.length + entryArr.length);
                    System.arraycopy(entryArr, 0, objArrCopyOf, entryArr2.length, entryArr.length);
                    metadata = new Metadata((Metadata.Entry[]) objArrCopyOf);
                }
            }
        }
        float f2 = this.s;
        if (f2 == -1.0f && iH == 2) {
            f2 = o0Var.s;
        }
        int i7 = this.f18081d | o0Var.f18081d;
        int i8 = this.f18082e | o0Var.f18082e;
        DrmInitData drmInitData = o0Var.o;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            str2 = drmInitData.f17168c;
            DrmInitData.SchemeData[] schemeDataArr = drmInitData.f17167a;
            int length = schemeDataArr.length;
            int i9 = 0;
            while (i9 < length) {
                DrmInitData.SchemeData[] schemeDataArr2 = schemeDataArr;
                DrmInitData.SchemeData schemeData = schemeDataArr2[i9];
                int i10 = length;
                if (schemeData.f17172e != null) {
                    arrayList.add(schemeData);
                }
                i9++;
                schemeDataArr = schemeDataArr2;
                length = i10;
            }
        } else {
            str2 = null;
        }
        DrmInitData drmInitData2 = this.o;
        if (drmInitData2 != null) {
            if (str2 == null) {
                str2 = drmInitData2.f17168c;
            }
            int size = arrayList.size();
            DrmInitData.SchemeData[] schemeDataArr3 = drmInitData2.f17167a;
            int length2 = schemeDataArr3.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                DrmInitData.SchemeData schemeData2 = schemeDataArr3[i12];
                DrmInitData.SchemeData[] schemeDataArr4 = schemeDataArr3;
                if (schemeData2.f17172e != null) {
                    UUID uuid = schemeData2.b;
                    i3 = length2;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size) {
                            i2 = size;
                            arrayList.add(schemeData2);
                            break;
                        }
                        i2 = size;
                        if (((DrmInitData.SchemeData) arrayList.get(i13)).b.equals(uuid)) {
                            break;
                        }
                        i13++;
                        size = i2;
                    }
                } else {
                    i2 = size;
                    i3 = length2;
                }
                i11 = i12 + 1;
                schemeDataArr3 = schemeDataArr4;
                length2 = i3;
                size = i2;
            }
        }
        DrmInitData drmInitData3 = arrayList.isEmpty() ? null : new DrmInitData(str2, arrayList);
        n0 n0VarA = a();
        n0VarA.f18058a = str3;
        n0VarA.b = str4;
        n0VarA.f18059c = str;
        n0VarA.f18060d = i7;
        n0VarA.f18061e = i8;
        n0VarA.f18062f = i4;
        n0VarA.f18063g = i5;
        n0VarA.f18064h = str5;
        n0VarA.f18065i = metadata;
        n0VarA.n = drmInitData3;
        n0VarA.r = f2;
        return new o0(n0VarA);
    }

    public final boolean equals(Object obj) {
        int i2;
        if (this == obj) {
            return true;
        }
        if (obj != null && o0.class == obj.getClass()) {
            o0 o0Var = (o0) obj;
            int i3 = this.F;
            if ((i3 == 0 || (i2 = o0Var.F) == 0 || i3 == i2) && this.f18081d == o0Var.f18081d && this.f18082e == o0Var.f18082e && this.f18083f == o0Var.f18083f && this.f18084g == o0Var.f18084g && this.f18090m == o0Var.f18090m && this.p == o0Var.p && this.q == o0Var.q && this.r == o0Var.r && this.t == o0Var.t && this.w == o0Var.w && this.y == o0Var.y && this.z == o0Var.z && this.A == o0Var.A && this.B == o0Var.B && this.C == o0Var.C && this.D == o0Var.D && this.E == o0Var.E && Float.compare(this.s, o0Var.s) == 0 && Float.compare(this.u, o0Var.u) == 0 && com.google.android.exoplayer2.util.x.a(this.f18079a, o0Var.f18079a) && com.google.android.exoplayer2.util.x.a(this.b, o0Var.b) && com.google.android.exoplayer2.util.x.a(this.f18086i, o0Var.f18086i) && com.google.android.exoplayer2.util.x.a(this.f18088k, o0Var.f18088k) && com.google.android.exoplayer2.util.x.a(this.f18089l, o0Var.f18089l) && com.google.android.exoplayer2.util.x.a(this.f18080c, o0Var.f18080c) && Arrays.equals(this.v, o0Var.v) && com.google.android.exoplayer2.util.x.a(this.f18087j, o0Var.f18087j) && com.google.android.exoplayer2.util.x.a(this.x, o0Var.x) && com.google.android.exoplayer2.util.x.a(this.o, o0Var.o) && b(o0Var)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.F == 0) {
            String str = this.f18079a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f18080c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f18081d) * 31) + this.f18082e) * 31) + this.f18083f) * 31) + this.f18084g) * 31;
            String str4 = this.f18086i;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.f18087j;
            int iHashCode5 = (iHashCode4 + (metadata == null ? 0 : Arrays.hashCode(metadata.f17953a))) * 31;
            String str5 = this.f18088k;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f18089l;
            this.F = ((((((((((((((((Float.floatToIntBits(this.u) + ((((Float.floatToIntBits(this.s) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f18090m) * 31) + ((int) this.p)) * 31) + this.q) * 31) + this.r) * 31)) * 31) + this.t) * 31)) * 31) + this.w) * 31) + this.y) * 31) + this.z) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E;
        }
        return this.F;
    }

    public final String toString() {
        String str = this.f18079a;
        int iB = com.appsflyer.internal.k.b(PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, str);
        String str2 = this.b;
        int iB2 = com.appsflyer.internal.k.b(iB, str2);
        String str3 = this.f18088k;
        int iB3 = com.appsflyer.internal.k.b(iB2, str3);
        String str4 = this.f18089l;
        int iB4 = com.appsflyer.internal.k.b(iB3, str4);
        String str5 = this.f18086i;
        int iB5 = com.appsflyer.internal.k.b(iB4, str5);
        String str6 = this.f18080c;
        StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(iB5, str6));
        sb.append("Format(");
        sb.append(str);
        sb.append(", ");
        sb.append(str2);
        androidx.compose.ui.unit.a.z(sb, ", ", str3, ", ", str4);
        sb.append(", ");
        sb.append(str5);
        sb.append(", ");
        sb.append(this.f18085h);
        sb.append(", ");
        sb.append(str6);
        sb.append(", [");
        sb.append(this.q);
        sb.append(", ");
        sb.append(this.r);
        sb.append(", ");
        sb.append(this.s);
        androidx.compose.ui.unit.a.r(this.y, this.z, "], [", ", ", sb);
        sb.append("])");
        return sb.toString();
    }
}
