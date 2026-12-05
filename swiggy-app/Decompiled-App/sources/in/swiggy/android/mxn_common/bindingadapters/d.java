package in.swiggy.android.mxn_common.bindingadapters;

import android.view.View;
import androidx.databinding.z;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w1;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends w1 implements LifecycleOwner, in.swiggy.android.mvvm.lifecycle.e {
    public final View u;
    public final z v;
    public final WeakReference w;
    public LifecycleRegistry x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View view, z zVar, RecyclerView recyclerView) {
        super(view);
        view.getClass();
        this.u = view;
        this.v = zVar;
        this.w = recyclerView != null ? new WeakReference(recyclerView) : null;
        this.x = new LifecycleRegistry(this);
    }

    public final z Q() {
        return this.v;
    }

    public final WeakReference R() {
        return this.w;
    }

    public final View S() {
        return this.u;
    }

    public final void T() {
        this.x.setCurrentState(Lifecycle.State.DESTROYED);
        Object tag = this.u.getTag(-124);
        if (tag instanceof in.swiggy.android.mvvm.lifecycle.a) {
            ((in.swiggy.android.mvvm.lifecycle.a) tag).setLifecycleOwner(null);
        }
    }

    public final void U() {
        if (this.x.getState() != Lifecycle.State.DESTROYED) {
            this.x.setCurrentState(Lifecycle.State.STARTED);
            this.x.setCurrentState(Lifecycle.State.RESUMED);
        }
    }

    public final void V() {
        if (this.x.getState() != Lifecycle.State.DESTROYED) {
            this.x.setCurrentState(Lifecycle.State.STARTED);
            this.x.setCurrentState(Lifecycle.State.CREATED);
        }
    }

    public final void W() {
        if (this.x.getState() != Lifecycle.State.DESTROYED) {
            return;
        }
        z zVar = this.v;
        if (zVar != null) {
            zVar.J(null);
        }
        this.x = new LifecycleRegistry(this);
        if (zVar != null) {
            zVar.J(this);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.x;
    }
}
