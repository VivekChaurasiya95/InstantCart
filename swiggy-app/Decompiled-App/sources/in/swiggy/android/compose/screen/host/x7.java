package in.swiggy.android.compose.screen.host;

import android.app.Dialog;
import android.content.SharedPreferences;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.instamart_tooltip_kit.FinalPriceTooltipConfig;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class x7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f35866a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f35867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f35868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dagger.j7 f35869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f35871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.instamart_tooltip_kit.e1 f35872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f35873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f35874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u7 f35875k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f35876l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FragmentManager f35877m;
    public final Set n;
    public boolean o;
    public boolean p;
    public final w7 q;
    public boolean r;
    public final v7 s;

    public x7(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.dagger.j7 j7Var, String str) {
        kotlinx.coroutines.w1 w1VarD = kotlinx.coroutines.n.d();
        kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
        androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a));
        this.f35866a = sharedPreferences;
        this.b = iFeatureFlags;
        this.f35867c = kVar;
        this.f35868d = jVar;
        this.f35869e = j7Var;
        this.f35870f = str;
        this.f35871g = qVarA;
        this.f35872h = new in.swiggy.android.instamart_tooltip_kit.e1(sharedPreferences, iFeatureFlags);
        this.f35873i = LazyKt.lazy(new i2(this, 3));
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        setNewSetFromMap.getClass();
        this.n = setNewSetFromMap;
        this.q = new w7(this, 0);
        this.s = new v7(this);
    }

    public final ToolTipTargetData a(View view, u7 u7Var) {
        ToolTipType toolTipType = ToolTipType.FINAL_PRICE;
        String str = u7Var.f35697a;
        FinalPriceTooltipConfig finalPriceTooltipConfig = (FinalPriceTooltipConfig) this.f35873i.getF87262a();
        lc lcVar = new lc(6, this, u7Var);
        String str2 = u7Var.f35698c;
        if (StringsKt.T(str2)) {
            str2 = this.f35870f;
        }
        ToolTipTargetData toolTipTargetData = new ToolTipTargetData(toolTipType, str, "", finalPriceTooltipConfig, lcVar, null, new AnalyticsData(str2, "-", "-", "impression-filter-tooltip", "click-filter-tooltip", null, null, null, 224, null), null, false, 416);
        toolTipTargetData.e(view);
        return toolTipTargetData;
    }

    public final void b() {
        if (this.f35876l == null) {
            return;
        }
        this.f35876l = null;
        Fragment fragmentFindFragmentByTag = this.f35869e.f39813a.getSupportFragmentManager().findFragmentByTag(TooltipHighlightFragment.C0);
        TooltipHighlightFragment tooltipHighlightFragment = fragmentFindFragmentByTag instanceof TooltipHighlightFragment ? (TooltipHighlightFragment) fragmentFindFragmentByTag : null;
        if (tooltipHighlightFragment != null) {
            tooltipHighlightFragment.dismissAllowingStateLoss();
        }
    }

    public final void c(boolean z) {
        if (this.o == z) {
            return;
        }
        this.o = z;
        kotlinx.coroutines.d0 d0Var = this.f35871g;
        if (!z) {
            kotlinx.coroutines.n.w(d0Var, null, null, new MealTooltipCoordinator$scheduleIdleShow$1(this, null), 3);
        } else {
            kotlinx.coroutines.n.j(d0Var.getCoroutineContext());
            b();
        }
    }

    public final void d() {
        View view;
        u7 u7Var;
        Dialog dialog;
        if (this.r || this.o || this.p || (view = this.f35874j) == null || (u7Var = this.f35875k) == null || !view.isShown() || !view.hasWindowFocus()) {
            return;
        }
        FragmentManager fragmentManager = this.f35877m;
        if (fragmentManager != null) {
            List<Fragment> fragments = fragmentManager.getFragments();
            fragments.getClass();
            List<Fragment> list = fragments;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (Fragment fragment : list) {
                    if (fragment instanceof DialogFragment) {
                        DialogFragment dialogFragment = (DialogFragment) fragment;
                        if (dialogFragment.getShowsDialog() && dialogFragment.getView() != null && ((dialog = dialogFragment.getDialog()) == null || dialog.isShowing())) {
                            this.f35869e.getClass();
                            if (!Intrinsics.e(fragment.getTag(), TooltipHighlightFragment.C0)) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        ToolTipTargetData toolTipTargetDataA = a(view, u7Var);
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
        in.swiggy.android.instamart_tooltip_kit.u.C(toolTipTargetDataA, new t7(0, this, u7Var), this.f35866a, this.b);
    }
}
