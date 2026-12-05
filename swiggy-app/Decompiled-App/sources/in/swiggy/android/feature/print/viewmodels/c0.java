package in.swiggy.android.feature.print.viewmodels;

import in.swiggy.android.dagger.f3;
import in.swiggy.android.dagger.v1;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49782a = 1;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f49783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f49784d;

    public c0(f3 f3Var, v1 v1Var, v1 v1Var2) {
        this.f49784d = f3Var;
        this.b = v1Var;
        this.f49783c = v1Var2;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f49782a;
        dagger.internal.e eVar = this.f49783c;
        dagger.internal.e eVar2 = this.f49784d;
        dagger.internal.e eVar3 = this.b;
        switch (i2) {
            case 0:
                b0 b0Var = (b0) obj;
                b0Var.f49770c = (in.swiggy.android.feature.print.d) ((f3) eVar2).get();
                b0Var.f49771d = (in.swiggy.android.commonsui.utils.dls.j) eVar3.get();
                b0Var.f49772e = (in.swiggy.android.commonsui.utils.dls.i) eVar.get();
                break;
            default:
                in.swiggy.android.mxn.instamart.a aVar = (in.swiggy.android.mxn.instamart.a) obj;
                aVar.getClass();
                aVar.b = (dagger.b) ((dagger.internal.c) eVar2).f27364a;
                break;
        }
    }

    public c0(dagger.internal.e eVar, dagger.internal.c cVar, dagger.internal.e eVar2) {
        this.b = eVar;
        this.f49784d = cVar;
        this.f49783c = eVar2;
    }
}
