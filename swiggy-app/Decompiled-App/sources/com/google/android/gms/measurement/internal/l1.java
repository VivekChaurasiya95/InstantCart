package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final class l1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21515a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f21516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f21517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f21518e;

    public /* synthetic */ l1(h1 h1Var, String str, String str2, String str3, int i2) {
        this.f21515a = i2;
        this.b = str;
        this.f21516c = str2;
        this.f21517d = str3;
        this.f21518e = h1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f21515a;
        String str = this.f21517d;
        String str2 = this.f21516c;
        String str3 = this.b;
        h1 h1Var = this.f21518e;
        switch (i2) {
            case 0:
                u3 u3Var = h1Var.f21450a;
                u3Var.X();
                i iVar = u3Var.f21660c;
                u3.p(iVar);
                return iVar.l0(str3, str2, str);
            case 1:
                u3 u3Var2 = h1Var.f21450a;
                u3Var2.X();
                i iVar2 = u3Var2.f21660c;
                u3.p(iVar2);
                return iVar2.N(str3, str2, str);
            case 2:
                u3 u3Var3 = h1Var.f21450a;
                u3Var3.X();
                i iVar3 = u3Var3.f21660c;
                u3.p(iVar3);
                return iVar3.l0(str3, str2, str);
            default:
                u3 u3Var4 = h1Var.f21450a;
                u3Var4.X();
                i iVar4 = u3Var4.f21660c;
                u3.p(iVar4);
                return iVar4.N(str3, str2, str);
        }
    }
}
