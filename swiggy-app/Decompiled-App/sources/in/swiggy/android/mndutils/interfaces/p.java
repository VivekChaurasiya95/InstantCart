package in.swiggy.android.mndutils.interfaces;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import in.swiggy.android.tejas.im.feedback.data.IMFeedback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface p {
    static /* synthetic */ void d(p pVar, String str, ArrayList arrayList, int i2) {
        HashMap map = new HashMap();
        if ((i2 & 4) != 0) {
            arrayList = null;
        }
        pVar.I(str, arrayList, map);
    }

    void A(String str);

    void B(String str);

    void C(String str);

    void D(ToolTipTargetData toolTipTargetData);

    void E(String str, String str2);

    void F(HashMap map);

    void G(IMProductWithAnalytics iMProductWithAnalytics, boolean z, ArrayList arrayList, HashMap map);

    void H(String str, String str2);

    void I(String str, ArrayList arrayList, HashMap map);

    void J(String str, String str2, String str3, HashMap map);

    void K(String str, boolean z);

    void L();

    void a(int i2);

    void b(IMProductWithAnalytics iMProductWithAnalytics);

    void c(IMProductWithAnalytics iMProductWithAnalytics, ArrayList arrayList, HashMap map, List list, boolean z);

    default void e(String str) {
        str.getClass();
    }

    MutableLiveData f();

    void g(HashMap map);

    void h(ArrayList arrayList, HashMap map, HashMap map2);

    void i(String str, String str2, String str3, String str4, ArrayList arrayList);

    void j(IMFeedback iMFeedback);

    void k(HashMap map);

    void l(String str);

    void m();

    void n();

    void o(String str, PopupInfo popupInfo);

    void p();

    void q(String str, boolean z);

    void r(String str);

    void s(String str, List list, String str2, ArrayList arrayList, HashMap map);

    void t(String str);

    void u(IMProductWithAnalytics iMProductWithAnalytics, String str, boolean z, ArrayList arrayList, HashMap map);

    void v(OfferHalfCardInfo offerHalfCardInfo);

    void w();

    void x(IMProductWithAnalytics iMProductWithAnalytics, ArrayList arrayList, HashMap map, List list);

    void y(ProductCardWidgetDataModel productCardWidgetDataModel, List list);

    void z();
}
