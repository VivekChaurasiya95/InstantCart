package in.swiggy.android.compose.screen.host;

import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DiscountInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuOfferNudge;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a8 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34631a;

    public /* synthetic */ a8(int i2) {
        this.f34631a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01b0  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        switch (this.f34631a) {
            case 0:
                MatchResult matchResult = (MatchResult) obj;
                matchResult.getClass();
                return StringsKt.u0(b8.f34676d.replace(b8.f34675c.replace((CharSequence) matchResult.a().get(2), ""), " ")).toString();
            case 1:
                MenuOfferNudge menuOfferNudge = (MenuOfferNudge) obj;
                String couponCode = menuOfferNudge.getCouponCode();
                if (couponCode == null || couponCode.length() == 0) {
                    DiscountInfo discountInfo = menuOfferNudge.getDiscountInfo();
                    z = kotlin.text.x.q(discountInfo != null ? discountInfo.getDiscountType() : null, "flat", true);
                }
                return Boolean.valueOf(z);
            case 2:
                DiscountInfo discountInfo2 = ((MenuOfferNudge) obj).getDiscountInfo();
                if (discountInfo2 != null) {
                    return discountInfo2.getMaxValue();
                }
                return null;
            case 3:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 4:
                MroCartEntry mroCartEntry = (MroCartEntry) obj;
                mroCartEntry.getClass();
                return defpackage.w.m(mroCartEntry.getContext().getScope(), ":", mroCartEntry.getContext().getRestaurantId());
            case 5:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 6:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 7:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 8:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 9:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 10:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 11:
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                androidx.compose.ui.semantics.y.l(b0Var, 0);
                return Unit.f87273a;
            case 12:
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.getClass();
                w0Var.G(-Float.intBitsToFloat((int) (w0Var.r & 4294967295L)));
                return Unit.f87273a;
            case 13:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 14:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 15:
                ((androidx.compose.animation.l) obj).getClass();
                androidx.compose.animation.v vVar = new androidx.compose.animation.v(androidx.compose.animation.c0.p(androidx.compose.animation.core.c.i(500, 0, null, 6), new a8(16)).a(androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(500, 0, null, 6), 2)), androidx.compose.animation.c0.s(androidx.compose.animation.core.c.i(500, 0, null, 6), new a8(17)).a(androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(500, 0, null, 6), 2)));
                vVar.f2843d = androidx.compose.animation.f.c(2, false);
                return vVar;
            case 16:
                ((Integer) obj).getClass();
                return 30;
            case 17:
                ((Integer) obj).getClass();
                return -30;
            case 18:
                ((xf) obj).getClass();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                long j2 = ((androidx.compose.ui.unit.m) obj).f8737a;
                LogInstrumentation.d("MenuNavBarDebug", "probe laidOut size=" + ((int) (j2 >> 32)) + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + ((int) (j2 & 4294967295L)));
                return Unit.f87273a;
            case 20:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 21:
                Long l2 = (Long) obj;
                l2.longValue();
                return l2;
            case 22:
                ((androidx.compose.ui.semantics.b0) obj).getClass();
                return Unit.f87273a;
            case 23:
                ((Long) obj).longValue();
                return Unit.f87273a;
            case 24:
                vb vbVar = (vb) obj;
                vbVar.getClass();
                return vbVar.f35801a;
            case 25:
                androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj;
                w0Var2.getClass();
                w0Var2.f(1);
                return Unit.f87273a;
            case 26:
                in.swiggy.matchhours_kit.state.f fVar = (in.swiggy.matchhours_kit.state.f) obj;
                fVar.getClass();
                return Boolean.valueOf(in.swiggy.android.dodineoutwidgets.di.a.w(fVar));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.matchhours_kit.state.f fVar2 = (in.swiggy.matchhours_kit.state.f) obj;
                fVar2.getClass();
                return Boolean.valueOf(in.swiggy.android.dodineoutwidgets.di.a.w(fVar2));
            case 28:
                MenuRoute menuRoute = (MenuRoute) obj;
                menuRoute.getClass();
                return menuRoute.C0;
            default:
                MenuRoute menuRoute2 = (MenuRoute) obj;
                menuRoute2.getClass();
                return h2.a(menuRoute2);
        }
    }
}
