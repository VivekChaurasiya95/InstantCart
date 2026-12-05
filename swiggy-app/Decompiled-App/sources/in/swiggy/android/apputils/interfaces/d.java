package in.swiggy.android.apputils.interfaces;

import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public interface d {
    static boolean l(kotlin.jvm.internal.f fVar, int i2, List list) {
        list.getClass();
        if (i2 < 0 || i2 >= list.size()) {
            return false;
        }
        if (q.a(list.get(i2).getClass()).equals(fVar)) {
            return true;
        }
        return fVar.g(list.get(i2));
    }

    boolean a(in.swiggy.android.mvvm.base.a aVar);

    void b(in.swiggy.android.mvvm.base.a aVar, in.swiggy.android.mvvm.base.a aVar2);

    boolean c(in.swiggy.android.mvvm.base.a aVar);

    boolean d(in.swiggy.android.mvvm.base.a aVar);

    boolean f(in.swiggy.android.mvvm.base.a aVar);

    void g(in.swiggy.android.mvvm.base.a aVar);

    boolean h(in.swiggy.android.mvvm.base.a aVar);

    boolean i(int i2, List list);

    in.swiggy.android.pagination.viewmodels.a k(int i2, int i3);

    boolean m(in.swiggy.android.mvvm.base.a aVar);
}
