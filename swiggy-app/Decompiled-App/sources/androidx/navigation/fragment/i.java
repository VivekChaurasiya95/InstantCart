package androidx.navigation.fragment;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.d1;
import androidx.lifecycle.Lifecycle;
import androidx.navigation.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class i implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f10975a;
    public final /* synthetic */ g b;

    public i(o oVar, g gVar) {
        this.f10975a = oVar;
        this.b = gVar;
    }

    @Override // androidx.fragment.app.d1
    public final void O(Fragment fragment, boolean z) throws Throwable {
        Object obj;
        Object objPrevious;
        g gVar = this.b;
        ArrayList arrayList = gVar.f10970g;
        fragment.getClass();
        o oVar = this.f10975a;
        ArrayList arrayListJ0 = CollectionsKt.j0((Iterable) oVar.f11063f.f87960a.getValue(), (Collection) oVar.f11062e.f87960a.getValue());
        ListIterator listIterator = arrayListJ0.listIterator(arrayListJ0.size());
        do {
            obj = null;
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!Intrinsics.e(((androidx.navigation.l) objPrevious).f11053f, fragment.getTag()));
        androidx.navigation.l lVar = (androidx.navigation.l) objPrevious;
        boolean z2 = z && arrayList.isEmpty() && fragment.isRemoving();
        for (Object obj2 : arrayList) {
            if (Intrinsics.e(((Pair) obj2).f87263a, fragment.getTag())) {
                obj = obj2;
                break;
            }
        }
        Pair pair = (Pair) obj;
        if (pair != null) {
            arrayList.remove(pair);
        }
        if (!z2 && g.n()) {
            Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " associated with entry " + lVar);
        }
        boolean z3 = pair != null && ((Boolean) pair.b).booleanValue();
        if (!z && !z3 && lVar == null) {
            kotlinx.io.a.q(androidx.compose.ui.unit.a.l(fragment, "The fragment ", " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager."));
            return;
        }
        if (lVar != null) {
            gVar.l(fragment, lVar, oVar);
            if (z2) {
                if (g.n()) {
                    Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + fragment + " popping associated entry " + lVar + " via system back");
                }
                oVar.f(lVar, false);
            }
        }
    }

    @Override // androidx.fragment.app.d1
    public final void Y(Fragment fragment, boolean z) {
        Object objPrevious;
        fragment.getClass();
        if (z) {
            o oVar = this.f10975a;
            List list = (List) oVar.f11062e.f87960a.getValue();
            ListIterator listIterator = list.listIterator(list.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!Intrinsics.e(((androidx.navigation.l) objPrevious).f11053f, fragment.getTag()));
            androidx.navigation.l lVar = (androidx.navigation.l) objPrevious;
            if (g.n()) {
                Log.v("FragmentNavigator", "OnBackStackChangedStarted for fragment " + fragment + " associated with entry " + lVar);
            }
            if (lVar != null) {
                q0 q0Var = oVar.f11060c;
                q0Var.l(null, z0.j((Set) q0Var.getValue(), lVar));
                androidx.navigation.internal.h hVar = oVar.f11065h.b;
                hVar.getClass();
                if (hVar.f11029f.contains(lVar)) {
                    lVar.a(Lifecycle.State.STARTED);
                } else {
                    defpackage.e.f("Cannot transition entry that is not in the back stack");
                }
            }
        }
    }

    @Override // androidx.fragment.app.d1
    public final void onBackStackChanged() {
    }
}
