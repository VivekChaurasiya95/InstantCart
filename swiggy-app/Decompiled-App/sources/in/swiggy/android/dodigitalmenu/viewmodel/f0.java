package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryWithTransitionEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46405a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ f0(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f46405a = i2;
        this.b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String value;
        String impressionObjectName;
        String screenName;
        String value2;
        String impressionObjectName2;
        String screenName2;
        int i2 = this.f46405a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                h0 h0Var = (h0) aVar;
                MutableLiveData mutableLiveData = h0Var.f46410g;
                in.swiggy.android.analytics.interfaces.a aVar2 = h0Var.f46409f;
                String str = h0Var.f46408e;
                in.swiggy.android.tejas.feature.scenefloatingwidget.model.b bVar = h0Var.f46407d;
                in.swiggy.android.dodigitalmenu.ui.state.a aVar3 = (in.swiggy.android.dodigitalmenu.ui.state.a) mutableLiveData.getValue();
                if (aVar3 != null) {
                    boolean z = aVar3.f46201a;
                    in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.c(!z));
                    if (!z) {
                        AnalyticsData analyticsDataB = bVar.a().b();
                        aVar2.a(h0Var.f46409f.f(9999, (analyticsDataB == null || (screenName2 = analyticsDataB.getScreenName()) == null) ? str : screenName2, (analyticsDataB == null || (impressionObjectName2 = analyticsDataB.getImpressionObjectName()) == null) ? "cashback-callout" : impressionObjectName2, (analyticsDataB == null || (value2 = analyticsDataB.getValue()) == null) ? "cashback-benefit-callout" : value2, analyticsDataB != null ? analyticsDataB.getContext() : null));
                    }
                }
                AnalyticsData analyticsDataB2 = bVar.a().b();
                aVar2.d(h0Var.f46409f.f(9999, (analyticsDataB2 == null || (screenName = analyticsDataB2.getScreenName()) == null) ? str : screenName, (analyticsDataB2 == null || (impressionObjectName = analyticsDataB2.getImpressionObjectName()) == null) ? "cashback-callout" : impressionObjectName, (analyticsDataB2 == null || (value = analyticsDataB2.getValue()) == null) ? "cashback-benefit-callout" : value, h0Var.R3(analyticsDataB2 != null ? analyticsDataB2.getContext() : null)));
                return Unit.f87273a;
            default:
                m0 m0Var = (m0) aVar;
                ParentCategoryWithTransitionEntity parentCategoryWithTransitionEntity = m0Var.f46451a;
                int i3 = 1;
                return new in.swiggy.android.dodigitalmenu.model.n(parentCategoryWithTransitionEntity, m0Var.b, parentCategoryWithTransitionEntity.getData().getItemSpacing(), m0Var.f46452c, m0Var.f46453d, m0Var.f46454e, new l0(m0Var), new v(m0Var, i3), new n(m0Var, i3), new t(m0Var, 2));
        }
    }
}
