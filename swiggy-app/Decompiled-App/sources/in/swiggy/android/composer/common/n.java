package in.swiggy.android.composer.common;

import androidx.compose.runtime.h1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public final class n extends androidx.databinding.m implements androidx.databinding.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37729a;
    public final Object b;

    public n(androidx.databinding.z zVar, int i2, ReferenceQueue referenceQueue) {
        this.f37729a = 2;
        this.b = new androidx.databinding.d0(zVar, i2, this, referenceQueue);
    }

    @Override // androidx.databinding.s
    public void b(Object obj) {
        ((androidx.databinding.n) obj).y3(this);
    }

    @Override // androidx.databinding.s
    public void c(Object obj) {
        ((androidx.databinding.n) obj).z(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        int i3 = this.f37729a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                nVar.getClass();
                ((h1) obj).setValue(((ObservableField) nVar).e());
                break;
            case 1:
                if (nVar != null) {
                    ((h1) obj).setValue(Boolean.valueOf(((ObservableBoolean) nVar).b));
                    break;
                }
                break;
            default:
                androidx.databinding.d0 d0Var = (androidx.databinding.d0) obj;
                androidx.databinding.z zVar = (androidx.databinding.z) d0Var.get();
                if (zVar == null) {
                    d0Var.a();
                }
                if (zVar != null && ((androidx.databinding.n) d0Var.f10123c) == nVar) {
                    zVar.o(d0Var.b, i2, nVar);
                }
                break;
        }
    }

    public /* synthetic */ n(int i2, h1 h1Var) {
        this.f37729a = i2;
        this.b = h1Var;
    }

    @Override // androidx.databinding.s
    public void a(LifecycleOwner lifecycleOwner) {
    }
}
