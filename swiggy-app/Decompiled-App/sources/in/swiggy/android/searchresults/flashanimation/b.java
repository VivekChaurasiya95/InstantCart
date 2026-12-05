package in.swiggy.android.searchresults.flashanimation;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dochatbot.viewmodels.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.searchresults.i;
import in.swiggy.android.tejas.feature.search.api.e;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f64014a;
    public final ObservableField b = new ObservableField("");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f64015c = new ObservableInt(4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f64016d = new ObservableInt();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f64017e = new ObservableInt();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f64018f = new ObservableInt(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f64019g = new ObservableInt();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f64020h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f64021i;

    public b(Function0 function0, Function1 function1) {
        this.f64021i = new p(3, function0, this, function1);
    }

    public final ObservableInt a() {
        return this.f64015c;
    }

    public final void b(boolean z) {
        this.f64015c.f(z ? 0 : 4);
    }

    public final void c(String str) {
        str.getClass();
        this.f64020h = str;
        this.f64018f.f(str.equals(OrderInfo.JOB_TYPE_INSTAMART) ? i.instamart_linear_gradient : f.white);
        boolean zEquals = str.equals(OrderInfo.JOB_TYPE_INSTAMART);
        k kVar = this.f64014a;
        ObservableInt observableInt = this.f64019g;
        ObservableInt observableInt2 = this.f64017e;
        ObservableInt observableInt3 = this.f64016d;
        if (zEquals) {
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            int iS = (int) kVar.s(g.dimen_150dp);
            observableInt3.f(iS);
            observableInt2.f(iS);
            k kVar2 = this.f64014a;
            if (kVar2 == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            observableInt.f((int) kVar2.s(g.dimen_40dp));
        } else {
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            int iS2 = (int) kVar.s(g.dimen_100dp);
            observableInt3.f(iS2);
            observableInt2.f(iS2);
            k kVar3 = this.f64014a;
            if (kVar3 == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            observableInt.f((int) kVar3.s(g.dimen_68dp));
        }
        b(true);
        int iHashCode = str.hashCode();
        String str2 = "search_result_flash/Dish.json";
        if (iHashCode != -1479306223) {
            if (iHashCode != -1287375043) {
                if (iHashCode == 2098586) {
                    str.equals(e.DISH_TAB_ID);
                }
            } else if (str.equals(e.RESTAURANT_TAB_ID)) {
                str2 = "search_result_flash/Restaurant.json";
            }
        } else if (str.equals(OrderInfo.JOB_TYPE_INSTAMART)) {
            str2 = "instamart_nux.json";
        }
        this.b.f(str2);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
