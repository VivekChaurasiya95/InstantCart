package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f20618a;
    public final Feature b;

    public /* synthetic */ d0(a aVar, Feature feature) {
        this.f20618a = aVar;
        this.b = feature;
    }

    public final /* synthetic */ a a() {
        return this.f20618a;
    }

    public final /* synthetic */ Feature b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return com.facebook.appevents.j.t(this.f20618a, d0Var.f20618a) && com.facebook.appevents.j.t(this.b, d0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20618a, this.b});
    }

    public final String toString() {
        in.swiggy.android.mndutils.m mVar = new in.swiggy.android.mndutils.m(this);
        mVar.l(this.f20618a, PayU3DS2Constants.KEY);
        mVar.l(this.b, "feature");
        return mVar.toString();
    }
}
