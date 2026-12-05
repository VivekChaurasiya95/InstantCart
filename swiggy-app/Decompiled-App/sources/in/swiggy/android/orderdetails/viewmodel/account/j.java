package in.swiggy.android.orderdetails.viewmodel.account;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dash.orderdetails.viewmodels.a0;
import in.swiggy.android.dash.orderdetails.viewmodels.z;
import io.reactivex.t;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61213a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i2) {
        this.f61213a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f61213a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                l lVar = (l) obj2;
                ObservableArrayList observableArrayList = lVar.H;
                ArrayList arrayList = new ArrayList(observableArrayList);
                observableArrayList.clear();
                observableArrayList.addAll((List) obj);
                observableArrayList.addAll(arrayList);
                observableArrayList.remove((a0) lVar.K.getF87262a());
                observableArrayList.remove((z) lVar.L.getF87262a());
                arrayList.clear();
                return Unit.f87273a;
            case 1:
                l lVar2 = (l) obj2;
                ObservableArrayList observableArrayList2 = lVar2.H;
                observableArrayList2.remove(lVar2.M);
                Lazy lazy = lVar2.L;
                ((z) lazy.getF87262a()).f40932c.f(true);
                observableArrayList2.add(lVar2.M, (z) lazy.getF87262a());
                lVar2.b4().a(lVar2.b4().t("order-details", "refund-box-error", lVar2.F.mOrderId, 9999));
                w.l("g", (Throwable) obj);
                return Unit.f87273a;
            default:
                List list = (List) obj;
                list.getClass();
                return t.b(((in.swiggy.android.dash.orderdetails.refund.b) obj2).a(list));
        }
    }
}
