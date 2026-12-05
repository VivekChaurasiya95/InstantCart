package com.payu.paymentparamhelper;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.internal.e;
import com.payu.paymentparamhelper.siparams.SIParams;
import com.payu.paymentparamhelper.threeDS2Params.SDKInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class PaymentParams implements Parcelable {
    public static final Parcelable.Creator<PaymentParams> CREATOR = new e(2);
    public String A;
    public String A0;
    public int A1;
    public String B;
    public String C;
    public String C0;
    public String C1;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;
    public String J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String O;
    public int P;
    public int Q;
    public String R;
    public String S;
    public String T;
    public String T1;
    public String U;
    public String U1;
    public String V;
    public String V1;
    public String W;
    public String W1;
    public String X;
    public String X1;
    public String Y;
    public String Y1;
    public int Z;
    public String Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25150a;
    public String a2;
    public String b;
    public String b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25151c;
    public TokenizedCardAdditionalParam c0;
    public String c1;
    public String c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25152d;
    public String d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25153e;
    public String e1;
    public String e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25154f;
    public String f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f25155g;
    public String g1;
    public SDKInfo g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f25156h;
    public String h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f25157i;
    public String i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f25158j;
    public String j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f25159k;
    public String k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f25160l;
    public boolean l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f25161m;
    public String m2;
    public String n;
    public String n2;
    public String o;
    public String o2;
    public String p;
    public String p0;
    public SIParams p1;
    public String p2;
    public String q;
    public String q2;
    public String r;
    public String r2;
    public String s;
    public String s2;
    public String t;
    public String t2;
    public String u;
    public ArrayList u2;
    public String v;
    public String v2;
    public String w;
    public String w2;
    public String x;
    public String x1;
    public String y;
    public String y1;
    public String z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f25150a);
        parcel.writeString(this.b);
        parcel.writeString(this.f25151c);
        parcel.writeString(this.f25152d);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        parcel.writeString(this.f25161m);
        parcel.writeString(this.f25153e);
        parcel.writeString(this.f25154f);
        parcel.writeString(this.f25155g);
        parcel.writeString(this.s);
        parcel.writeString(this.t);
        parcel.writeString(this.u);
        parcel.writeString(this.v);
        parcel.writeString(this.w);
        parcel.writeString(this.x);
        parcel.writeString(this.y);
        parcel.writeString(this.z);
        parcel.writeString(this.A);
        parcel.writeString(this.f25156h);
        parcel.writeString(this.f25157i);
        parcel.writeString(this.f25158j);
        parcel.writeString(this.f25159k);
        parcel.writeString(this.f25160l);
        parcel.writeString(this.B);
        parcel.writeString(this.C);
        parcel.writeString(this.D);
        parcel.writeString(this.E);
        parcel.writeString(this.F);
        parcel.writeString(this.G);
        parcel.writeString(this.H);
        parcel.writeString(this.I);
        parcel.writeString(this.J);
        parcel.writeString(this.K);
        parcel.writeString(this.L);
        parcel.writeString(this.M);
        parcel.writeString(this.N);
        parcel.writeString(this.O);
        parcel.writeString(this.q);
        parcel.writeString(this.r);
        parcel.writeInt(this.P);
        parcel.writeInt(this.Q);
        parcel.writeString(this.R);
        parcel.writeString(this.S);
        parcel.writeString(this.T);
        parcel.writeString(this.U);
        parcel.writeString(this.V);
        parcel.writeString(this.W);
        parcel.writeString(this.X);
        parcel.writeString(this.Y);
        parcel.writeString(this.p0);
        parcel.writeString(this.A0);
        parcel.writeString(this.C0);
        parcel.writeString(this.c1);
        parcel.writeString(this.V1);
        parcel.writeString(this.e1);
        parcel.writeString(this.g1);
        parcel.writeParcelable(this.p1, i2);
        parcel.writeString(this.x1);
        parcel.writeInt(this.Z);
        parcel.writeParcelable(this.c0, i2);
        parcel.writeString(this.y1);
        parcel.writeInt(this.A1);
        parcel.writeString(this.C1);
        parcel.writeString(this.T1);
        parcel.writeString(this.U1);
        parcel.writeString(this.W1);
        parcel.writeString(this.X1);
        parcel.writeString(this.Y1);
        parcel.writeParcelable(this.g2, i2);
        parcel.writeString(this.h2);
        parcel.writeString(this.i2);
        parcel.writeString(this.j2);
        parcel.writeString(this.k2);
        parcel.writeString(this.Z1);
        parcel.writeString(this.a2);
        parcel.writeString(this.b2);
        parcel.writeString(this.c2);
        parcel.writeInt(this.l2 ? 1 : 0);
        parcel.writeString(this.m2);
        parcel.writeString(this.d2);
        parcel.writeString(this.n2);
        parcel.writeString(this.e2);
        parcel.writeString(this.f2);
        parcel.writeString(this.o2);
        parcel.writeString(this.p2);
        parcel.writeString(this.q2);
        parcel.writeString(this.r2);
        parcel.writeString(this.s2);
        parcel.writeString(this.t2);
        ArrayList arrayList = this.u2;
        if (arrayList != null) {
            parcel.writeStringList(arrayList);
        }
        parcel.writeString(this.v2);
        parcel.writeString(this.w2);
    }
}
