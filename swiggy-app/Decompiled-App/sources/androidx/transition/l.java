package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.x1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class l extends x1 {
    @Override // androidx.fragment.app.x1
    public final void a(View view, Object obj) {
        ((v) obj).b(view);
    }

    @Override // androidx.fragment.app.x1
    public final void b(Object obj, ArrayList arrayList) {
        v vVar = (v) obj;
        if (vVar == null) {
            return;
        }
        int i2 = 0;
        if (vVar instanceof b0) {
            b0 b0Var = (b0) vVar;
            int size = b0Var.C.size();
            while (i2 < size) {
                b((i2 < 0 || i2 >= b0Var.C.size()) ? null : (v) b0Var.C.get(i2), arrayList);
                i2++;
            }
            return;
        }
        if (x1.h(vVar.f12136e) && x1.h(vVar.f12137f)) {
            int size2 = arrayList.size();
            while (i2 < size2) {
                vVar.b((View) arrayList.get(i2));
                i2++;
            }
        }
    }

    @Override // androidx.fragment.app.x1
    public final void c(ViewGroup viewGroup, Object obj) {
        z.a(viewGroup, (v) obj);
    }

    @Override // androidx.fragment.app.x1
    public final boolean e(Object obj) {
        return obj instanceof v;
    }

    @Override // androidx.fragment.app.x1
    public final Object f(Object obj) {
        if (obj != null) {
            return ((v) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.x1
    public final Object i(Object obj, Object obj2, Object obj3) {
        v vVar = (v) obj;
        v vVar2 = (v) obj2;
        v vVar3 = (v) obj3;
        if (vVar != null && vVar2 != null) {
            b0 b0Var = new b0();
            b0Var.J(vVar);
            b0Var.J(vVar2);
            b0Var.D = false;
            vVar = b0Var;
        } else if (vVar == null) {
            vVar = vVar2 != null ? vVar2 : null;
        }
        if (vVar3 == null) {
            return vVar;
        }
        b0 b0Var2 = new b0();
        if (vVar != null) {
            b0Var2.J(vVar);
        }
        b0Var2.J(vVar3);
        return b0Var2;
    }

    @Override // androidx.fragment.app.x1
    public final Object j(Object obj, Object obj2) {
        b0 b0Var = new b0();
        if (obj != null) {
            b0Var.J((v) obj);
        }
        b0Var.J((v) obj2);
        return b0Var;
    }

    @Override // androidx.fragment.app.x1
    public final void l(Object obj, View view, ArrayList arrayList) {
        ((v) obj).a(new i(view, arrayList));
    }

    @Override // androidx.fragment.app.x1
    public final void m(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((v) obj).a(new j(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // androidx.fragment.app.x1
    public final void n(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            x1.g(rect, view);
            ((v) obj).C(new h(0, rect));
        }
    }

    @Override // androidx.fragment.app.x1
    public final void o(Object obj, Rect rect) {
        ((v) obj).C(new h(1, rect));
    }

    @Override // androidx.fragment.app.x1
    public final void p(Object obj, androidx.core.os.f fVar, androidx.fragment.app.c cVar) {
        v vVar = (v) obj;
        fVar.a(new androidx.camera.camera2.interop.d(9, vVar, cVar));
        vVar.a(new k(cVar));
    }

    @Override // androidx.fragment.app.x1
    public final void r(Object obj, View view, ArrayList arrayList) {
        b0 b0Var = (b0) obj;
        ArrayList arrayList2 = b0Var.f12137f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            x1.d((View) arrayList.get(i2), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(b0Var, arrayList);
    }

    @Override // androidx.fragment.app.x1
    public final void s(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        b0 b0Var = (b0) obj;
        if (b0Var != null) {
            ArrayList arrayList3 = b0Var.f12137f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            u(b0Var, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.x1
    public final Object t(Object obj) {
        if (obj == null) {
            return null;
        }
        b0 b0Var = new b0();
        b0Var.J((v) obj);
        return b0Var;
    }

    public final void u(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        v vVar = (v) obj;
        int i2 = 0;
        if (vVar instanceof b0) {
            b0 b0Var = (b0) vVar;
            int size = b0Var.C.size();
            while (i2 < size) {
                u((i2 < 0 || i2 >= b0Var.C.size()) ? null : (v) b0Var.C.get(i2), arrayList, arrayList2);
                i2++;
            }
            return;
        }
        if (x1.h(vVar.f12136e)) {
            ArrayList arrayList3 = vVar.f12137f;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i2 < size2) {
                    vVar.b((View) arrayList2.get(i2));
                    i2++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    vVar.y((View) arrayList.get(size3));
                }
            }
        }
    }
}
