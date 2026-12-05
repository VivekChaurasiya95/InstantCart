package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f8041a;
    public final androidx.compose.runtime.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LifecycleOwner f8042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.savedstate.h f8043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewModelStoreOwner f8044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.res.c f8045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.res.d f8046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Configuration f8047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f8048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h f8049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p0 f8050k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f8051l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f8052m;
    public final androidx.compose.ui.text.font.g n;
    public final androidx.compose.runtime.h1 o;
    public final androidx.compose.ui.hapticfeedback.a p;
    public final q0 q;
    public final androidx.compose.ui.node.h0 r;
    public final v1 s;
    public final androidx.compose.ui.graphics.z t;
    public int u;
    public final Function0 v;
    public final f1 w;

    public g1(g1 g1Var, View view, androidx.compose.runtime.q qVar, LifecycleOwner lifecycleOwner, androidx.savedstate.h hVar, ViewModelStoreOwner viewModelStoreOwner) {
        androidx.compose.ui.res.c cVar;
        Configuration configuration;
        androidx.compose.runtime.h1 h1VarP;
        h hVar2;
        p0 p0Var;
        j jVar;
        i iVar;
        androidx.compose.ui.text.font.g n2Var;
        androidx.compose.runtime.h1 h1VarO;
        q0 q0Var;
        androidx.compose.ui.graphics.z zVar;
        androidx.compose.ui.node.h0 h0Var;
        androidx.compose.ui.res.d dVar;
        View view2;
        boolean zE = Intrinsics.e((g1Var == null || (view2 = g1Var.f8041a) == null) ? null : view2.getContext(), view.getContext());
        this.f8041a = view;
        this.b = qVar;
        this.f8042c = lifecycleOwner;
        this.f8043d = hVar;
        this.f8044e = viewModelStoreOwner;
        if (zE) {
            g1Var.getClass();
            cVar = g1Var.f8045f;
        } else {
            cVar = new androidx.compose.ui.res.c();
        }
        this.f8045f = cVar;
        this.f8046g = (g1Var == null || (dVar = g1Var.f8046g) == null) ? new androidx.compose.ui.res.d() : dVar;
        if (zE) {
            g1Var.getClass();
            configuration = g1Var.f8047h;
        } else {
            configuration = new Configuration(view.getContext().getResources().getConfiguration());
        }
        this.f8047h = configuration;
        if (zE) {
            g1Var.getClass();
            h1VarP = g1Var.f8048i;
        } else {
            h1VarP = androidx.compose.runtime.t.p(new Configuration(configuration));
        }
        this.f8048i = h1VarP;
        if (zE) {
            g1Var.getClass();
            hVar2 = g1Var.f8049j;
        } else {
            hVar2 = new h(view.getContext());
        }
        this.f8049j = hVar2;
        if (zE) {
            g1Var.getClass();
            p0Var = g1Var.f8050k;
        } else {
            p0Var = new p0(view.getContext());
        }
        this.f8050k = p0Var;
        if (zE) {
            g1Var.getClass();
            jVar = g1Var.f8051l;
        } else {
            jVar = new j(view.getContext());
        }
        this.f8051l = jVar;
        if (zE) {
            g1Var.getClass();
            iVar = g1Var.f8052m;
        } else {
            iVar = new i(jVar);
        }
        this.f8052m = iVar;
        if (zE) {
            g1Var.getClass();
            n2Var = g1Var.n;
        } else {
            view.getContext();
            n2Var = new n2();
        }
        this.n = n2Var;
        if (zE) {
            g1Var.getClass();
            h1VarO = g1Var.o;
        } else {
            h1VarO = androidx.compose.runtime.t.o(in.swiggy.android.network.interceptors.v.i(view.getContext()), androidx.compose.runtime.w0.f6821d);
        }
        this.o = h1VarO;
        this.p = view == (g1Var != null ? g1Var.f8041a : null) ? g1Var.p : new androidx.compose.ui.hapticfeedback.c(view);
        if (zE) {
            g1Var.getClass();
            q0Var = g1Var.q;
        } else {
            q0Var = new q0(ViewConfiguration.get(view.getContext()));
        }
        this.q = q0Var;
        this.r = (g1Var == null || (h0Var = g1Var.r) == null) ? new androidx.compose.ui.node.h0() : h0Var;
        this.s = new v1();
        this.t = (g1Var == null || (zVar = g1Var.t) == null) ? new androidx.compose.ui.graphics.z() : zVar;
        this.v = new ComposeViewContext$calculateWindowSizeLambda$1(this);
        this.w = new f1(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(final u uVar, final Function2 function2, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(123858079);
        int i3 = (i0Var.i(uVar) ? 4 : 2) | i2 | (i0Var.i(function2) ? 32 : 16) | (i0Var.i(this) ? 256 : 128);
        boolean z = true;
        char c2 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Object tag = uVar.getTag(androidx.compose.ui.s.inspection_slot_table_set);
            LinkedHashMap linkedHashMap = null;
            Set set = (!(tag instanceof Set) || ((tag instanceof kotlin.jvm.internal.markers.a) && !(tag instanceof kotlin.jvm.internal.markers.f))) ? null : (Set) tag;
            if (set == null) {
                ViewParent parent = uVar.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(androidx.compose.ui.s.inspection_slot_table_set) : null;
                set = (!(tag2 instanceof Set) || ((tag2 instanceof kotlin.jvm.internal.markers.a) && !(tag2 instanceof kotlin.jvm.internal.markers.f))) ? null : (Set) tag2;
            }
            if (set != null) {
                set.add(i0Var.C());
                i0Var.q = true;
                i0Var.C = true;
                i0Var.f6540c.b();
                i0Var.H.b();
                androidx.compose.runtime.composer.gapbuffer.k kVar = i0Var.I;
                androidx.compose.runtime.composer.gapbuffer.h hVar = kVar.f6409a;
                kVar.f6412e = hVar.f6405j;
                kVar.f6413f = hVar.f6406k;
            }
            Object objU = i0Var.U();
            androidx.savedstate.h hVar2 = this.f8043d;
            Object obj = androidx.compose.runtime.l.f6605a;
            if (objU == obj) {
                ViewParent parent2 = uVar.getParent();
                parent2.getClass();
                View view2 = (View) parent2;
                Object tag3 = view2.getTag(androidx.compose.ui.s.compose_view_saveable_id_tag);
                String strValueOf = tag3 instanceof String ? (String) tag3 : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view2.getId());
                }
                String strK = defpackage.w.k("SaveableStateRegistry:", strValueOf);
                androidx.savedstate.f savedStateRegistry = hVar2.getSavedStateRegistry();
                Bundle bundleA = savedStateRegistry.a(strK);
                if (bundleA != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str : bundleA.keySet()) {
                        ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str);
                        parcelableArrayList.getClass();
                        linkedHashMap.put(str, parcelableArrayList);
                    }
                }
                androidx.compose.runtime.z2 z2Var = androidx.compose.runtime.saveable.h.f6682a;
                androidx.compose.runtime.saveable.g gVar = new androidx.compose.runtime.saveable.g(linkedHashMap, DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$saveableStateRegistry$1.b);
                if (savedStateRegistry.b(strK) != null) {
                    z = false;
                } else {
                    try {
                        savedStateRegistry.c(strK, new androidx.activity.i(gVar, c2 == true ? 1 : 0));
                    } catch (IllegalArgumentException unused) {
                        z = false;
                    }
                }
                Object l1Var = new l1(gVar, new DisposableSaveableStateRegistry_androidKt$DisposableSaveableStateRegistry$1(z, savedStateRegistry, strK));
                i0Var.t0(l1Var);
                objU = l1Var;
            }
            final l1 l1Var2 = (l1) objU;
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(l1Var2);
            Object objU2 = i0Var.U();
            if (zI || objU2 == obj) {
                objU2 = new Function1<androidx.compose.runtime.d0, androidx.compose.runtime.c0>() { // from class: androidx.compose.ui.platform.ComposeViewContext$ProvideCompositionLocals$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return new e1(l1Var2);
                    }
                };
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.e(unit, (Function1) objU2, i0Var);
            androidx.compose.runtime.v1 v1Var = i1.w;
            boolean zBooleanValue = ((Boolean) i0Var.k(v1Var)).booleanValue() | uVar.getScrollCaptureInProgress$ui();
            boolean zG = i0Var.g(uVar.getView());
            Object objU3 = i0Var.U();
            if (zG || objU3 == obj) {
                objU3 = new u2(uVar.getView());
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.b(new androidx.compose.runtime.w1[]{LocalLifecycleOwnerKt.getLocalLifecycleOwner().a(this.f8042c), androidx.savedstate.compose.a.f11928a.a(hVar2), AndroidCompositionLocals_androidKt.f7934d.a(this.f8045f), AndroidCompositionLocals_androidKt.f7935e.a(this.f8046g), AndroidCompositionLocals_androidKt.b.a(uVar.getContext()), androidx.compose.runtime.tooling.g.f6807a.a(set), AndroidCompositionLocals_androidKt.f7932a.a(uVar.getConfiguration()), androidx.compose.runtime.saveable.h.f6682a.a(l1Var2), AndroidCompositionLocals_androidKt.f7936f.a(uVar.getView()), v1Var.a(Boolean.valueOf(zBooleanValue)), i1.t.a(uVar.getViewConfiguration()), androidx.compose.runtime.o0.f6624a.a((u2) objU3)}, androidx.compose.runtime.internal.g.d(1317454175, new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.platform.ComposeViewContext$ProvideCompositionLocals$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Number) obj3).intValue();
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        i0Var2.j0(866651995);
                        i1.a(uVar, this.f8050k, function2, i0Var2, 0);
                        i0Var2.s(false);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(uVar, function2, i2) { // from class: androidx.compose.ui.platform.ComposeViewContext$ProvideCompositionLocals$3

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ u f7950c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function2 f7951d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    int iT = androidx.compose.runtime.j.t(1);
                    this.b.a(this.f7950c, this.f7951d, (androidx.compose.runtime.m) obj2, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public final void b() {
        int i2 = this.u - 1;
        this.u = i2;
        if (i2 < 0) {
            Log.e("ComposeViewContext", "View count has dropped below 0");
            this.u = 0;
        }
        if (this.u == 0) {
            View view = this.f8041a;
            Context context = view.getContext();
            f1 f1Var = this.w;
            context.unregisterComponentCallbacks(f1Var);
            v1 v1Var = this.s;
            if (v1Var.b == null) {
                v1Var.f8150a = null;
            }
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(f1Var);
        }
    }

    public final void c() {
        int i2 = this.u + 1;
        this.u = i2;
        if (i2 == 1) {
            View view = this.f8041a;
            Context context = view.getContext();
            f1 f1Var = this.w;
            context.registerComponentCallbacks(f1Var);
            d(view.getResources().getConfiguration());
            boolean zHasWindowFocus = view.hasWindowFocus();
            v1 v1Var = this.s;
            ((androidx.compose.runtime.w2) v1Var.f8151c).setValue(Boolean.valueOf(zHasWindowFocus));
            androidx.compose.runtime.h1 h1Var = v1Var.b;
            Function0 function0 = this.v;
            if (h1Var == null) {
                v1Var.f8150a = function0;
            }
            if (h1Var != null) {
                ((androidx.compose.runtime.w2) h1Var).setValue(((ComposeViewContext$calculateWindowSizeLambda$1) function0).invoke());
            }
            view.getViewTreeObserver().addOnWindowFocusChangeListener(f1Var);
        }
    }

    public final void d(Configuration configuration) {
        int iUpdateFrom = this.f8047h.updateFrom(configuration);
        if (iUpdateFrom != 0) {
            Iterator it = this.f8045f.f8184a.entrySet().iterator();
            while (it.hasNext()) {
                androidx.compose.ui.res.a aVar = (androidx.compose.ui.res.a) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (aVar == null || Configuration.needNewResources(iUpdateFrom, aVar.b)) {
                    it.remove();
                }
            }
            this.f8048i.setValue(new Configuration(configuration));
            androidx.compose.ui.res.d dVar = this.f8046g;
            synchronized (dVar) {
                dVar.f8185a.c();
            }
            if ((268435456 & iUpdateFrom) != 0) {
                this.o.setValue(in.swiggy.android.network.interceptors.v.i(this.f8041a.getContext()));
            }
            if (((-1342235264) & iUpdateFrom) != 0) {
                v1 v1Var = this.s;
                Function0 function0 = this.v;
                androidx.compose.runtime.h1 h1Var = v1Var.b;
                if (h1Var != null) {
                    ((androidx.compose.runtime.w2) h1Var).setValue(((ComposeViewContext$calculateWindowSizeLambda$1) function0).invoke());
                }
            }
        }
    }
}
