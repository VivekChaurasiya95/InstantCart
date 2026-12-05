package in.swiggy.android.searchresults;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.searchresultskit.BackSource;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class p implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64092a;
    public final /* synthetic */ o0 b;

    public /* synthetic */ p(o0 o0Var, int i2) {
        this.f64092a = i2;
        this.b = o0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LambdaSubscriber lambdaSubscriber;
        int i2 = this.f64092a;
        o0 o0Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
                aVar.getClass();
                o0Var.u.getClass();
                return Boolean.valueOf(aVar instanceof in.swiggy.android.widget.item.expandable.cta.kit.a);
            case 1:
                CTA cta = (CTA) obj;
                if (cta == null) {
                    return Unit.f87273a;
                }
                String text = cta.getText();
                String link = cta.getLink();
                if (text != null && link != null) {
                    o0Var.u.j(BusinessLine.Dineout, text, link);
                }
                return Unit.f87273a;
            case 2:
                ((Boolean) obj).getClass();
                LambdaSubscriber lambdaSubscriber2 = o0Var.z2;
                if (com.facebook.appevents.j.C(lambdaSubscriber2 != null ? Boolean.valueOf(lambdaSubscriber2.isDisposed()) : null)) {
                    o0Var.X4().f62804e = false;
                    LambdaSubscriber lambdaSubscriber3 = o0Var.z2;
                    if (lambdaSubscriber3 != null) {
                        SubscriptionHelper.cancel(lambdaSubscriber3);
                    }
                }
                LambdaSubscriber lambdaSubscriber4 = o0Var.A2;
                if (com.facebook.appevents.j.C(lambdaSubscriber4 != null ? Boolean.valueOf(lambdaSubscriber4.isDisposed()) : null) && (lambdaSubscriber = o0Var.A2) != null) {
                    SubscriptionHelper.cancel(lambdaSubscriber);
                }
                return Unit.f87273a;
            case 3:
                in.swiggy.android.searchcommons.r rVar = (in.swiggy.android.searchcommons.r) obj;
                rVar.getClass();
                in.swiggy.android.feature.search.g0 g0Var = o0Var.u;
                List list = rVar.f63511a;
                g0Var.getClass();
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof in.swiggy.android.widget.rxcards.kit.contracts.c) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    in.swiggy.android.widget.rxcards.viewmodels.rig.r rVar2 = (in.swiggy.android.widget.rxcards.viewmodels.rig.r) ((in.swiggy.android.widget.rxcards.kit.contracts.c) it.next());
                    rVar2.w.removeOnCartChangedListener(rVar2);
                }
                return Unit.f87273a;
            default:
                if (((Boolean) obj).booleanValue()) {
                    o0Var.q.O0.invoke(BackSource.HardwareBack);
                }
                return Unit.f87273a;
        }
    }
}
