package in.swiggy.android.commonsui.ui.base;

import androidx.databinding.m;
import androidx.databinding.n;
import androidx.databinding.t;
import in.swiggy.android.mvvm.aarch.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends b implements n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f32399e;

    public a() {
        f fVar = new f();
        this.f32399e = fVar;
        fVar.f57518a = this;
    }

    public final void U3(int i2) {
        f fVar = this.f32399e;
        synchronized (fVar) {
            t tVar = fVar.b;
            if (tVar == null) {
                return;
            }
            if (tVar != null) {
                tVar.c(i2, fVar.f57518a, null);
            }
        }
    }

    @Override // androidx.databinding.n
    public final void y3(m mVar) {
        f fVar = this.f32399e;
        fVar.getClass();
        mVar.getClass();
        synchronized (fVar) {
            if (fVar.a() == null) {
                return;
            }
            t tVarA = fVar.a();
            if (tVarA != null) {
                tVarA.f(mVar);
            }
        }
    }

    @Override // androidx.databinding.n
    public final void z(m mVar) {
        f fVar = this.f32399e;
        fVar.getClass();
        mVar.getClass();
        synchronized (fVar) {
            if (fVar.b == null) {
                fVar.b = new t();
            }
        }
        t tVar = fVar.b;
        if (tVar != null) {
            tVar.a(mVar);
        }
    }
}
