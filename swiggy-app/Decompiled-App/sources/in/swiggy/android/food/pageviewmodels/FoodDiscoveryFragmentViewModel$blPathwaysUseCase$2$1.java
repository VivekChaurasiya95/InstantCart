package in.swiggy.android.food.pageviewmodels;

import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.feature.landing.croutonbanner.CartCroutonPage;
import in.swiggy.android.mndutils.navigation.w2;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BottomBarInfo data;
        y yVar = (y) this.receiver;
        f0 f0Var = yVar.f50974m;
        f0 f0Var2 = yVar.f50974m;
        String strC = yVar.q4().c();
        dagger.a aVar = yVar.r2;
        if (aVar == null) {
            Intrinsics.l("cartCroutonBannerUseCase");
            throw null;
        }
        in.swiggy.android.feature.landing.croutonbanner.b bVar = (in.swiggy.android.feature.landing.croutonbanner.b) aVar.get();
        CartCroutonPage cartCroutonPage = CartCroutonPage.FOOD;
        in.swiggy.android.feature.landing.croutonbanner.c cVar = (in.swiggy.android.feature.landing.croutonbanner.c) yVar.s2.get(strC);
        if (cVar == null) {
            cVar = new in.swiggy.android.feature.landing.croutonbanner.c();
        }
        bVar.d(cartCroutonPage, cVar, strC, yVar);
        boolean z = yVar.x1;
        yVar.s6.f(false);
        yVar.n5().j();
        yVar.e1.f(false);
        ObservableBoolean observableBoolean = yVar.l4;
        observableBoolean.f(true);
        observableBoolean.b();
        yVar.x1 = yVar.o4().c();
        u1 u1Var = yVar.c4;
        if (u1Var != null) {
            u1Var.e(null);
        }
        yVar.Y3 = false;
        yVar.D6();
        if (yVar.x1) {
            MediatorLiveData mediatorLiveData = yVar.S;
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.j(true)));
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new w2(true)));
            BottomBarEntity bottomBarEntityD = f0Var.d(yVar.q, "swiggy://restaurantList");
            in.swiggy.android.mndutils.theming.f fVarK4 = yVar.K4();
            BottomBarItemThemeConfig lightThemeConfigs = (bottomBarEntityD == null || (data = bottomBarEntityD.getData()) == null) ? null : data.getLightThemeConfigs();
            ThemeType themeType = ThemeType.THEME_TYPE_LIGHT;
            in.swiggy.android.listingkit.e[] eVarArr = fVarK4.f57454c;
            eVarArr[1] = null;
            eVarArr[3] = null;
            eVarArr[4] = new in.swiggy.android.mndutils.theming.d(lightThemeConfigs, themeType);
            fVarK4.g(fVarK4.b(), false, false);
            yVar.p1++;
            int iD = f0Var2.o.b;
            if (iD < 0) {
                iD = 0;
            }
            if (!z) {
                Integer num = yVar.u;
                iD = kotlin.ranges.r.d(num != null ? num.intValue() : Math.abs(f0Var.n.b), 0, iD);
            }
            yVar.y1 = iD;
            yVar.t3.clear();
            int i2 = yVar.p1;
            f0Var.u = false;
            yVar.o.f50776e = false;
            int i3 = yVar.y1;
            int i4 = f0Var2.o.b;
            int i5 = i4 < 0 ? 0 : i4;
            int i6 = f0Var.o.b;
            int i7 = i6 < 0 ? 0 : i6;
            int i8 = i6 < 0 ? 0 : i6;
            int iD2 = kotlin.ranges.r.d(i3, 0, i8);
            int iA4 = yVar.q4().e().a4();
            ValueAnimator valueAnimator = yVar.A1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            yVar.A1 = null;
            if (i5 - i3 <= 0) {
                yVar.o6(i2, i5);
            } else {
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                valueAnimatorOfFloat.setDuration(250L);
                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new i(iD2, i8, yVar, i7, iA4));
                valueAnimatorOfFloat.addListener(new x(ref$BooleanRef, yVar, i2, i5));
                valueAnimatorOfFloat.start();
                yVar.A1 = valueAnimatorOfFloat;
            }
        } else {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new FoodDiscoveryFragmentViewModel$onPathwaysTabClick$$inlined$launch$1(yVar, null), 2);
        }
        return Unit.f87273a;
    }
}
