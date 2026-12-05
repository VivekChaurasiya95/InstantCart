package androidx.camera.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.pager.h0;
import androidx.databinding.ObservableBoolean;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.clusterwidget.ClusterWidget;
import in.swiggy.android.commonapp.databinding.c2;
import in.swiggy.android.dish.views.CustomClockView;
import in.swiggy.android.dls.filterchip.dropdown.DropdownChip;
import in.swiggy.android.dls.filterchip.inline.CompactInlineChip;
import in.swiggy.android.dls.filterchip.inline.InlineChip;
import in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment;
import in.swiggy.android.feature.search.v;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.instamartcommons.blockingloader.ImBlockingLoaderActivity;
import in.swiggy.android.menu.header.q0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.PayModalOfferWidget;
import in.swiggy.dls.componentkit.databinding.m2;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2015a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n(Object obj, int i2) {
        this.f2015a = i2;
        this.b = obj;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f2015a;
        Object obj = this.b;
        switch (i2) {
            case 2:
                animator.getClass();
                break;
            case 3:
                animator.getClass();
                ((in.swiggy.android.discovery.category.h) obj).R = null;
                break;
            case 5:
                in.swiggy.android.dish.customisation.viewmodels.d dVar = (in.swiggy.android.dish.customisation.viewmodels.d) obj;
                dVar.C.f("");
                dVar.z.f(false);
                dVar.A.f(false);
                break;
            case 11:
                animator.getClass();
                break;
            case 12:
                animator.getClass();
                break;
            case 13:
                animator.getClass();
                break;
            case 17:
                animator.getClass();
                break;
            case 18:
                animator.getClass();
                ImBlockingLoaderActivity.U0((ImBlockingLoaderActivity) obj);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                animator.getClass();
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i2 = this.f2015a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.instamart_widgets.di.b.s("ScreenFlashView", "ScreenFlash#apply: onAnimationEnd");
                ((androidx.activity.o) obj).run();
                return;
            case 1:
                return;
            case 2:
                animator.getClass();
                ((in.swiggy.android.commonsui.viewpager.e) obj).a();
                return;
            case 3:
                animator.getClass();
                ((in.swiggy.android.discovery.category.h) obj).R = null;
                return;
            case 4:
                ((in.swiggy.android.discovery.utils.s) obj).f43225d.f(false);
                return;
            case 5:
                ((in.swiggy.android.dish.customisation.viewmodels.d) obj).Z3();
                return;
            case 6:
                CustomClockView customClockView = (CustomClockView) obj;
                customClockView.f43859e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                customClockView.setVisibility(4);
                customClockView.invalidate();
                return;
            case 7:
                ((DropdownChip) obj).f45041d = null;
                return;
            case 8:
                in.swiggy.android.dls.filterchip.inline.f fVar = (in.swiggy.android.dls.filterchip.inline.f) obj;
                fVar.f45117j = false;
                fVar.invalidateSelf();
                return;
            case 9:
                CompactInlineChip compactInlineChip = (CompactInlineChip) obj;
                compactInlineChip.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b.setVisibility(8);
                AppCompatImageView appCompatImageView = compactInlineChip.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().b;
                ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                } else {
                    layoutParams.width = 0;
                    appCompatImageView.setLayoutParams(layoutParams);
                    return;
                }
            case 10:
                InlineChip inlineChip = (InlineChip) obj;
                inlineChip.E = false;
                inlineChip.invalidate();
                Function0 function0 = inlineChip.F;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 11:
                animator.getClass();
                ObservableBoolean observableBoolean = ((in.swiggy.android.feature.dbbpopup.view.viewmodel.j) obj).z;
                observableBoolean.f(true);
                observableBoolean.b();
                return;
            case 12:
                animator.getClass();
                ObservableBoolean observableBoolean2 = ((in.swiggy.android.feature.dbbpopup.view.viewmodel.k) obj).y;
                observableBoolean2.f(false);
                observableBoolean2.b();
                return;
            case 13:
                animator.getClass();
                ((in.swiggy.android.feature.dineout.overlay.c) obj).f(Boolean.TRUE);
                return;
            case 14:
                FloatingVideoFragment floatingVideoFragment = (FloatingVideoFragment) obj;
                floatingVideoFragment.Q1();
                com.google.android.exoplayer2.r rVar = floatingVideoFragment.P;
                if (rVar != null) {
                    rVar.v(true);
                    return;
                } else {
                    Intrinsics.l("player");
                    throw null;
                }
            case 15:
                ((in.swiggy.address.v5.ui.map.j) obj).invoke();
                return;
            case 16:
                ((v) ((SearchFragment) obj).u1()).d5().R.f(in.swiggy.android.commonapp_kit.c.im_search_bar_bg);
                return;
            case 17:
                animator.getClass();
                View view = ((c2) obj).T;
                if (view.getHeight() > 0) {
                    view.getClass();
                    view.setVisibility(0);
                    return;
                }
                return;
            case 18:
                animator.getClass();
                ImBlockingLoaderActivity.U0((ImBlockingLoaderActivity) obj);
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                animator.getClass();
                ((q0) obj).n = true;
                return;
            case 20:
                ((in.swiggy.dls.im.componentkit.items.tooltip.c) obj).setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return;
            case 21:
                ((in.swiggy.android.searchcommons.tabs.n) obj).i();
                return;
            case 22:
                ((in.swiggy.android.track.v4.service.l) obj).p();
                return;
            case 23:
                Handler handler = in.swiggy.dls.componentkit.addressSelector.c.f79935a;
                Pair pairA = in.swiggy.dls.componentkit.addressSelector.c.a((LinearLayout) obj, 1.05f);
                AnimatorSet animatorSet = (AnimatorSet) pairA.f87263a;
                AnimatorSet animatorSet2 = (AnimatorSet) pairA.b;
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playSequentially(animatorSet, animatorSet2);
                animatorSet3.setDuration(200L);
                animatorSet3.start();
                return;
            case 24:
                return;
            case 25:
                ((h0) obj).invoke();
                return;
            case 26:
                ((h0) obj).invoke();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((h0) obj).invoke();
                return;
            case 28:
                ((in.swiggy.dls.im.componentkit.items.q) obj).invoke();
                return;
            default:
                return;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        switch (this.f2015a) {
            case 2:
                animator.getClass();
                break;
            case 3:
                animator.getClass();
                break;
            case 10:
                Function0 function0 = ((InlineChip) this.b).G;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 11:
                animator.getClass();
                break;
            case 12:
                animator.getClass();
                break;
            case 13:
                animator.getClass();
                break;
            case 17:
                animator.getClass();
                break;
            case 18:
                animator.getClass();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                animator.getClass();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x009f  */
    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        in.swiggy.android.feature.dineout.overlay.a aVar;
        String impressionObjectName;
        String strS;
        String value;
        String context;
        Integer position;
        int i2 = this.f2015a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                break;
            case 1:
                ClusterWidget clusterWidget = (ClusterWidget) obj;
                clusterWidget.setVisibility(0);
                clusterWidget.setAlpha(1.0f);
                break;
            case 2:
                animator.getClass();
                break;
            case 3:
                animator.getClass();
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                break;
            case 8:
                ((in.swiggy.android.dls.filterchip.inline.f) obj).f45117j = true;
                break;
            case 9:
                break;
            case 10:
                ((InlineChip) obj).E = true;
                break;
            case 11:
                animator.getClass();
                break;
            case 12:
                animator.getClass();
                break;
            case 13:
                animator.getClass();
                in.swiggy.android.feature.dineout.overlay.c cVar = (in.swiggy.android.feature.dineout.overlay.c) obj;
                in.swiggy.android.analytics.interfaces.a aVar2 = cVar.f48573e;
                cVar.r = true;
                kotlinx.coroutines.flow.q0 q0Var = cVar.f48579k;
                Boolean bool = Boolean.TRUE;
                q0Var.getClass();
                q0Var.l(null, bool);
                if (!cVar.y && (aVar = cVar.x) != null) {
                    AnalyticsData analyticsData = aVar.f48567f;
                    if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
                        impressionObjectName = "impression-image-card-item";
                    } else {
                        if (StringsKt.T(impressionObjectName)) {
                            impressionObjectName = null;
                        }
                        if (impressionObjectName == null) {
                            impressionObjectName = "impression-image-card-item";
                        }
                    }
                    if (analyticsData == null || (strS = analyticsData.getScreenName()) == null) {
                        strS = cVar.f48570a.s();
                    } else {
                        if (StringsKt.T(strS)) {
                            strS = null;
                        }
                        if (strS == null) {
                            strS = cVar.f48570a.s();
                        }
                    }
                    if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                        value = aVar.b;
                    } else {
                        if (StringsKt.T(value)) {
                            value = null;
                        }
                        if (value == null) {
                            value = aVar.b;
                        }
                    }
                    if (analyticsData == null || (context = analyticsData.getContext()) == null) {
                        context = "";
                    }
                    int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue() + 1;
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    String str = cVar.w;
                    String str2 = aVar.f48568g;
                    Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
                    aVar3.getClass();
                    aVar2.a(aVar2.s(strS, impressionObjectName, value, iIntValue, context, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str, str2, extraData)));
                    cVar.y = true;
                }
                in.swiggy.android.discovery.pageviewmodels.d dVar = cVar.C;
                if (dVar != null) {
                    dVar.invoke();
                }
                break;
            case 14:
            case 15:
            case 16:
                break;
            case 17:
                animator.getClass();
                break;
            case 18:
                animator.getClass();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                animator.getClass();
                q0 q0Var2 = (q0) obj;
                if (q0Var2.n) {
                    q0Var2.f55993m.f(Boolean.TRUE);
                    q0Var2.o.f(Float.valueOf(100.0f));
                }
                break;
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            case 24:
                ((PayModalOfferWidget) obj).b.A.setVisibility(0);
                break;
            case 25:
            case 26:
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
            case 28:
                break;
            default:
                ((m2) obj).f80592a.setVisibility(0);
                break;
        }
    }

    private final void A(Animator animator) {
    }

    private final void B(Animator animator) {
    }

    private final void C(Animator animator) {
    }

    private final void D(Animator animator) {
    }

    private final void E(Animator animator) {
    }

    private final void F(Animator animator) {
    }

    private final void G(Animator animator) {
    }

    private final void H(Animator animator) {
    }

    private final void I(Animator animator) {
    }

    private final void J(Animator animator) {
    }

    private final void K(Animator animator) {
    }

    private final void L(Animator animator) {
    }

    private final void M(Animator animator) {
    }

    private final void N(Animator animator) {
    }

    private final void O(Animator animator) {
    }

    private final void P(Animator animator) {
    }

    private final void Q(Animator animator) {
    }

    private final void R(Animator animator) {
    }

    private final void S(Animator animator) {
    }

    private final void T(Animator animator) {
    }

    private final void U(Animator animator) {
    }

    private final void V(Animator animator) {
    }

    private final void W(Animator animator) {
    }

    private final void X(Animator animator) {
    }

    private final void Y(Animator animator) {
    }

    private final void Z(Animator animator) {
    }

    private final void a(Animator animator) {
    }

    private final void a0(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void b0(Animator animator) {
    }

    private final void c(Animator animator) {
    }

    private final void c0(Animator animator) {
    }

    private final void d(Animator animator) {
    }

    private final void d0(Animator animator) {
    }

    private final void e(Animator animator) {
    }

    private final void e0(Animator animator) {
    }

    private final void f(Animator animator) {
    }

    private final void f0(Animator animator) {
    }

    private final void g(Animator animator) {
    }

    private final void g0(Animator animator) {
    }

    private final void h(Animator animator) {
    }

    private final void h0(Animator animator) {
    }

    private final void i(Animator animator) {
    }

    private final void i0(Animator animator) {
    }

    private final void j(Animator animator) {
    }

    private final void j0(Animator animator) {
    }

    private final void k(Animator animator) {
    }

    private final void l(Animator animator) {
    }

    private final void m(Animator animator) {
    }

    private final void n(Animator animator) {
    }

    private final void o(Animator animator) {
    }

    private final void p(Animator animator) {
    }

    private final void q(Animator animator) {
    }

    private final void r(Animator animator) {
    }

    private final void s(Animator animator) {
    }

    private final void t(Animator animator) {
    }

    private final void u(Animator animator) {
    }

    private final void v(Animator animator) {
    }

    private final void w(Animator animator) {
    }

    private final void x(Animator animator) {
    }

    private final void y(Animator animator) {
    }

    private final void z(Animator animator) {
    }
}
