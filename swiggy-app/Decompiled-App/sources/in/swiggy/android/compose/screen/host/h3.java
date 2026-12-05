package in.swiggy.android.compose.screen.host;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.navigation3.runtime.f f34993a;
    public final f2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u0 f34994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c2 f34995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.compose.navigation.h f34996e;

    public h3(androidx.navigation3.runtime.f fVar, f2 f2Var, u0 u0Var, c2 c2Var, in.swiggy.android.compose.navigation.h hVar) {
        fVar.getClass();
        u0Var.getClass();
        c2Var.getClass();
        hVar.getClass();
        this.f34993a = fVar;
        this.b = f2Var;
        this.f34994c = u0Var;
        this.f34995d = c2Var;
        this.f34996e = hVar;
    }

    public final ComposeHostRoute a() {
        androidx.navigation3.runtime.f fVar;
        ComposeHostRoute composeHostRouteB = b();
        if (composeHostRouteB != null) {
            String c0 = composeHostRouteB.getC0();
            u0 u0Var = this.f34994c;
            u0Var.getClass();
            c0.getClass();
            fVar = (androidx.navigation3.runtime.f) u0Var.f35669a.get(c0);
        } else {
            fVar = null;
        }
        ComposeHostRoute composeHostRoute = fVar != null ? (ComposeHostRoute) CollectionsKt.d0(fVar) : null;
        ComposeHostRoute composeHostRoute2 = composeHostRoute != null ? composeHostRoute : null;
        return composeHostRoute2 == null ? b() : composeHostRoute2;
    }

    public final ComposeHostRoute b() {
        Object objD0 = CollectionsKt.d0(this.f34993a);
        if (objD0 instanceof ComposeHostRoute) {
            return (ComposeHostRoute) objD0;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:30:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00df  */
    /* JADX WARN: Code duplicated, block: B:67:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[LOOP:1: B:60:0x00d9->B:77:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0077 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0060 A[EDGE_INSN: B:84:0x0060->B:82:0x0060 BREAK  A[LOOP:3: B:34:0x007d->B:85:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[LOOP:3: B:34:0x007d->B:85:?, LOOP_END, SYNTHETIC] */
    public final void c(ComposeHostRoute composeHostRoute) {
        String c0;
        u0 u0Var;
        Collection<androidx.navigation3.runtime.f> collectionValues;
        ListIterator listIterator;
        androidx.compose.runtime.snapshots.y yVar;
        ComposeHostRoute composeHostRoute2;
        String c1;
        Collection<List> collectionValues2;
        Iterator it;
        String c2;
        c2 c2Var;
        androidx.navigation3.runtime.f fVar = this.f34993a;
        if (fVar == null || !fVar.f11132a.isEmpty()) {
            ListIterator listIterator2 = fVar.f11132a.listIterator();
            while (true) {
                androidx.compose.runtime.snapshots.y yVar2 = (androidx.compose.runtime.snapshots.y) listIterator2;
                if (!yVar2.hasNext()) {
                    break;
                }
                ComposeHostRoute composeHostRoute3 = (ComposeHostRoute) yVar2.next();
                if (composeHostRoute3 == null) {
                    composeHostRoute3 = null;
                }
                if (!Intrinsics.e(composeHostRoute3 != null ? composeHostRoute3.getC0() : null, composeHostRoute.getC0())) {
                }
            }
            c0 = composeHostRoute.getC0();
            u0Var = this.f34994c;
            u0Var.getClass();
            c0.getClass();
            collectionValues = u0Var.f35669a.values();
            if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                for (androidx.navigation3.runtime.f fVar2 : collectionValues) {
                    if (fVar2 != null || !fVar2.f11132a.isEmpty()) {
                        listIterator = fVar2.f11132a.listIterator();
                        while (true) {
                            yVar = (androidx.compose.runtime.snapshots.y) listIterator;
                            if (!yVar.hasNext()) {
                                break;
                            }
                            composeHostRoute2 = (ComposeHostRoute) yVar.next();
                            if (composeHostRoute2 == null) {
                                composeHostRoute2 = null;
                            }
                            if (composeHostRoute2 != null) {
                                c1 = composeHostRoute2.getC0();
                            } else {
                                c1 = null;
                            }
                            if (!Intrinsics.e(c1, c0)) {
                            }
                        }
                    }
                }
                collectionValues2 = u0Var.b.values();
                if ((collectionValues2 instanceof Collection) || !collectionValues2.isEmpty()) {
                    for (List list : collectionValues2) {
                        if ((list instanceof Collection) || !list.isEmpty()) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (!Intrinsics.e(((ComposeHostRoute) it.next()).getC0(), c0)) {
                                }
                            }
                        }
                    }
                    c2 = composeHostRoute.getC0();
                    c2Var = this.f34995d;
                    c2Var.getClass();
                    c2.getClass();
                    if (!c2Var.f34713a.containsKey(c2)) {
                        return;
                    }
                } else {
                    c2 = composeHostRoute.getC0();
                    c2Var = this.f34995d;
                    c2Var.getClass();
                    c2.getClass();
                    if (!c2Var.f34713a.containsKey(c2)) {
                        return;
                    }
                }
            } else {
                collectionValues2 = u0Var.b.values();
                if (collectionValues2 instanceof Collection) {
                    while (r0.hasNext()) {
                        if (list instanceof Collection) {
                        }
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.e(((ComposeHostRoute) it.next()).getC0(), c0)) {
                            }
                        }
                    }
                    c2 = composeHostRoute.getC0();
                    c2Var = this.f34995d;
                    c2Var.getClass();
                    c2.getClass();
                    if (!c2Var.f34713a.containsKey(c2)) {
                        return;
                    }
                } else {
                    while (r0.hasNext()) {
                        if (list instanceof Collection) {
                        }
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.e(((ComposeHostRoute) it.next()).getC0(), c0)) {
                            }
                        }
                    }
                    c2 = composeHostRoute.getC0();
                    c2Var = this.f34995d;
                    c2Var.getClass();
                    c2.getClass();
                    if (!c2Var.f34713a.containsKey(c2)) {
                        return;
                    }
                }
            }
        } else {
            c0 = composeHostRoute.getC0();
            u0Var = this.f34994c;
            u0Var.getClass();
            c0.getClass();
            collectionValues = u0Var.f35669a.values();
            if (collectionValues instanceof Collection) {
                while (r3.hasNext()) {
                    if (fVar2 != null) {
                    }
                    listIterator = fVar2.f11132a.listIterator();
                    while (true) {
                        yVar = (androidx.compose.runtime.snapshots.y) listIterator;
                        if (!yVar.hasNext()) {
                            break;
                            break;
                        }
                        composeHostRoute2 = (ComposeHostRoute) yVar.next();
                        if (composeHostRoute2 == null) {
                            composeHostRoute2 = null;
                        }
                        if (composeHostRoute2 != null) {
                            c1 = composeHostRoute2.getC0();
                        } else {
                            c1 = null;
                        }
                        if (!Intrinsics.e(c1, c0)) {
                        }
                    }
                }
                collectionValues2 = u0Var.b.values();
                if (collectionValues2 instanceof Collection) {
                    while (r0.hasNext()) {
                        if (list instanceof Collection) {
                        }
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.e(((ComposeHostRoute) it.next()).getC0(), c0)) {
                            }
                        }
                    }
                    c2 = composeHostRoute.getC0();
                    c2Var = this.f34995d;
                    c2Var.getClass();
                    c2.getClass();
                    if (!c2Var.f34713a.containsKey(c2)) {
                        return;
                    }
                } else {
                    while (r0.hasNext()) {
                        if (list instanceof Collection) {
                        }
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.e(((ComposeHostRoute) it.next()).getC0(), c0)) {
                            }
                        }
                    }
                    c2 = composeHostRoute.getC0();
                    c2Var = this.f34995d;
                    c2Var.getClass();
                    c2.getClass();
                    if (!c2Var.f34713a.containsKey(c2)) {
                        return;
                    }
                }
            } else {
                while (r3.hasNext()) {
                    if (fVar2 != null) {
                    }
                    listIterator = fVar2.f11132a.listIterator();
                    while (true) {
                        yVar = (androidx.compose.runtime.snapshots.y) listIterator;
                        if (!yVar.hasNext()) {
                            break;
                            break;
                        }
                        composeHostRoute2 = (ComposeHostRoute) yVar.next();
                        if (composeHostRoute2 == null) {
                            composeHostRoute2 = null;
                        }
                        if (composeHostRoute2 != null) {
                            c1 = composeHostRoute2.getC0();
                        } else {
                            c1 = null;
                        }
                        if (!Intrinsics.e(c1, c0)) {
                        }
                    }
                }
                collectionValues2 = u0Var.b.values();
                if (collectionValues2 instanceof Collection) {
                    while (r0.hasNext()) {
                        if (list instanceof Collection) {
                        }
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.e(((ComposeHostRoute) it.next()).getC0(), c0)) {
                            }
                        }
                    }
                    c2 = composeHostRoute.getC0();
                    c2Var = this.f34995d;
                    c2Var.getClass();
                    c2.getClass();
                    if (!c2Var.f34713a.containsKey(c2)) {
                        return;
                    }
                } else {
                    while (r0.hasNext()) {
                        if (list instanceof Collection) {
                        }
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (!Intrinsics.e(((ComposeHostRoute) it.next()).getC0(), c0)) {
                            }
                        }
                    }
                    c2 = composeHostRoute.getC0();
                    c2Var = this.f34995d;
                    c2Var.getClass();
                    c2.getClass();
                    if (!c2Var.f34713a.containsKey(c2)) {
                        return;
                    }
                }
            }
        }
        kotlinx.io.a.q(defpackage.w.D("ComposeHost content key ", composeHostRoute.getC0(), " is already active"));
    }

    public final NavigationCompletionOutcome d() {
        ComposeHostRoute composeHostRouteB = b();
        if (composeHostRouteB == null) {
            return NavigationCompletionOutcome.Rejected;
        }
        androidx.navigation3.runtime.f fVar = this.f34993a;
        if (fVar.f11132a.size() == 1) {
            return NavigationCompletionOutcome.FinishActivity;
        }
        String c0 = composeHostRouteB.getC0();
        u0 u0Var = this.f34994c;
        u0Var.getClass();
        c0.getClass();
        u0Var.f35669a.remove(c0);
        u0Var.b.remove(c0);
        kotlin.collections.f0.D(fVar);
        return NavigationCompletionOutcome.Completed;
    }

    public final NavigationRoutingOutcome e(ComposeHostRoute composeHostRoute) {
        a3 a3VarA = this.b.a(composeHostRoute);
        if (!Intrinsics.e(a3VarA, z2.f35960a) && !Intrinsics.e(a3VarA, y2.f35927a)) {
            return NavigationRoutingOutcome.Unhandled;
        }
        ComposeHostRoute composeHostRouteB = b();
        if (composeHostRouteB == null) {
            return NavigationRoutingOutcome.Unhandled;
        }
        if (composeHostRouteB.getClass() != composeHostRoute.getClass()) {
            return NavigationRoutingOutcome.Unhandled;
        }
        androidx.navigation3.runtime.f fVar = this.f34993a;
        return NavigationRoutingOutcome.CreatedNonResultEntry;
    }

    public final void f(ComposeHostRoute composeHostRoute) {
        if (Intrinsics.e(this.b.a(composeHostRoute), y2.f35927a)) {
            return;
        }
        kotlinx.io.a.q(androidx.camera.camera2.internal.l.o(kotlin.jvm.internal.q.a(composeHostRoute.getClass()).e(), " is not a registered ComposeHost parent route"));
    }
}
