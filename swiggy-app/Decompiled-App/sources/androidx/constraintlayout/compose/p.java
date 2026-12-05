package androidx.constraintlayout.compose;

import android.os.Handler;
import android.os.Looper;
import androidx.activity.f0;
import androidx.compose.runtime.f2;
import androidx.compose.ui.layout.y0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements o, f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f8933a;
    public Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.snapshots.v f8934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f8936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f8937f;

    public p(n nVar) {
        nVar.getClass();
        this.f8933a = nVar;
        this.f8934c = new androidx.compose.runtime.snapshots.v(new Function1<Function0<? extends Unit>, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintSetForInlineDsl$observer$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Function0 function0 = (Function0) obj;
                function0.getClass();
                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                    function0.invoke();
                } else {
                    p pVar = this.b;
                    Handler handler = pVar.b;
                    if (handler == null) {
                        handler = new Handler(Looper.getMainLooper());
                        pVar.b = handler;
                    }
                    handler.post(new androidx.compose.foundation.text.contextmenu.internal.c(4, function0));
                }
                return Unit.f87273a;
            }
        });
        this.f8935d = true;
        this.f8936e = new Function1<Unit, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintSetForInlineDsl$onCommitAffectingConstrainLambdas$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((Unit) obj).getClass();
                this.b.f8935d = true;
                return Unit.f87273a;
            }
        };
        this.f8937f = new ArrayList();
    }

    @Override // androidx.constraintlayout.compose.o
    public final boolean a(List list) {
        list.getClass();
        if (this.f8935d) {
            return true;
        }
        int size = list.size();
        ArrayList arrayList = this.f8937f;
        if (size != arrayList.size()) {
            return true;
        }
        int size2 = list.size() - 1;
        if (size2 >= 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                Object objM = ((y0) list.get(i2)).m();
                if (!Intrinsics.e(objM instanceof l ? (l) objM : null, arrayList.get(i2))) {
                    return true;
                }
                if (i3 > size2) {
                    break;
                }
                i2 = i3;
            }
        }
        return false;
    }

    @Override // androidx.compose.runtime.f2
    public final void b() {
        this.f8934c.e();
    }

    @Override // androidx.constraintlayout.compose.o
    public final void c(final x xVar, final List list) {
        xVar.getClass();
        list.getClass();
        n nVar = this.f8933a;
        nVar.getClass();
        Iterator it = nVar.f8920a.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(xVar);
        }
        this.f8937f.clear();
        Unit unit = Unit.f87273a;
        this.f8934c.d(new Function0<Unit>() { // from class: androidx.constraintlayout.compose.ConstraintSetForInlineDsl$applyTo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list2 = list;
                int size = list2.size() - 1;
                if (size >= 0) {
                    int i2 = 0;
                    while (true) {
                        int i3 = i2 + 1;
                        Object objM = ((y0) list2.get(i2)).m();
                        l lVar = objM instanceof l ? (l) objM : null;
                        if (lVar != null) {
                            c cVar = new c(lVar.f8926a.f8912a);
                            lVar.b.invoke(cVar);
                            x xVar2 = xVar;
                            xVar2.getClass();
                            Iterator it2 = cVar.b.iterator();
                            while (it2.hasNext()) {
                                ((Function1) it2.next()).invoke(xVar2);
                            }
                        }
                        this.f8937f.add(lVar);
                        if (i3 > size) {
                            break;
                        }
                        i2 = i3;
                    }
                }
                return Unit.f87273a;
            }
        }, unit, this.f8936e);
        this.f8935d = false;
    }

    @Override // androidx.compose.runtime.f2
    public final void f() {
    }

    @Override // androidx.compose.runtime.f2
    public final void g() {
        androidx.compose.runtime.snapshots.v vVar = this.f8934c;
        f0 f0Var = vVar.f6784h;
        if (f0Var != null) {
            f0Var.d();
        }
        vVar.a();
    }
}
