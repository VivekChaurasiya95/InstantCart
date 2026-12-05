package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SpecialEffectsController$Operation$State f10687a;
    public SpecialEffectsController$Operation$LifecycleImpact b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fragment f10688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f10689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f10690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FragmentStateManager f10693h;

    public c2(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact, FragmentStateManager fragmentStateManager, androidx.core.os.f fVar) {
        specialEffectsController$Operation$State.getClass();
        specialEffectsController$Operation$LifecycleImpact.getClass();
        Fragment fragment = fragmentStateManager.getFragment();
        fragment.getClass();
        specialEffectsController$Operation$State.getClass();
        specialEffectsController$Operation$LifecycleImpact.getClass();
        fragment.getClass();
        this.f10687a = specialEffectsController$Operation$State;
        this.b = specialEffectsController$Operation$LifecycleImpact;
        this.f10688c = fragment;
        this.f10689d = new ArrayList();
        this.f10690e = new LinkedHashSet();
        fVar.a(new androidx.core.os.e() { // from class: androidx.fragment.app.d2
            @Override // androidx.core.os.e
            public final void onCancel() {
                this.f10696a.a();
            }
        });
        this.f10693h = fragmentStateManager;
    }

    public final void a() {
        if (this.f10691f) {
            return;
        }
        this.f10691f = true;
        if (this.f10690e.isEmpty()) {
            b();
            return;
        }
        for (androidx.core.os.f fVar : CollectionsKt.H0(this.f10690e)) {
            synchronized (fVar) {
                try {
                    if (!fVar.f9801a) {
                        fVar.f9801a = true;
                        fVar.f9802c = true;
                        androidx.core.os.e eVar = fVar.b;
                        if (eVar != null) {
                            try {
                                eVar.onCancel();
                            } catch (Throwable th) {
                                synchronized (fVar) {
                                    fVar.f9802c = false;
                                    fVar.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (fVar) {
                            fVar.f9802c = false;
                            fVar.notifyAll();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void b() {
        if (!this.f10692g) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v(FragmentManager.TAG, "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f10692g = true;
            Iterator it = this.f10689d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f10693h.moveToExpectedState();
    }

    public final void c(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact) {
        specialEffectsController$Operation$State.getClass();
        specialEffectsController$Operation$LifecycleImpact.getClass();
        int i2 = g2.f10714a[specialEffectsController$Operation$LifecycleImpact.ordinal()];
        Fragment fragment = this.f10688c;
        if (i2 == 1) {
            if (this.f10687a == SpecialEffectsController$Operation$State.REMOVED) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    Log.v(FragmentManager.TAG, "SpecialEffectsController: For fragment " + fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.b + " to ADDING.");
                }
                this.f10687a = SpecialEffectsController$Operation$State.VISIBLE;
                this.b = SpecialEffectsController$Operation$LifecycleImpact.ADDING;
                return;
            }
            return;
        }
        if (i2 == 2) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v(FragmentManager.TAG, "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.f10687a + " -> REMOVED. mLifecycleImpact  = " + this.b + " to REMOVING.");
            }
            this.f10687a = SpecialEffectsController$Operation$State.REMOVED;
            this.b = SpecialEffectsController$Operation$LifecycleImpact.REMOVING;
            return;
        }
        if (i2 == 3 && this.f10687a != SpecialEffectsController$Operation$State.REMOVED) {
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v(FragmentManager.TAG, "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + this.f10687a + " -> " + specialEffectsController$Operation$State + FilenameUtils.EXTENSION_SEPARATOR);
            }
            this.f10687a = specialEffectsController$Operation$State;
        }
    }

    public final void d() {
        SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact = this.b;
        SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact2 = SpecialEffectsController$Operation$LifecycleImpact.ADDING;
        FragmentStateManager fragmentStateManager = this.f10693h;
        if (specialEffectsController$Operation$LifecycleImpact != specialEffectsController$Operation$LifecycleImpact2) {
            if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.REMOVING) {
                Fragment fragment = fragmentStateManager.getFragment();
                fragment.getClass();
                View viewRequireView = fragment.requireView();
                viewRequireView.getClass();
                if (FragmentManager.isLoggingEnabled(2)) {
                    Log.v(FragmentManager.TAG, "Clearing focus " + viewRequireView.findFocus() + " on view " + viewRequireView + " for Fragment " + fragment);
                }
                viewRequireView.clearFocus();
                return;
            }
            return;
        }
        Fragment fragment2 = fragmentStateManager.getFragment();
        fragment2.getClass();
        View viewFindFocus = fragment2.mView.findFocus();
        if (viewFindFocus != null) {
            fragment2.setFocusedView(viewFindFocus);
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v(FragmentManager.TAG, "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment2);
            }
        }
        View viewRequireView2 = this.f10688c.requireView();
        viewRequireView2.getClass();
        if (viewRequireView2.getParent() == null) {
            fragmentStateManager.addViewToContainer();
            viewRequireView2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        if (viewRequireView2.getAlpha() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && viewRequireView2.getVisibility() == 0) {
            viewRequireView2.setVisibility(4);
        }
        viewRequireView2.setAlpha(fragment2.getPostOnViewCreatedAlpha());
    }

    public final String toString() {
        StringBuilder sbV = defpackage.w.v("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        sbV.append(this.f10687a);
        sbV.append(" lifecycleImpact = ");
        sbV.append(this.b);
        sbV.append(" fragment = ");
        sbV.append(this.f10688c);
        sbV.append('}');
        return sbV.toString();
    }
}
