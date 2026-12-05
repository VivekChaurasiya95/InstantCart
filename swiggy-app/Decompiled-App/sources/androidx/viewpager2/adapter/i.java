package androidx.viewpager2.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.collection.u;
import androidx.core.view.x0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends v0 implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lifecycle f12268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FragmentManager f12269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f12270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f12271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u f12272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f12273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f12274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12275k;

    public i(FragmentManager fragmentManager, Lifecycle lifecycle) {
        Object obj = null;
        this.f12270f = new u(obj);
        this.f12271g = new u(obj);
        this.f12272h = new u(obj);
        this.f12274j = false;
        this.f12275k = false;
        this.f12269e = fragmentManager;
        this.f12268d = lifecycle;
        if (this.f11568a.a()) {
            defpackage.e.f("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            throw null;
        }
        this.b = true;
    }

    public static void w(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            defpackage.e.f("Design assumption violated.");
            return;
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public final Long A(int i2) {
        int i3 = 0;
        Long lValueOf = null;
        while (true) {
            u uVar = this.f12272h;
            if (i3 >= uVar.h()) {
                return lValueOf;
            }
            if (((Integer) uVar.i(i3)).intValue() == i2) {
                if (lValueOf != null) {
                    defpackage.e.f("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                    return null;
                }
                lValueOf = Long.valueOf(uVar.e(i3));
            }
            i3++;
        }
    }

    public final void B(j jVar) {
        Fragment fragment = (Fragment) this.f12270f.b(jVar.q());
        if (fragment == null) {
            defpackage.e.f("Design assumption violated.");
            return;
        }
        FrameLayout frameLayoutR = jVar.R();
        View view = fragment.getView();
        if (!fragment.isAdded() && view != null) {
            defpackage.e.f("Design assumption violated.");
            return;
        }
        boolean zIsAdded = fragment.isAdded();
        FragmentManager fragmentManager = this.f12269e;
        if (zIsAdded && view == null) {
            fragmentManager.registerFragmentLifecycleCallbacks(new c(this, fragment, frameLayoutR), false);
            return;
        }
        if (fragment.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayoutR) {
                w(view, frameLayoutR);
                return;
            }
            return;
        }
        if (fragment.isAdded()) {
            w(view, frameLayoutR);
            return;
        }
        if (fragmentManager.isStateSaved()) {
            if (fragmentManager.isDestroyed()) {
                return;
            }
            this.f12268d.addObserver(new b(this, jVar));
            return;
        }
        fragmentManager.registerFragmentLifecycleCallbacks(new c(this, fragment, frameLayoutR), false);
        q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
        q1VarBeginTransaction.g(0, fragment, "f" + jVar.q(), 1);
        q1VarBeginTransaction.l(fragment, Lifecycle.State.STARTED);
        q1VarBeginTransaction.e();
        this.f12273i.d(false);
    }

    public final void C(long j2) {
        ViewParent parent;
        u uVar = this.f12270f;
        Fragment fragment = (Fragment) uVar.b(j2);
        if (fragment == null) {
            return;
        }
        if (fragment.getView() != null && (parent = fragment.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        boolean zX = x(j2);
        u uVar2 = this.f12271g;
        if (!zX) {
            uVar2.g(j2);
        }
        if (!fragment.isAdded()) {
            uVar.g(j2);
            return;
        }
        FragmentManager fragmentManager = this.f12269e;
        if (fragmentManager.isStateSaved()) {
            this.f12275k = true;
            return;
        }
        if (fragment.isAdded() && x(j2)) {
            uVar2.f(j2, fragmentManager.saveFragmentInstanceState(fragment));
        }
        q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
        q1VarBeginTransaction.i(fragment);
        q1VarBeginTransaction.e();
        uVar.g(j2);
    }

    @Override // androidx.recyclerview.widget.v0
    public final long f(int i2) {
        return i2;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void m(RecyclerView recyclerView) {
        in.swiggy.android.feature.logout.a.i(this.f12273i == null);
        h hVar = new h(this);
        this.f12273i = hVar;
        hVar.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        j jVar = (j) w1Var;
        long jQ = jVar.q();
        int id = jVar.R().getId();
        Long lA = A(id);
        u uVar = this.f12272h;
        if (lA != null && lA.longValue() != jQ) {
            C(lA.longValue());
            uVar.g(lA.longValue());
        }
        uVar.f(jQ, Integer.valueOf(id));
        long j2 = i2;
        u uVar2 = this.f12270f;
        if (uVar2.c(j2) < 0) {
            Fragment fragmentY = y(i2);
            fragmentY.setInitialSavedState((Fragment.SavedState) this.f12271g.b(j2));
            uVar2.f(j2, fragmentY);
        }
        FrameLayout frameLayoutR = jVar.R();
        WeakHashMap weakHashMap = x0.f10008a;
        if (frameLayoutR.isAttachedToWindow()) {
            if (frameLayoutR.getParent() != null) {
                defpackage.e.f("Design assumption violated.");
                return;
            }
            frameLayoutR.addOnLayoutChangeListener(new a(this, frameLayoutR, jVar));
        }
        z();
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        return j.Q(viewGroup);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void q(RecyclerView recyclerView) {
        this.f12273i.c(recyclerView);
        this.f12273i = null;
    }

    @Override // androidx.recyclerview.widget.v0
    public final /* bridge */ /* synthetic */ boolean r(w1 w1Var) {
        return true;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void s(w1 w1Var) {
        B((j) w1Var);
        z();
    }

    @Override // androidx.recyclerview.widget.v0
    public final void u(w1 w1Var) {
        Long lA = A(((j) w1Var).R().getId());
        if (lA != null) {
            C(lA.longValue());
            this.f12272h.g(lA.longValue());
        }
    }

    public final boolean x(long j2) {
        return j2 >= 0 && j2 < ((long) e());
    }

    public abstract Fragment y(int i2);

    public final void z() {
        u uVar;
        u uVar2;
        Fragment fragment;
        View view;
        if (!this.f12275k || this.f12269e.isStateSaved()) {
            return;
        }
        androidx.collection.h hVar = new androidx.collection.h(0);
        int i2 = 0;
        while (true) {
            uVar = this.f12270f;
            int iH = uVar.h();
            uVar2 = this.f12272h;
            if (i2 >= iH) {
                break;
            }
            long jE = uVar.e(i2);
            if (!x(jE)) {
                hVar.add(Long.valueOf(jE));
                uVar2.g(jE);
            }
            i2++;
        }
        if (!this.f12274j) {
            this.f12275k = false;
            for (int i3 = 0; i3 < uVar.h(); i3++) {
                long jE2 = uVar.e(i3);
                if (uVar2.c(jE2) < 0 && ((fragment = (Fragment) uVar.b(jE2)) == null || (view = fragment.getView()) == null || view.getParent() == null)) {
                    hVar.add(Long.valueOf(jE2));
                }
            }
        }
        androidx.collection.f fVar = new androidx.collection.f(hVar);
        while (fVar.hasNext()) {
            C(((Long) fVar.next()).longValue());
        }
    }

    public i(FragmentActivity fragmentActivity) {
        this(fragmentActivity.getSupportFragmentManager(), fragmentActivity.getLifecycle());
    }
}
