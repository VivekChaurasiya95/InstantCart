package in.swiggy.android.feature.filters.ui;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activityservices.impl.d;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.a;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.bottomhalfcards.l;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.filters.viewmodel.h;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.utils.f0;
import in.swiggy.koordinates.compass.core.b;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/feature/filters/ui/FiltersActivityV3;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/d", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FiltersActivityV3 extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int E = 0;
    public h A;
    public d B;
    public a C;
    public String D;

    static {
        new in.swiggy.android.commonapp.navigator.d(14);
    }

    public static Unit K0(FiltersActivityV3 filtersActivityV3) {
        super.finish();
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        e eVar;
        if (this.A == null) {
            if (this.B == null) {
                this.B = new d(this);
            }
            d dVar = this.B;
            dVar.getClass();
            h hVar = new h(dVar, S0(), N0(), O0());
            this.A = hVar;
            Application application = this.y;
            CommonAppApplication commonAppApplication = application instanceof CommonAppApplication ? (CommonAppApplication) application : null;
            if (commonAppApplication != null && (eVar = (e) commonAppApplication.k().get()) != null) {
                w1 w1Var = (w1) eVar.f57536a;
                hVar.f30499g = (b) w1Var.v.get();
                w1Var.B();
                hVar.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var.x1.get();
                hVar.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get();
                hVar.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                hVar.f30503k = (SharedPreferences) w1Var.f40459d.get();
                hVar.f30504l = (k) w1Var.r.get();
                hVar.f30505m = (k) w1Var.r.get();
                hVar.n = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                hVar.o = (c) w1Var.t.get();
                hVar.p = (c) w1Var.t.get();
                hVar.q = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                hVar.r = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                hVar.s = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                hVar.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                in.swiggy.android.discovery.utils.cache.e.O(hVar, (in.swiggy.android.repositories.listing.d) w1Var.G7.get());
                in.swiggy.android.discovery.utils.cache.e.v(hVar, dagger.internal.b.a(w1Var.H7));
                in.swiggy.android.discovery.utils.cache.e.P(hVar, (dagger.b) w1Var.I7.f27364a);
            }
        }
        return this.A;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return i.activity_filters_v3;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity
    public final LayoutInflater E0() {
        String stringExtra;
        d0 d0Var;
        ThemeCategories themeCategories;
        BusinessLine businessLineN0 = N0();
        String strO0 = O0();
        try {
            stringExtra = getIntent().getStringExtra(CollectionLinkProcessor.THEME);
        } catch (Exception e2) {
            w.l("FiltersActivityV3", e2);
            stringExtra = null;
        }
        this.D = stringExtra;
        if ((Intrinsics.e(strO0, "explore") || Intrinsics.e(strO0, "search-pl")) && businessLineN0 == BusinessLine.Gifting) {
            businessLineN0 = BusinessLine.Food;
        }
        Application application = this.y;
        CommonAppApplication commonAppApplication = application instanceof CommonAppApplication ? (CommonAppApplication) application : null;
        if (commonAppApplication != null) {
            dagger.a aVar = commonAppApplication.L;
            if (aVar == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            d0Var = (d0) aVar.get();
        } else {
            d0Var = null;
        }
        a aVar2 = this.C;
        if (aVar2 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar2).a();
        if (businessLineN0 == BusinessLine.Dineout && d0Var != null && d0Var.i()) {
            themeCategories = ThemeCategories.THEME_DINEOUT_DARK;
        } else {
            String str = this.D;
            themeCategories = (str == null || !str.equalsIgnoreCase("gourmet_dark")) ? ThemeCategories.THEME_DEFAULT : ThemeCategories.THEME_GOURMET;
        }
        LayoutInflater layoutInflaterCloneInContext = getLayoutInflater().cloneInContext(new ContextThemeWrapper(this, in.swiggy.android.apputils.c.c(businessLineN0, strO0, d0Var, appTypeA, themeCategories)));
        layoutInflaterCloneInContext.getClass();
        return layoutInflaterCloneInContext;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity
    public final Transition J0() {
        return Transition.NO_ANIMATION;
    }

    public final BusinessLine N0() {
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                BusinessLine businessLine = (BusinessLine) getIntent().getSerializableExtra("businessLine", BusinessLine.class);
                return businessLine == null ? BusinessLine.Food : businessLine;
            }
            Serializable serializableExtra = getIntent().getSerializableExtra("businessLine");
            BusinessLine businessLine2 = serializableExtra instanceof BusinessLine ? (BusinessLine) serializableExtra : null;
            return businessLine2 == null ? BusinessLine.Food : businessLine2;
        } catch (Exception e2) {
            w.l("FiltersActivityV3", e2);
            return BusinessLine.Food;
        }
    }

    public final String O0() {
        try {
            return getIntent().getStringExtra("screenName");
        } catch (Exception e2) {
            w.l("FiltersActivityV3", e2);
            return null;
        }
    }

    public final ThemeType S0() {
        String str = this.D;
        if (str != null && str.equalsIgnoreCase("gourmet_dark")) {
            return ThemeType.GOURMET_DARK;
        }
        Application application = this.y;
        CommonAppApplication commonAppApplication = application instanceof CommonAppApplication ? (CommonAppApplication) application : null;
        if (commonAppApplication != null) {
            dagger.a aVar = commonAppApplication.L;
            if (aVar == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            d0 d0Var = (d0) aVar.get();
            if (d0Var != null) {
                ThemeType themeTypeE = d0Var.e(N0(), null, O0());
                if (themeTypeE != null) {
                    return themeTypeE;
                }
            }
        }
        return ThemeType.LIGHT;
    }

    @Override // android.app.Activity
    public final void finish() {
        z zVar = this.f57526l;
        zVar.getClass();
        ((in.swiggy.android.commonapp.databinding.e) zVar).w.a(new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 21));
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return in.swiggy.android.constants.h.a("FiltersActivityV3");
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        FrameLayout.LayoutParams layoutParams;
        super.onCreate(bundle);
        if (N0() == BusinessLine.Dineout) {
            z zVar = this.f57526l;
            zVar.getClass();
            in.swiggy.android.commonapp.databinding.e eVar = (in.swiggy.android.commonapp.databinding.e) zVar;
            Context context = eVar.J.getContext();
            context.getClass();
            int iL = in.swiggy.android.widget.instamart.grid.di.a.l(context, f.canvasSecondary);
            Drawable drawableMutate = eVar.D.getBackground().mutate();
            GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(iL);
            }
            eVar.y.setBackgroundColor(iL);
            eVar.K.setBackgroundColor(iL);
            eVar.E.setBackgroundColor(iL);
            eVar.F.setBackgroundColor(iL);
            eVar.x.setBackgroundColor(iL);
        }
        f0.b(this, S0() == ThemeType.DARK || S0() == ThemeType.GOURMET_DARK || S0() == ThemeType.DINEOUT_DARK);
        if (com.facebook.appevents.c.E(this)) {
            Integer numV = b0.V(getResources().getDisplayMetrics().widthPixels);
            if (numV != null) {
                int iIntValue = numV.intValue();
                z zVar2 = this.f57526l;
                in.swiggy.android.commonapp.databinding.e eVar2 = zVar2 instanceof in.swiggy.android.commonapp.databinding.e ? (in.swiggy.android.commonapp.databinding.e) zVar2 : null;
                if (eVar2 == null) {
                    return;
                }
                ConstraintLayout constraintLayout = eVar2.J;
                ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
                layoutParams = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
                if (layoutParams == null) {
                    return;
                }
                layoutParams.width = iIntValue;
                layoutParams.gravity = 81;
                constraintLayout.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ComponentCallbacks2 componentCallbacks2 = this.y;
        if ((componentCallbacks2 instanceof l ? (l) componentCallbacks2 : null) == null || !in.swiggy.android.discovery.viewmodels.l.z(getResources().getConfiguration().smallestScreenWidthDp)) {
            return;
        }
        z zVar3 = this.f57526l;
        in.swiggy.android.commonapp.databinding.e eVar3 = zVar3 instanceof in.swiggy.android.commonapp.databinding.e ? (in.swiggy.android.commonapp.databinding.e) zVar3 : null;
        if (eVar3 == null) {
            return;
        }
        ConstraintLayout constraintLayout2 = eVar3.J;
        ViewGroup.LayoutParams layoutParams3 = constraintLayout2.getLayoutParams();
        layoutParams = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams == null) {
            return;
        }
        layoutParams.width = in.swiggy.android.discovery.viewmodels.l.t(this);
        layoutParams.gravity = 81;
        constraintLayout2.setLayoutParams(layoutParams);
    }
}
