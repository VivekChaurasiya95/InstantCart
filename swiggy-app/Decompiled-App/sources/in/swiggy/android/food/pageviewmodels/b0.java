package in.swiggy.android.food.pageviewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.discovery.models.ApiSource;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 implements in.swiggy.android.food.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f50925a;

    public b0(c0 c0Var) {
        c0Var.getClass();
        this.f50925a = c0Var;
    }

    @Override // in.swiggy.android.food.interfaces.a
    public final boolean a() {
        return in.swiggy.android.dovoucher.di.a.f47387a;
    }

    @Override // in.swiggy.android.food.interfaces.a
    public final boolean b(ObservableArrayList observableArrayList) {
        observableArrayList.getClass();
        Iterator<T> it = observableArrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.discovery.viewmodels.e) {
                break;
            }
            i2++;
        }
        if (i2 != -1) {
            Iterable iterableSubList = observableArrayList.subList(i2, observableArrayList.size());
            iterableSubList.getClass();
            Iterable<in.swiggy.android.mvvm.base.a> iterable = iterableSubList;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                for (in.swiggy.android.mvvm.base.a aVar : iterable) {
                    if ((aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.g) || (aVar instanceof in.swiggy.android.widget.rxcards.viewmodels.rdg.j) || (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.u)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // in.swiggy.android.food.interfaces.a
    public final void c(ObservableBoolean observableBoolean) {
        observableBoolean.getClass();
        observableBoolean.f(true);
    }

    @Override // in.swiggy.android.food.interfaces.a
    public final boolean d() {
        return ((Boolean) this.f50925a.f30308l.getF87262a()).booleanValue();
    }

    @Override // in.swiggy.android.food.interfaces.a
    public final boolean e(ObservableArrayList observableArrayList) {
        observableArrayList.getClass();
        Iterator<T> it = observableArrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.widget.primaryfilters.b) {
                break;
            }
            i2++;
        }
        if (i2 != -1) {
            Iterable iterableSubList = observableArrayList.subList(i2, observableArrayList.size());
            iterableSubList.getClass();
            Iterable<in.swiggy.android.mvvm.base.a> iterable = iterableSubList;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                for (in.swiggy.android.mvvm.base.a aVar : iterable) {
                    if ((aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.g) || (aVar instanceof in.swiggy.android.widget.rxcards.viewmodels.rdg.j) || (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.u)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // in.swiggy.android.food.interfaces.a
    public final boolean f(ApiSource apiSource) {
        apiSource.getClass();
        return apiSource == ApiSource.PrimaryFilters;
    }
}
