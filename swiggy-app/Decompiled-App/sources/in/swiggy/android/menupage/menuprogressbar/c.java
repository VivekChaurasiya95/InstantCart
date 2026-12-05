package in.swiggy.android.menupage.menuprogressbar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.h1;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56336a = 0;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f56337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f56338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f56339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f56340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f56341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f56342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f56343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f56344j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f56345k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f56346l;

    public /* synthetic */ c(CircularProgressIndicator circularProgressIndicator, in.swiggy.android.mvvm.services.k kVar, CircularProgressIndicator circularProgressIndicator2, DLSLottieAnimationView dLSLottieAnimationView, DlsTextView dlsTextView, OfferNudgePresentationInfo offerNudgePresentationInfo, DlsTextView dlsTextView2, MenuFragmentV4 menuFragmentV4, String str, in.swiggy.android.analytics.interfaces.a aVar, SharedPreferences sharedPreferences) {
        this.b = circularProgressIndicator;
        this.f56338d = kVar;
        this.f56337c = circularProgressIndicator2;
        this.f56339e = dLSLottieAnimationView;
        this.f56340f = dlsTextView;
        this.f56342h = offerNudgePresentationInfo;
        this.f56341g = dlsTextView2;
        this.f56343i = menuFragmentV4;
        this.f56344j = str;
        this.f56345k = aVar;
        this.f56346l = sharedPreferences;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f56336a;
        Object obj = this.f56346l;
        Object obj2 = this.f56345k;
        Object obj3 = this.f56344j;
        Object obj4 = this.f56343i;
        Object obj5 = this.f56342h;
        Object obj6 = this.f56341g;
        Object obj7 = this.f56340f;
        Object obj8 = this.f56339e;
        Object obj9 = this.f56338d;
        Object obj10 = this.f56337c;
        Object obj11 = this.b;
        switch (i2) {
            case 0:
                CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) obj11;
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) obj9;
                CircularProgressIndicator circularProgressIndicator2 = (CircularProgressIndicator) obj10;
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) obj8;
                DlsTextView dlsTextView = (DlsTextView) obj7;
                OfferNudgePresentationInfo offerNudgePresentationInfo = (OfferNudgePresentationInfo) obj5;
                DlsTextView dlsTextView2 = (DlsTextView) obj6;
                MenuFragmentV4 menuFragmentV4 = (MenuFragmentV4) obj4;
                String str = (String) obj3;
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) obj2;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                ViewGroup.LayoutParams layoutParams = circularProgressIndicator.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginEnd(40);
                }
                u.g(circularProgressIndicator);
                circularProgressIndicator.setProgress(0);
                circularProgressIndicator.setTranslationX(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                circularProgressIndicator.setVisibility(0);
                circularProgressIndicator2.setVisibility(4);
                dLSLottieAnimationView.setAlpha(1.0f);
                dLSLottieAnimationView.setMaxProgress(1.0f);
                dLSLottieAnimationView.setMinProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                dLSLottieAnimationView.setProgress(1.0f);
                dLSLottieAnimationView.setVisibility(0);
                dlsTextView.setVisibility(0);
                String header = offerNudgePresentationInfo.getHeader();
                if (header == null) {
                    header = "";
                }
                u.k(dlsTextView, header, offerNudgePresentationInfo.getHeaderImage(), false);
                Property property = View.ALPHA;
                ObjectAnimator objectAnimatorC = j4.c(dlsTextView, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
                dlsTextView2.setVisibility(0);
                String subHeader = offerNudgePresentationInfo.getSubHeader();
                u.k(dlsTextView2, subHeader != null ? subHeader : "", offerNudgePresentationInfo.getSubheaderImage(), true);
                ObjectAnimator objectAnimatorC2 = j4.c(dlsTextView2, property, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, 250L);
                int progress = circularProgressIndicator.getProgress();
                Integer progress2 = offerNudgePresentationInfo.getProgress();
                long jD = u.d(progress, progress2 != null ? progress2.intValue() : 0);
                Integer progress3 = offerNudgePresentationInfo.getProgress();
                ObjectAnimator objectAnimatorH = u.h(circularProgressIndicator, progress3 != null ? progress3.intValue() : 0, jD);
                objectAnimatorH.setStartDelay(250L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorC).with(objectAnimatorC2).with(objectAnimatorH);
                animatorSet.start();
                animatorSet.addListener(new o(animatorSet, circularProgressIndicator2, menuFragmentV4, str, kVar, aVar, sharedPreferences, 2));
                break;
            default:
                p0 p0Var = (p0) obj11;
                in.swiggy.android.widget.discovery.facets.compose.t tVar = (in.swiggy.android.widget.discovery.facets.compose.t) obj10;
                in.swiggy.android.widget.discovery.facets.compose.s sVar = (in.swiggy.android.widget.discovery.facets.compose.s) obj9;
                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj8;
                d0 d0Var = (d0) obj7;
                List list = (List) obj6;
                Function1 function1 = (Function1) obj5;
                h1 h1Var = (h1) obj3;
                h1 h1Var2 = (h1) obj2;
                h1 h1Var3 = (h1) obj;
                if (((Boolean) ((Function0) ((h1) obj4).getValue()).invoke()).booleanValue() && ((p0) h1Var.getValue()) == p0Var && Intrinsics.e((in.swiggy.android.widget.discovery.facets.compose.t) h1Var2.getValue(), tVar)) {
                    if (sVar.f70725c != p0Var) {
                        sVar.f70725c = p0Var;
                    }
                    sVar.f70724a = false;
                    ((Function2) h1Var3.getValue()).invoke(discoveryFacetsRowType, in.swiggy.android.widget.discovery.facets.compose.q.k(d0Var, list));
                    function1.invoke(tVar);
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(p0 p0Var, in.swiggy.android.widget.discovery.facets.compose.t tVar, in.swiggy.android.widget.discovery.facets.compose.s sVar, DiscoveryFacetsRowType discoveryFacetsRowType, d0 d0Var, List list, Function1 function1, h1 h1Var, h1 h1Var2, h1 h1Var3, h1 h1Var4) {
        this.b = p0Var;
        this.f56337c = tVar;
        this.f56338d = sVar;
        this.f56339e = discoveryFacetsRowType;
        this.f56340f = d0Var;
        this.f56341g = list;
        this.f56342h = function1;
        this.f56343i = h1Var;
        this.f56344j = h1Var2;
        this.f56345k = h1Var3;
        this.f56346l = h1Var4;
    }
}
