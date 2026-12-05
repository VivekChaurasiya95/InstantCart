package in.swiggy.android.base;

import in.swiggy.android.mvvm.services.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends g {
    public a(j jVar) {
        jVar.getClass();
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public void P3() {
        this.z = true;
        io.reactivex.disposables.a aVar = this.v;
        if (aVar == null || aVar.b) {
            this.v = new io.reactivex.disposables.a();
        }
    }
}
