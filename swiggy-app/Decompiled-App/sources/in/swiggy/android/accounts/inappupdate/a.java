package in.swiggy.android.accounts.inappupdate;

import in.swiggy.android.accounts.components.ui.header.c;
import in.swiggy.android.base.h;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends h {
    public final in.swiggy.android.analytics_sdk.a A;
    public final in.swiggy.android.commons.utils.a B;
    public final coil3.disk.a C;
    public final c D;
    public final String v;
    public final String w;
    public final String x;
    public final in.swiggy.android.accounts.fragmentservices.interfaces.a y;
    public final boolean z;

    public a(String str, String str2, String str3, in.swiggy.android.accounts.fragmentservices.interfaces.a aVar, boolean z, in.swiggy.android.analytics_sdk.a aVar2, in.swiggy.android.commons.utils.a aVar3) {
        str.getClass();
        str2.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.v = str;
        this.w = str2;
        this.x = str3;
        this.y = aVar;
        this.z = z;
        this.A = aVar2;
        this.B = aVar3;
        this.C = new coil3.disk.a(this, 18);
        this.D = new c(this, 1);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
