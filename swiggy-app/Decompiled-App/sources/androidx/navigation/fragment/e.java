package androidx.navigation.fragment;

import android.content.Context;
import android.util.Log;
import androidx.core.view.d2;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.i0;
import androidx.fragment.app.k1;
import androidx.lifecycle.Lifecycle;
import androidx.navigation.a0;
import androidx.navigation.h0;
import androidx.navigation.o;
import androidx.navigation.r0;
import androidx.navigation.s0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@r0("dialog")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/navigation/fragment/e;", "Landroidx/navigation/s0;", "Landroidx/navigation/fragment/b;", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class e extends s0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f10960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FragmentManager f10961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f10962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f10963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f10964g;

    public e(Context context, FragmentManager fragmentManager) {
        context.getClass();
        fragmentManager.getClass();
        this.f10960c = context;
        this.f10961d = fragmentManager;
        this.f10962e = new LinkedHashSet();
        this.f10963f = new d(this);
        this.f10964g = new LinkedHashMap();
    }

    @Override // androidx.navigation.s0
    public final a0 a() {
        return new b(this);
    }

    @Override // androidx.navigation.s0
    public final void d(List list, h0 h0Var) {
        list.getClass();
        FragmentManager fragmentManager = this.f10961d;
        if (fragmentManager.isStateSaved()) {
            Log.i("DialogFragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            androidx.navigation.l lVar = (androidx.navigation.l) it.next();
            k(lVar).show(fragmentManager, lVar.f11053f);
            androidx.navigation.l lVar2 = (androidx.navigation.l) CollectionsKt.d0((List) b().f11062e.f87960a.getValue());
            boolean zN = CollectionsKt.N((Iterable) b().f11063f.f87960a.getValue(), lVar2);
            b().h(lVar);
            if (lVar2 != null && !zN) {
                b().c(lVar2);
            }
        }
    }

    @Override // androidx.navigation.s0
    public final void e(o oVar) {
        Lifecycle lifecycle;
        super.e(oVar);
        Iterator it = ((List) oVar.f11062e.f87960a.getValue()).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            FragmentManager fragmentManager = this.f10961d;
            if (!zHasNext) {
                fragmentManager.addFragmentOnAttachListener(new k1() { // from class: androidx.navigation.fragment.a
                    @Override // androidx.fragment.app.k1
                    public final void a(FragmentManager fragmentManager2, Fragment fragment) {
                        fragment.getClass();
                        e eVar = this.f10956a;
                        LinkedHashSet linkedHashSet = eVar.f10962e;
                        if (u.i(linkedHashSet).remove(fragment.getTag())) {
                            fragment.getLifecycle().addObserver(eVar.f10963f);
                        }
                        LinkedHashMap linkedHashMap = eVar.f10964g;
                        u.k(linkedHashMap).remove(fragment.getTag());
                    }
                });
                return;
            }
            androidx.navigation.l lVar = (androidx.navigation.l) it.next();
            DialogFragment dialogFragment = (DialogFragment) fragmentManager.findFragmentByTag(lVar.f11053f);
            if (dialogFragment == null || (lifecycle = dialogFragment.getLifecycle()) == null) {
                this.f10962e.add(lVar.f11053f);
            } else {
                lifecycle.addObserver(this.f10963f);
            }
        }
    }

    @Override // androidx.navigation.s0
    public final void f(androidx.navigation.l lVar) {
        FragmentManager fragmentManager = this.f10961d;
        if (fragmentManager.isStateSaved()) {
            Log.i("DialogFragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        String str = lVar.f11053f;
        DialogFragment dialogFragment = (DialogFragment) this.f10964g.get(str);
        if (dialogFragment == null) {
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
            dialogFragment = fragmentFindFragmentByTag instanceof DialogFragment ? (DialogFragment) fragmentFindFragmentByTag : null;
        }
        if (dialogFragment != null) {
            dialogFragment.getLifecycle().removeObserver(this.f10963f);
            dialogFragment.dismiss();
        }
        k(lVar).show(fragmentManager, str);
        o oVarB = b();
        List list = (List) oVarB.f11062e.f87960a.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            androidx.navigation.l lVar2 = (androidx.navigation.l) listIterator.previous();
            if (Intrinsics.e(lVar2.f11053f, str)) {
                q0 q0Var = oVarB.f11060c;
                q0Var.l(null, z0.j(z0.j((Set) q0Var.getValue(), lVar2), lVar));
                oVarB.d(lVar);
                return;
            }
        }
        com.google.gson.internal.c.u("List contains no element matching the predicate.");
    }

    @Override // androidx.navigation.s0
    public final void i(androidx.navigation.l lVar, boolean z) {
        FragmentManager fragmentManager = this.f10961d;
        if (fragmentManager.isStateSaved()) {
            Log.i("DialogFragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) b().f11062e.f87960a.getValue();
        int iIndexOf = list.indexOf(lVar);
        Iterator it = CollectionsKt.n0(list.subList(iIndexOf, list.size())).iterator();
        while (it.hasNext()) {
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(((androidx.navigation.l) it.next()).f11053f);
            if (fragmentFindFragmentByTag != null) {
                ((DialogFragment) fragmentFindFragmentByTag).dismiss();
            }
        }
        l(iIndexOf, lVar, z);
    }

    public final DialogFragment k(androidx.navigation.l lVar) {
        a0 a0Var = lVar.b;
        a0Var.getClass();
        b bVar = (b) a0Var;
        String strI = bVar.i();
        char cCharAt = strI.charAt(0);
        Context context = this.f10960c;
        if (cCharAt == '.') {
            strI = context.getPackageName() + strI;
        }
        i0 fragmentFactory = this.f10961d.getFragmentFactory();
        context.getClassLoader();
        Fragment fragmentA = fragmentFactory.a(strI);
        fragmentA.getClass();
        if (!DialogFragment.class.isAssignableFrom(fragmentA.getClass())) {
            d2.h(bVar.i(), "Dialog destination ", " is not an instance of DialogFragment");
            return null;
        }
        DialogFragment dialogFragment = (DialogFragment) fragmentA;
        dialogFragment.setArguments(lVar.f11055h.a());
        dialogFragment.getLifecycle().addObserver(this.f10963f);
        this.f10964g.put(lVar.f11053f, dialogFragment);
        return dialogFragment;
    }

    public final void l(int i2, androidx.navigation.l lVar, boolean z) {
        androidx.navigation.l lVar2 = (androidx.navigation.l) CollectionsKt.W(i2 - 1, (List) b().f11062e.f87960a.getValue());
        boolean zN = CollectionsKt.N((Iterable) b().f11063f.f87960a.getValue(), lVar2);
        b().f(lVar, z);
        if (lVar2 == null || zN) {
            return;
        }
        b().c(lVar2);
    }
}
