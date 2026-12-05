package in.swiggy.android.feature.dbbpopup.provider;

import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import androidx.concurrent.futures.q;
import com.facebook.appevents.j;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.mvvm.home.viewmodel.w;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonapp.databinding.f f48369a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f48370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u1 f48371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f48372e;

    public g(in.swiggy.android.commonapp.databinding.f fVar, dagger.a aVar, w wVar) {
        fVar.getClass();
        this.f48369a = fVar;
        this.b = aVar;
        this.f48370c = wVar;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f48372e = n.a(m.f88127a);
    }

    public static void c(in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar, w wVar) {
        if (aVar.h() == BusinessLine.Food) {
            in.swiggy.android.discovery.pmm.a.f42307a.d();
        }
        String id = aVar.getId();
        Long lQ = aVar.q();
        ((f) wVar.t5.getF87262a()).f(lQ != null ? lQ.longValue() : System.currentTimeMillis(), id);
        wVar.A2 = true;
    }

    public final void a() {
        View view = (View) this.f48369a.D.f6553c;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.getClass();
            o oVar = (o) ((t) this.b.get());
            oVar.getClass();
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = in.swiggy.android.foodcartcommons.services.c.t(oVar);
        }
    }

    public final void b(in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar, SharedPreferences sharedPreferences) {
        aVar.getClass();
        u1 u1Var = this.f48371d;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f48371d = n.w(this.f48372e, null, null, new BottomBarPopupUiService$showBottomBarPopup$1(j.U(500L, sharedPreferences.getString("dbb_popup_show_delay_in_millis", ComposeSessionReplayConstants.CSS.WEIGHT_MEDIUM)), this, aVar, null), 3);
    }
}
