package in.swiggy.android.food.pageviewmodels;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.models.ApiSource;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.food.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f50923a;

    public a(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f50923a = iFeatureFlags;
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
                    if ((aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.g) || (aVar instanceof in.swiggy.android.widget.rxcards.viewmodels.rdg.j) || (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.u) || (aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.c)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // in.swiggy.android.food.interfaces.a
    public final boolean d() {
        return Intrinsics.e(this.f50923a.getValue("pc_filter_layout_variant"), "pc_filter_with_tabbed_ui");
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
                    if ((aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.g) || (aVar instanceof in.swiggy.android.widget.rxcards.viewmodels.rdg.j) || (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.u) || (aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.c)) {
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
        return true;
    }
}
