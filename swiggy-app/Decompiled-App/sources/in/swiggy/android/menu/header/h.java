package in.swiggy.android.menu.header;

import androidx.lifecycle.ViewModelKt;
import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55875a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i2) {
        this.f55875a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strA;
        in.swiggy.matchhours_kit.data.a aVarA;
        IplFloatyWidget.FloatyType floatyType;
        int i2 = this.f55875a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                j jVar = (j) obj2;
                long j2 = jVar.C - 1;
                jVar.C = j2;
                if (j2 <= 0) {
                    LambdaSubscriber lambdaSubscriber = jVar.B;
                    if (lambdaSubscriber != null) {
                        SubscriptionHelper.cancel(lambdaSubscriber);
                    }
                    if (jVar.x.b) {
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(jVar), null, null, new MenuClosingTimerViewModel$showEndTimerText$1(jVar, null), 3);
                    } else {
                        jVar.G.f(false);
                        jVar.E.f(jVar.f55907l.getString(in.swiggy.android.menu.h.timer_end_time_message));
                        jVar.f55904i.f56022a.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.menucommons.datamodel.j0.f56072a));
                    }
                    in.swiggy.android.analytics.interfaces.a aVar = jVar.f55905j;
                    String str = jVar.f55899d;
                    in.swiggy.matchhours_kit.state.f fVar = jVar.p;
                    if (fVar == null || (aVarA = fVar.a()) == null || (floatyType = aVarA.f85354l) == null || (strA = in.swiggy.matchhours.utils.b.a(floatyType)) == null) {
                        strA = "-";
                    }
                    jVar.f55905j.a(aVar.s("menu", "impression-restaurant-closing-timer-expired", str, 9999, "-", kotlin.collections.p0.i(new Pair("type", strA))));
                    jVar.R = false;
                } else {
                    jVar.R3(j2);
                }
                break;
            case 1:
                ((j) obj2).S3(((Long) obj).longValue());
                break;
            default:
                ((c) obj2).f55837e.o(((Boolean) obj).booleanValue());
                break;
        }
        return Unit.f87273a;
    }
}
