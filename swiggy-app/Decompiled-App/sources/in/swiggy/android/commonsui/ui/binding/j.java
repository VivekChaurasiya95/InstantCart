package in.swiggy.android.commonsui.ui.binding;

import androidx.databinding.p;
import androidx.databinding.q;
import androidx.recyclerview.widget.v0;
import in.swiggy.android.commons.utils.w;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f32418a;

    public j(v0 v0Var) {
        this.f32418a = new WeakReference(v0Var);
    }

    @Override // androidx.databinding.p
    public final void d(q qVar) {
        qVar.getClass();
        i(qVar, new in.swiggy.android.commonsui.ui.arch.c(qVar, 2));
    }

    @Override // androidx.databinding.p
    public final void e(q qVar, int i2, int i3) {
        qVar.getClass();
        i(qVar, new i(i2, i3, 2));
    }

    @Override // androidx.databinding.p
    public final void f(q qVar, int i2, int i3) {
        qVar.getClass();
        i(qVar, new i(i2, i3, 1));
    }

    @Override // androidx.databinding.p
    public final void g(int i2, q qVar) {
        qVar.getClass();
        i(qVar, new in.swiggy.android.cappingsdk.data.dao.b(i2, 1));
    }

    @Override // androidx.databinding.p
    public final void h(q qVar, int i2, int i3) {
        qVar.getClass();
        i(qVar, new i(i2, i3, 0));
    }

    public final void i(q qVar, Function1 function1) {
        String name;
        try {
            Object obj = (v0) this.f32418a.get();
            if (obj != null) {
                function1.invoke(obj);
                ((g) obj).c(qVar.size());
            }
        } catch (Exception e2) {
            if (qVar.getClass().isAnonymousClass()) {
                name = qVar.getClass().getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = qVar.getClass().getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
        }
    }
}
