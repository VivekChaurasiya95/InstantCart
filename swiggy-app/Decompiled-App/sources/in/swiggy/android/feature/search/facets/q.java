package in.swiggy.android.feature.search.facets;

import android.view.View;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50351a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ q(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f50351a = i2;
        this.b = aVar;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f50351a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                s sVar = (s) aVar;
                View view = (View) obj;
                sVar.f50362k.f(false);
                in.swiggy.android.customisationsheets.sheets.viewmodels.h hVar = sVar.f50354c;
                view.getClass();
                hVar.invoke(view, new g(sVar, 1));
                sVar.onClick();
                return;
            default:
                t tVar = (t) aVar;
                View view2 = (View) obj;
                AnalyticsData analyticsData = tVar.b;
                if (analyticsData != null) {
                    in.swiggy.android.analytics.interfaces.a aVar2 = tVar.f50369f;
                    if (aVar2 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    in.swiggy.android.analytics.gtm.c cVarI = aVar2.i(analyticsData.getScreenName(), analyticsData.getClickObjectName(), analyticsData.getValue(), "-", analyticsData.getContext(), tVar.f50366c);
                    in.swiggy.android.analytics.interfaces.a aVar3 = tVar.f50369f;
                    if (aVar3 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    aVar3.d(cVarI);
                }
                b bVar = tVar.f50367d;
                List list = tVar.f50365a;
                view2.getClass();
                bVar.invoke(list, view2);
                return;
        }
    }
}
