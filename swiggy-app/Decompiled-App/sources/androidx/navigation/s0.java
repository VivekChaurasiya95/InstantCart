package androidx.navigation;

import android.os.Bundle;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f11089a;
    public boolean b;

    public abstract a0 a();

    public final o b() {
        o oVar = this.f11089a;
        if (oVar != null) {
            return oVar;
        }
        defpackage.e.f("You cannot access the Navigator's state until the Navigator is attached");
        return null;
    }

    public a0 c(a0 a0Var, Bundle bundle, h0 h0Var) {
        return a0Var;
    }

    public void d(List list, h0 h0Var) {
        list.getClass();
        Iterator it = kotlin.sequences.s.g(kotlin.sequences.s.l(new kotlin.collections.w(list, 1), new p0(0, this, h0Var))).iterator();
        while (true) {
            kotlin.sequences.f fVar = (kotlin.sequences.f) it;
            if (!fVar.hasNext()) {
                return;
            }
            b().g((l) fVar.next());
        }
    }

    public void e(o oVar) {
        this.f11089a = oVar;
        this.b = true;
    }

    public void f(l lVar) {
        a0 a0Var = lVar.b;
        if (a0Var == null) {
            a0Var = null;
        }
        if (a0Var == null) {
            return;
        }
        c(a0Var, null, in.swiggy.android.notificationkit.processors.b.z(new androidx.compose.ui.text.r0(12)));
        b().d(lVar);
    }

    public void g(Bundle bundle) {
    }

    public Bundle h() {
        return null;
    }

    public void i(l lVar, boolean z) {
        List list = (List) b().f11062e.f87960a.getValue();
        if (!list.contains(lVar)) {
            com.google.gson.internal.c.m("popBackStack was called with ", lVar, " which does not exist in back stack ", list);
            return;
        }
        ListIterator listIterator = list.listIterator(list.size());
        l lVar2 = null;
        while (j()) {
            lVar2 = (l) listIterator.previous();
            if (Intrinsics.e(lVar2, lVar)) {
                break;
            }
        }
        if (lVar2 != null) {
            b().e(lVar2, z);
        }
    }

    public boolean j() {
        return true;
    }
}
