package in.swiggy.android.feature.collection.usecase;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import com.moengage.pushbase.internal.r;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetAnimationType;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f48248a;

    public static void b(in.swiggy.android.widget.primaryfilters.b bVar) {
        List list = bVar.F;
        ObservableInt observableInt = bVar.r;
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            in.swiggy.android.widget.primaryfilters.internal.a aVar = (in.swiggy.android.widget.primaryfilters.internal.a) it.next();
            if ((aVar instanceof in.swiggy.android.widget.primaryfilters.internal.e) && ((in.swiggy.android.widget.primaryfilters.internal.e) aVar).f76427a.p()) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1) {
            bVar.p = true;
            observableInt.f(i2);
            observableInt.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    public final boolean a(ObservableArrayList observableArrayList, int i2, FacetAnimationType facetAnimationType, in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar, Function1 function1, Function2 function2) {
        boolean z;
        observableArrayList.getClass();
        facetAnimationType.getClass();
        eVar.getClass();
        if (i2 < 0 || i2 >= observableArrayList.size()) {
            z = false;
        } else {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) observableArrayList.get(i2);
            if (aVar instanceof in.swiggy.android.widget.primaryfilters.b) {
                z = ((in.swiggy.android.widget.primaryfilters.b) aVar).q;
            } else {
                z = false;
            }
        }
        this.f48248a = z;
        function1.invoke(new r(function2, z ? i2 + 1 : i2, observableArrayList, 11));
        boolean z2 = facetAnimationType == FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP;
        if (this.f48248a) {
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) observableArrayList.get(i2);
            if (aVar2 instanceof in.swiggy.android.widget.primaryfilters.b) {
                in.swiggy.android.widget.primaryfilters.b bVar = (in.swiggy.android.widget.primaryfilters.b) aVar2;
                bVar.Q0(eVar);
                if (facetAnimationType == FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION || z2) {
                    b(bVar);
                }
            }
        }
        return this.f48248a && z2;
    }
}
