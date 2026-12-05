package in.swiggy.android.menupage;

import androidx.databinding.p;
import androidx.databinding.q;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f56317a;

    public m(c cVar) {
        this.f56317a = new WeakReference(cVar);
    }

    @Override // androidx.databinding.p
    public final void d(q qVar) {
        qVar.getClass();
        i(qVar, new r1(19));
    }

    @Override // androidx.databinding.p
    public final void e(q qVar, int i2, int i3) {
        qVar.getClass();
        i(qVar, new in.swiggy.android.commonsui.ui.binding.i(i2, i3, 7));
    }

    @Override // androidx.databinding.p
    public final void f(q qVar, int i2, int i3) {
        qVar.getClass();
        i(qVar, new in.swiggy.android.commonsui.ui.binding.i(i2, i3, 5));
    }

    @Override // androidx.databinding.p
    public final void g(int i2, q qVar) {
        qVar.getClass();
        i(qVar, new in.swiggy.android.cappingsdk.data.dao.b(i2, 5));
    }

    @Override // androidx.databinding.p
    public final void h(q qVar, int i2, int i3) {
        qVar.getClass();
        i(qVar, new in.swiggy.android.commonsui.ui.binding.i(i3, i2, 6));
    }

    public final void i(q qVar, Function1 function1) {
        String name;
        try {
            c cVar = (c) this.f56317a.get();
            if (cVar != null) {
                function1.invoke(cVar);
                int size = qVar.size();
                if (size == 0) {
                    cVar.w((byte) 1);
                }
                cVar.f56200f = size;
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
