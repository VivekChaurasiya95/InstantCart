package androidx.camera.view;

import android.animation.ValueAnimator;
import android.os.RemoteException;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableFloat;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.x;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.categoryTab.TopNavigationTabBarV2;
import in.swiggy.android.commonapp.databinding.g4;
import in.swiggy.android.commonsui.viewpager.InstaDotPageIndicator;
import in.swiggy.android.discovery.views.EdgeFadedRevealLayout;
import in.swiggy.android.dls.filterchip.active.ActiveChip;
import in.swiggy.android.dodigitalmenu.view.ParentCategoryView;
import in.swiggy.android.mxn.feature.container.CardContainerWidget;
import in.swiggy.android.splashcommon.view.SwiggySplashImageView;
import in.swiggy.android.swiggylocation.animator.PolyLineAnimator;
import in.swiggy.android.track.views.CriticalCommsWidgetView;
import in.swiggy.android.track.views.SavingsFlipTextView;
import in.swiggy.android.view.appbar.CustomAppBarLayout;
import in.swiggy.android.widget.instamart.item.component.FullWidthHorizontalComponent;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2012a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i2) {
        this.f2012a = i2;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        CardView cardView;
        int i2 = this.f2012a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.instamart_widgets.di.b.s("ScreenFlashView", "animateToFullOpacity: value = " + ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ((o) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                x xVar = (x) obj;
                AsyncUpdates asyncUpdates = xVar.O;
                if (asyncUpdates == null) {
                    asyncUpdates = com.airbnb.lottie.d.f14273a;
                }
                if (asyncUpdates != AsyncUpdates.ENABLED) {
                    com.airbnb.lottie.model.layer.d dVar = xVar.r;
                    if (dVar != null) {
                        dVar.r(xVar.b.d());
                    }
                } else {
                    xVar.invalidateSelf();
                }
                break;
            case 2:
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) obj;
                int i3 = DefaultTimeBar.P;
                defaultTimeBar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                defaultTimeBar.invalidate(defaultTimeBar.f19328a);
                break;
            case 3:
                int i4 = TopNavigationTabBarV2.B;
                valueAnimator.getClass();
                in.swiggy.android.commonsui.view.r rVar = ((TopNavigationTabBarV2) obj).b;
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                rVar.setUpdateXPosition(((Float) animatedValue).floatValue());
                break;
            case 4:
                ((in.swiggy.android.commonsui.ui.view.e) obj).setAlpha(((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue());
                break;
            case 5:
                InstaDotPageIndicator instaDotPageIndicator = (InstaDotPageIndicator) obj;
                int i5 = InstaDotPageIndicator.p;
                int iIntValue = ((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue();
                if (instaDotPageIndicator.f33004h != iIntValue) {
                    instaDotPageIndicator.f33004h = iIntValue;
                    instaDotPageIndicator.invalidate();
                }
                break;
            case 6:
                valueAnimator.getClass();
                ObservableFloat observableFloat = ((in.swiggy.android.dash.timeline.list.viewModel.b) obj).f40985i;
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                observableFloat.f(((Float) animatedValue2).floatValue());
                break;
            case 7:
                in.swiggy.android.discovery.contextualtrigger.triggers.k kVar = (in.swiggy.android.discovery.contextualtrigger.triggers.k) obj;
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                animatedValue3.getClass();
                int iIntValue2 = ((Integer) animatedValue3).intValue();
                kVar.f41752k = iIntValue2;
                in.swiggy.android.discovery.contextualtrigger.triggers.d dVar2 = (in.swiggy.android.discovery.contextualtrigger.triggers.d) kVar.b.get();
                dVar2.f41727l = iIntValue2;
                dVar2.d();
                break;
            case 8:
                int i6 = EdgeFadedRevealLayout.f43322g;
                ((EdgeFadedRevealLayout) obj).setRadius(((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue());
                break;
            case 9:
                ActiveChip.l((ActiveChip) obj, valueAnimator);
                break;
            case 10:
                valueAnimator.getClass();
                ((in.swiggy.android.dochatbot.shimmer.c) obj).invalidateSelf();
                break;
            case 11:
                int i7 = ParentCategoryView.f46268j;
                float fFloatValue = 1.0f - ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                Function1 function1 = ((ParentCategoryView) obj).f46273f;
                if (function1 != null) {
                    function1.invoke(Float.valueOf(fFloatValue));
                }
                break;
            case 12:
                ((in.swiggy.android.dodigitalmenu.navigator.b) obj).invoke((Integer) com.appsflyer.internal.k.f(valueAnimator));
                break;
            case 13:
                ((ObservableFloat) ((androidx.browser.customtabs.d) obj).f899f).f((((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue() * (-1.0f)) + 1.0f);
                break;
            case 14:
                valueAnimator.getClass();
                g4 g4Var = ((in.swiggy.android.fragmentservices.impl.c) obj).f51553f;
                if (g4Var != null && (cardView = g4Var.z) != null) {
                    Object animatedValue4 = valueAnimator.getAnimatedValue();
                    Integer num = animatedValue4 instanceof Integer ? (Integer) animatedValue4 : null;
                    cardView.setCardBackgroundColor(num != null ? num.intValue() : 0);
                    break;
                }
                break;
            case 15:
                in.swiggy.android.mvvm.home.services.j jVar = (in.swiggy.android.mvvm.home.services.j) obj;
                int iIntValue3 = ((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue();
                jVar.B = iIntValue3;
                ((in.swiggy.android.discovery.contextualtrigger.triggers.d) jVar.b.get()).f(iIntValue3);
                break;
            case 16:
                TextView textView = (TextView) obj;
                int i8 = CardContainerWidget.x;
                textView.setTranslationY(((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue());
                textView.setAlpha(1.0f - valueAnimator.getAnimatedFraction());
                break;
            case 17:
                ((ConstraintLayout) obj).setTranslationY(((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue());
                break;
            case 18:
                Window window = (Window) obj;
                valueAnimator.getClass();
                if (window != null) {
                    Object animatedValue5 = valueAnimator.getAnimatedValue();
                    animatedValue5.getClass();
                    window.setStatusBarColor(((Integer) animatedValue5).intValue());
                }
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.android.commonsui.ui.view.n) obj).a(((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue());
                break;
            case 20:
                in.swiggy.android.searchcommons.tabs.n nVar = (in.swiggy.android.searchcommons.tabs.n) obj;
                valueAnimator.getClass();
                Object animatedValue6 = valueAnimator.getAnimatedValue();
                Float f2 = animatedValue6 instanceof Float ? (Float) animatedValue6 : null;
                float fFloatValue2 = f2 != null ? f2.floatValue() : 1.0f;
                nVar.r = fFloatValue2;
                nVar.m(fFloatValue2);
                break;
            case 21:
                valueAnimator.getClass();
                ObservableFloat observableFloat2 = ((in.swiggy.android.smart_filters.i) obj).q;
                Object animatedValue7 = valueAnimator.getAnimatedValue();
                animatedValue7.getClass();
                observableFloat2.f(((Float) animatedValue7).floatValue());
                break;
            case 22:
                ((SwiggySplashImageView) obj).setTranslationY(-((float) (Math.sin((((double) (((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue() * 3.0f)) * 3.141592653589793d) / 4.0d) * 420.0d)));
                break;
            case 23:
                ((LinearLayout) obj).setTranslationY(-((float) (Math.sin((((double) (((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue() * 3.0f)) * 3.141592653589793d) / 4.0d) * 420.0d)));
                break;
            case 24:
                PolyLineAnimator polyLineAnimator = (PolyLineAnimator) obj;
                valueAnimator.getClass();
                com.google.android.gms.maps.model.g gVar = polyLineAnimator.f64724c;
                List list = polyLineAnimator.f64723a;
                if (gVar != null && list != null) {
                    List list2 = list;
                    List listA = gVar.a();
                    listA.getClass();
                    int size = listA.size();
                    Object animatedValue8 = valueAnimator.getAnimatedValue();
                    animatedValue8.getClass();
                    int size2 = (list2.size() * ((Integer) animatedValue8).intValue()) / 100;
                    if (size < size2) {
                        listA.addAll(list2.subList(size, size2));
                        gVar.d(listA);
                    }
                    break;
                }
                break;
            case 25:
                in.swiggy.android.swiggylocation.location.a aVar = (in.swiggy.android.swiggylocation.location.a) obj;
                double dIntValue = (((double) ((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue()) / aVar.f64760f) * aVar.f64759e;
                com.google.android.gms.maps.model.c cVar = aVar.b;
                if (cVar != null) {
                    try {
                        cVar.f21301a.zzr(dIntValue);
                    } catch (RemoteException e2) {
                        com.google.android.exoplayer2.extractor.mp3.d.i(e2);
                        return;
                    }
                }
                break;
            case 26:
                in.swiggy.android.track.views.f fVar = (in.swiggy.android.track.views.f) obj;
                int i9 = CriticalCommsWidgetView.f67863k;
                fVar.f67909j = ((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue();
                fVar.invalidateSelf();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                SavingsFlipTextView savingsFlipTextView = (SavingsFlipTextView) obj;
                PathInterpolator pathInterpolator = SavingsFlipTextView.f67883k;
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams = savingsFlipTextView.getLayoutParams();
                Object animatedValue9 = valueAnimator.getAnimatedValue();
                animatedValue9.getClass();
                layoutParams.width = ((Integer) animatedValue9).intValue();
                savingsFlipTextView.requestLayout();
                break;
            case 28:
                int i10 = CustomAppBarLayout.o;
                valueAnimator.getClass();
                Object animatedValue10 = valueAnimator.getAnimatedValue();
                animatedValue10.getClass();
                ((Function1) obj).invoke(animatedValue10);
                break;
            default:
                int i11 = FullWidthHorizontalComponent.q;
                ((FullWidthHorizontalComponent) obj).s(((Float) com.appsflyer.internal.k.f(valueAnimator)).floatValue());
                break;
        }
    }
}
