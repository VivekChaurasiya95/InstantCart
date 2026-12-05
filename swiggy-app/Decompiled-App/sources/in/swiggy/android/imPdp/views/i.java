package in.swiggy.android.imPdp.views;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.p0;
import in.swiggy.android.imPdp.viewmodels.u;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IMPdpFragment f53030a;
    public final /* synthetic */ LinearLayoutManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p0 f53031c;

    public /* synthetic */ i(IMPdpFragment iMPdpFragment, LinearLayoutManager linearLayoutManager, p0 p0Var) {
        this.f53030a = iMPdpFragment;
        this.b = linearLayoutManager;
        this.f53031c = p0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String impressionObjectName;
        Integer num = (Integer) obj;
        in.swiggy.android.commonapp.navigator.a aVar = IMPdpFragment.g2;
        IMPdpFragment iMPdpFragment = this.f53030a;
        int i2 = ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).f52872j;
        T t = ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).f52867e.get(num.intValue() - 1);
        t.getClass();
        u uVar = (u) t;
        if (uVar.e2 != null) {
            T t2 = ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).f52869g.get(num.intValue());
            t2.getClass();
            in.swiggy.android.imPdp.viewmodels.c cVar = (in.swiggy.android.imPdp.viewmodels.c) t2;
            int iIntValue = num.intValue();
            LinkedHashMap linkedHashMapB4 = uVar.b4(!((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.f52983j);
            if (!cVar.f52845l && iIntValue - 1 >= 0) {
                AnalyticsData analyticsData = cVar.q;
                cVar.R3((analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null || !StringsKt.K(impressionObjectName, "-ad", true)) ? "pdp-floating-item-icon-click" : "pdp-floating-item-icon-click-ad", linkedHashMapB4, true);
            }
        }
        int iIntValue2 = num.intValue();
        iMPdpFragment.J1(i2, iIntValue2 >= 1 ? iIntValue2 : 1, this.b, this.f53031c);
        LifecycleOwner viewLifecycleOwner = iMPdpFragment.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new IMPdpFragment$listenClickEvent$1$2(num, iMPdpFragment, null), 3);
        return Unit.f87273a;
    }
}
