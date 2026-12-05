package androidx.databinding;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f10111a;
    public u1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f10112c;

    public a0(z zVar, int i2, ReferenceQueue referenceQueue) {
        referenceQueue.getClass();
        this.f10112c = new d0(zVar, i2, this, referenceQueue);
    }

    @Override // androidx.databinding.s
    public final void a(LifecycleOwner lifecycleOwner) {
        WeakReference weakReference = this.f10111a;
        if ((weakReference != null ? (LifecycleOwner) weakReference.get() : null) == lifecycleOwner) {
            return;
        }
        u1 u1Var = this.b;
        if (u1Var != null) {
            u1Var.e(null);
        }
        if (lifecycleOwner == null) {
            this.f10111a = null;
            return;
        }
        this.f10111a = new WeakReference(lifecycleOwner);
        kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) this.f10112c.f10123c;
        if (gVar != null) {
            u1 u1Var2 = this.b;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            this.b = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new ViewDataBindingKtx$StateFlowListener$startCollection$1(lifecycleOwner, gVar, this, null), 3);
        }
    }

    @Override // androidx.databinding.s
    public final void b(Object obj) {
        u1 u1Var = this.b;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.b = null;
    }

    @Override // androidx.databinding.s
    public final void c(Object obj) {
        LifecycleOwner lifecycleOwner;
        kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) obj;
        WeakReference weakReference = this.f10111a;
        if (weakReference == null || (lifecycleOwner = (LifecycleOwner) weakReference.get()) == null || gVar == null) {
            return;
        }
        u1 u1Var = this.b;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.b = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new ViewDataBindingKtx$StateFlowListener$startCollection$1(lifecycleOwner, gVar, this, null), 3);
    }
}
