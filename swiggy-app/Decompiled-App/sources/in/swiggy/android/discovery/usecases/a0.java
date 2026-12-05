package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.discovery.models.ApiSource;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42765a;
    public final /* synthetic */ o0 b;

    public /* synthetic */ a0(o0 o0Var, int i2) {
        this.f42765a = i2;
        this.b = o0Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e6  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ObservableArrayList observableArrayList;
        int i2 = this.f42765a;
        boolean zN = false;
        o0 o0Var = this.b;
        switch (i2) {
            case 0:
                o0Var.A.setValue((in.swiggy.android.commons.utils.l) obj);
                return Unit.f87273a;
            case 1:
                in.swiggy.android.commons.utils.l lVar = (in.swiggy.android.commons.utils.l) obj;
                lVar.getClass();
                o0Var.A.setValue(lVar);
                return Unit.f87273a;
            case 2:
                o0Var.B3 = true;
                return Unit.f87273a;
            case 3:
                if (o0Var.z) {
                    o0.u5(o0Var);
                }
                in.swiggy.android.analytics.interfaces.a aVarS4 = o0Var.s4();
                aVarS4.a(aVarS4.t(o0Var.z4(), "timer-refresh", String.valueOf(o0Var.z), 9999));
                return Unit.f87273a;
            case 4:
                in.swiggy.android.pagination.d dVar = o0Var.p4;
                Integer num = (Integer) obj;
                if (num == null) {
                    in.swiggy.android.analytics.interfaces.a aVarS5 = o0Var.s4();
                    observableArrayList = o0Var.f42916l;
                    o0Var.s4().m(aVarS5.t(o0Var.z4(), "listing-loading-minus-one", "-", 9999));
                    if (!observableArrayList.isEmpty()) {
                        dVar.f(observableArrayList.size() - 1, true);
                    }
                } else {
                    Integer num2 = num.intValue() >= 0 ? num : null;
                    if (num2 != null) {
                        dVar.f(num2.intValue(), false);
                    } else {
                        in.swiggy.android.analytics.interfaces.a aVarS6 = o0Var.s4();
                        observableArrayList = o0Var.f42916l;
                        o0Var.s4().m(aVarS6.t(o0Var.z4(), "listing-loading-minus-one", "-", 9999));
                        if (!observableArrayList.isEmpty()) {
                            dVar.f(observableArrayList.size() - 1, true);
                        }
                    }
                }
                return Unit.f87273a;
            case 5:
                ((Integer) obj).getClass();
                o0Var.x5();
                o0Var.m5(ApiSource.Others);
                return Unit.f87273a;
            case 6:
                ApiSource apiSource = (ApiSource) obj;
                apiSource.getClass();
                in.swiggy.android.mndutils.m mVar = o0Var.J4;
                mVar.getClass();
                mVar.f57184c = "SECONDARY_FILTER_MODE";
                ObservableBoolean observableBoolean = o0Var.p3;
                observableBoolean.f(false);
                observableBoolean.b();
                o0Var.m5(apiSource);
                return Unit.f87273a;
            case 7:
                int iIntValue = ((Integer) obj).intValue();
                ObservableArrayList observableArrayList2 = o0Var.f42916l;
                if (!observableArrayList2.isEmpty() && iIntValue < observableArrayList2.size()) {
                    zN = CollectionsKt.N(in.swiggy.android.discovery.pageviewmodels.i0.t, observableArrayList2.get(iIntValue).getClass());
                }
                return Boolean.valueOf(zN);
            case 8:
                int iIntValue2 = ((Integer) obj).intValue();
                ObservableArrayList observableArrayList3 = o0Var.f42916l;
                if (observableArrayList3.isEmpty() || iIntValue2 >= observableArrayList3.size()) {
                    return null;
                }
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) observableArrayList3.get(iIntValue2);
                return new in.swiggy.android.discovery.pageviewmodels.k0((in.swiggy.android.mvvm.recyclerview.adapter.a) ((in.swiggy.android.listingkit.widgets.c) o0Var.N4().get()).f55492d.get(aVar.getClass()), aVar);
            default:
                ((Integer) obj).getClass();
                return Integer.valueOf((o0Var.y4().m(in.swiggy.android.commonsui.ui.g.dimen_56dp) + o0Var.T3.b) * (-1));
        }
    }
}
