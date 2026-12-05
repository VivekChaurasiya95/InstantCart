package in.swiggy.android.splashrevamped.helper;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.core.view.a1;
import androidx.databinding.h;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.food.pageviewmodels.m;
import in.swiggy.android.notificationkit.utils.j;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.i;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.track.v4.service.l;
import in.swiggy.android.track.views.SavingsFlipTextView;
import in.swiggy.android.view.appbar.CustomAppBarLayout;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.android.widget.instamart.item.component.OpenFullItemV3Component;
import in.swiggy.android.widget.instamart.item.component.reels.ImReelsPlayerView;
import in.swiggy.android.widget.instamart.item.component.reels.VideoReelItemComponent;
import in.swiggy.android.widget.multisizemxn.view.GridContainer;
import in.swiggy.android.widget_instamart_item.databinding.b0;
import in.swiggy.dls.common_component_kit.radialfilterwidget.arc.ArcLayoutManager;
import in.swiggy.dls.common_component_kit.radialfilterwidget.arc.ToggleCrossView;
import in.swiggy.dls.common_component_kit.radialfilterwidget.ui.RadialFiltersWidget;
import in.swiggy.dls.componentkit.basecrouton.models.a0;
import in.swiggy.dls.componentkit.basecrouton.models.z;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonsHalfCard;
import in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.PayModalOfferWidget;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.SlaTextSwitcher;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.models.n;
import in.swiggy.dls.componentkit.tabs.TabsComponent;
import in.swiggy.dls.componentkit.tabs.k;
import in.swiggy.dls.do_component_kit.databinding.e1;
import in.swiggy.dls.do_component_kit.digitalMenuMasthead.ui.DoMenuMastheadView;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferPanelV2;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferPanelV3;
import in.swiggy.dls.do_component_kit.vouchercard.ui.DetailHalfCardView;
import in.swiggy.dls.im.componentkit.items.u;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.s;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64639a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f64640c;

    public /* synthetic */ e(in.swiggy.android.swiggylynx.webviewclient.e eVar, WebView webView, WebResourceRequest webResourceRequest) {
        this.f64639a = 2;
        this.b = eVar;
        this.f64640c = webResourceRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GridContainer gridContainerI;
        in.swiggy.android.widget.stackedDiscovery.databinding.c cVar;
        ViewStub viewStub;
        b0 b0Var;
        MotionLayout motionLayout;
        View view;
        int i2 = this.f64639a;
        int i3 = 25;
        Object objInvoke = null;
        objInvoke = null;
        int i4 = 0;
        Object obj = this.f64640c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                try {
                    ((g) obj2).e((in.swiggy.android.splash_revamped.databinding.a) obj);
                    return;
                } catch (Exception e2) {
                    w.l("SplashTransitionHelper", e2);
                    return;
                }
            case 1:
                InputMethodManager inputMethodManager = (InputMethodManager) obj2;
                i iVar = (i) obj;
                if (inputMethodManager == null || !inputMethodManager.isAcceptingText()) {
                    WebView webView = iVar.f65761h;
                    if (webView != null) {
                        webView.requestFocus();
                    }
                    if (inputMethodManager != null) {
                        inputMethodManager.toggleSoftInput(1, 0);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((in.swiggy.android.swiggylynx.webviewclient.e) obj2).l((WebResourceRequest) obj, null);
                return;
            case 3:
                View view2 = (View) obj2;
                ViewPager2 viewPager2 = (ViewPager2) obj;
                view2.measure(View.MeasureSpec.makeMeasureSpec(view2.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = view2.getMeasuredHeight();
                if (viewPager2.getLayoutParams().height != measuredHeight) {
                    viewPager2.getLayoutParams().height = measuredHeight;
                    viewPager2.requestLayout();
                    return;
                }
                return;
            case 4:
                Function0 function0 = (Function0) obj;
                if (((l) obj2).p()) {
                    function0.invoke();
                    return;
                }
                return;
            case 5:
                ComposeView composeView = (ComposeView) obj2;
                composeView.e();
                ViewGroup viewGroup = (ViewGroup) ((View) obj).getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(composeView);
                }
                in.swiggy.android.commons.utils.c.f31944c = null;
                return;
            case 6:
                SavingsFlipTextView savingsFlipTextView = (SavingsFlipTextView) obj2;
                DlsTextView dlsTextView = (DlsTextView) obj;
                savingsFlipTextView.f67892j = null;
                int iIndexOfChild = savingsFlipTextView.indexOfChild(dlsTextView);
                if (iIndexOfChild >= 0) {
                    savingsFlipTextView.setDisplayedChild(iIndexOfChild);
                    dlsTextView.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    dlsTextView.setAlpha(1.0f);
                }
                savingsFlipTextView.d(true);
                return;
            case 7:
                CustomAppBarLayout customAppBarLayout = (CustomAppBarLayout) obj2;
                float bottom = customAppBarLayout.getBottom() + customAppBarLayout.f68189d;
                ViewGroup viewGroup2 = ((CustomAppBarLayout.CustomAppBarLayoutBehavior) obj).b;
                if (viewGroup2 != null) {
                    viewGroup2.setTranslationY(bottom);
                }
                Function1<Integer, Unit> onContentContainerTranslationYChanged = customAppBarLayout.getOnContentContainerTranslationYChanged();
                if (onContentContainerTranslationYChanged != null) {
                    onContentContainerTranslationYChanged.invoke(Integer.valueOf((int) bottom));
                    return;
                }
                return;
            case 8:
                ((LottieAnimationView) obj2).j();
                ((in.swiggy.android.view.filtergroup.e) obj).f68220e.L();
                return;
            case 9:
                OpenFullItemV3Component.p((OpenFullItemV3Component) obj2, (u) obj);
                return;
            case 10:
                AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = VideoReelItemComponent.f74019i;
                Context context = ((ImReelsPlayerView) obj).getContext();
                context.getClass();
                ((Function1) obj2).invoke(context);
                return;
            case 11:
                in.swiggy.android.widget.menu.reorder.compose.factory.d dVar = (in.swiggy.android.widget.menu.reorder.compose.factory.d) obj2;
                String str = dVar.f75772m;
                String str2 = ((MenuItem) obj).mId;
                if (str2 == null) {
                    str2 = "";
                }
                if (Intrinsics.e(str, str2)) {
                    dVar.f75772m = null;
                    return;
                }
                return;
            case 12:
                j jVar = (j) obj2;
                Rect rect = (Rect) obj;
                ViewGroup viewGroup3 = (ViewGroup) jVar.b;
                if (viewGroup3.getChildCount() == 0 || (gridContainerI = j.i(viewGroup3)) == null) {
                    return;
                }
                int childCount = gridContainerI.getChildCount();
                while (i4 < childCount) {
                    View childAt = gridContainerI.getChildAt(i4);
                    childAt.getClass();
                    Rect rect2 = new Rect();
                    childAt.getLocalVisibleRect(rect2);
                    w.e("StaggeredGridWidgetViewModel", "child: " + rect2);
                    int i5 = rect2.left;
                    int i6 = rect2.top;
                    int width = childAt.getWidth() + i5;
                    int height = childAt.getHeight() + i6;
                    if (rect.contains(i5, i6) || rect.contains(width, height)) {
                        ((in.swiggy.android.dash.timeline.list.viewModel.l) jVar.f60455c).b(i4);
                    }
                    i4++;
                }
                return;
            case 13:
                in.swiggy.android.widget.primaryfilters.b bVar = (in.swiggy.android.widget.primaryfilters.b) obj;
                Iterator it = ((ArrayList) obj2).iterator();
                while (it.hasNext()) {
                    ((in.swiggy.android.widget.primaryfilters.internal.c) it.next()).W1.f(false);
                }
                m mVar = bVar.x;
                if (mVar != null) {
                    mVar.invoke();
                    return;
                }
                return;
            case 14:
                ViewGroup viewGroup4 = (ViewGroup) obj2;
                Object tag = viewGroup4.getTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_preinflate_runnable);
                Object obj3 = ((Ref$ObjectRef) obj).f87429a;
                if (obj3 == null) {
                    Intrinsics.l("preInflation");
                    throw null;
                }
                if (tag != ((Runnable) obj3)) {
                    return;
                }
                viewGroup4.setTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_preinflate_runnable, null);
                if (viewGroup4.isAttachedToWindow()) {
                    Object tag2 = viewGroup4.getTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_stubs_inflated);
                    Boolean bool = Boolean.TRUE;
                    if (Intrinsics.e(tag2, bool) || (cVar = (in.swiggy.android.widget.stackedDiscovery.databinding.c) h.c(viewGroup4)) == null) {
                        return;
                    }
                    androidx.compose.runtime.internal.b bVar2 = cVar.I;
                    if (!bVar2.m() && (viewStub = (ViewStub) bVar2.f6552a) != null) {
                        viewStub.inflate();
                    }
                    if (bVar2.m()) {
                        viewGroup4.setTag(in.swiggy.android.widget.stackedDiscovery.b.tag_stacked_discovery_stubs_inflated, bool);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ToggleCrossView.c((ToggleCrossView) obj2, (ToggleCrossView.IconState) obj);
                return;
            case 16:
                ArcLayoutManager arcLayoutManager = (ArcLayoutManager) obj;
                in.swiggy.android.dinersone.dineoutHalfCard.e eVar = ((RadialFiltersWidget) obj2).f79751e;
                arcLayoutManager.D0(eVar != null ? ((ArrayList) eVar.f41545f).size() / 2 : 0);
                return;
            case 17:
                int i7 = CroutonsHalfCard.f80194m;
                ((CroutonsHalfCard) obj2).p(((z) obj).f80179f);
                return;
            case 18:
                ((CroutonsHalfCard) obj2).f80199f = false;
                ((Function0) obj).invoke();
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                int i8 = CroutonsHalfCard.f80194m;
                ((CroutonsHalfCard) obj2).p((a0) obj);
                return;
            case 20:
                PayModalOfferWidget.q((PayModalOfferWidget) obj2, (in.swiggy.dls.common_component_kit.model.u) obj);
                return;
            case 21:
                OrderTrackingStatusCardView orderTrackingStatusCardView = (OrderTrackingStatusCardView) obj2;
                n nVar = (n) obj;
                b0 b0Var2 = orderTrackingStatusCardView.G;
                if (b0Var2 != null && (motionLayout = (MotionLayout) b0Var2.f79033j) != null) {
                    in.swiggy.android.widget.multisizemxn.item.e eVar2 = new in.swiggy.android.widget.multisizemxn.item.e(orderTrackingStatusCardView, 9);
                    motionLayout.q(1.0f);
                    motionLayout.p0 = eVar2;
                }
                String str3 = nVar.f81345e;
                String str4 = nVar.f81344d;
                Integer intOrNull = str3 != null ? StringsKt.toIntOrNull(str3) : null;
                Integer intOrNull2 = StringsKt.toIntOrNull(str4);
                j0 j0Var = new j0(orderTrackingStatusCardView, i3);
                if (intOrNull != null && intOrNull2 != null) {
                    objInvoke = j0Var.invoke(intOrNull, intOrNull2);
                }
                if (((Unit) objInvoke) != null || (b0Var = orderTrackingStatusCardView.G) == null) {
                    return;
                }
                ((SlaTextSwitcher) b0Var.f79028e).setCurrentText(str4);
                return;
            case 22:
                TabsComponent tabsComponent = (TabsComponent) obj2;
                in.swiggy.dls.componentkit.tabs.h hVar = (in.swiggy.dls.componentkit.tabs.h) obj;
                in.swiggy.android.dls.databinding.e eVar3 = tabsComponent.f82115d;
                in.swiggy.dls.componentkit.tabs.h hVar2 = tabsComponent.f82118g;
                if (hVar2 == null || !hVar2.f82141e) {
                    w1 w1VarL = ((RecyclerView) eVar3.f44985d).L(0);
                    view = w1VarL != null ? w1VarL.f11577a : null;
                } else {
                    a1 a1Var = new a1((RecyclerView) eVar3.f44985d);
                    int i9 = tabsComponent.f82114c;
                    Integer numValueOf = Integer.valueOf(i9);
                    if (i9 < 0) {
                        numValueOf = null;
                    }
                    view = (View) s.e(a1Var, numValueOf != null ? numValueOf.intValue() : 0);
                }
                if (view != null) {
                    MaterialCardView materialCardView = (MaterialCardView) eVar3.f44986e;
                    materialCardView.setVisibility(4);
                    ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
                    if (layoutParams == null) {
                        com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        return;
                    }
                    layoutParams.width = view.getWidth();
                    materialCardView.setLayoutParams(layoutParams);
                    tabsComponent.b = view;
                    view.setX(view.getX());
                    View viewFindViewById = view.findViewById(in.swiggy.dls.componentkit.g.sliding_strip);
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(0);
                    }
                }
                if (tabsComponent.f82114c != -1) {
                    v0 adapter = ((RecyclerView) eVar3.f44985d).getAdapter();
                    in.swiggy.dls.componentkit.tabs.n nVar2 = adapter instanceof in.swiggy.dls.componentkit.tabs.n ? (in.swiggy.dls.componentkit.tabs.n) adapter : null;
                    if (nVar2 != null) {
                        ((k) nVar2.f82164d.get(tabsComponent.f82114c)).b().invoke();
                    }
                }
                tabsComponent.m((RecyclerView) eVar3.f44985d, hVar);
                return;
            case 23:
                View view3 = (View) obj2;
                view3.requestFocus();
                view3.announceForAccessibility(view3.getContentDescription());
                view3.sendAccessibilityEvent(8);
                view3.postDelayed(new com.swiggy.android.dw.renderer.view.utils.video.a((View) obj, i3), 1000L);
                return;
            case 24:
                DoMenuMastheadView doMenuMastheadView = (DoMenuMastheadView) obj2;
                in.swiggy.dls.common_component_kit.model.j jVar2 = (in.swiggy.dls.common_component_kit.model.j) obj;
                int i10 = DoMenuMastheadView.f82683d;
                int width2 = doMenuMastheadView.getWidth();
                e1 e1Var = doMenuMastheadView.f82684a;
                if (width2 <= 0) {
                    width2 = e1Var.z.getMeasuredWidth();
                }
                if (width2 > 0) {
                    int i11 = (width2 * 3) / 5;
                    in.swiggy.android.dls.imageloading.e eVar4 = jVar2.f79654d;
                    ShapeableImageView shapeableImageView = e1Var.z;
                    shapeableImageView.getClass();
                    in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(doMenuMastheadView, 16);
                    String str5 = eVar4 != null ? eVar4.f45173a : null;
                    if (str5 == null || !(!StringsKt.T(str5))) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams2 = shapeableImageView.getLayoutParams();
                    if (width2 == -1) {
                        width2 = -2;
                    }
                    layoutParams2.width = width2;
                    layoutParams2.height = i11;
                    shapeableImageView.setLayoutParams(layoutParams2);
                    eVar4.f45174c.a(eVar4.b.b(-1, -1, eVar4.f45173a), shapeableImageView, gVar);
                    return;
                }
                return;
            case 25:
                androidx.recyclerview.widget.b0 b0Var3 = (androidx.recyclerview.widget.b0) obj;
                in.swiggy.dls.do_component_kit.databinding.j0 j0Var2 = ((in.swiggy.dls.do_component_kit.dineout.rdp.ui.a) obj2).u;
                if (j0Var2.w.getLineCount() > 1) {
                    j0Var2.w.setPadding(0, 0, 0, j0Var2.f10142e.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_8dp));
                } else {
                    j0Var2.w.setPadding(0, 0, 0, j0Var2.f10142e.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp));
                }
                j0Var2.f10142e.setLayoutParams(b0Var3);
                return;
            case 26:
                OfferPanelV2.a((OfferPanelV2) obj2, (in.swiggy.dls.common_component_kit.model.u) obj);
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                OfferPanelV3.c((OfferPanelV3) obj2, (in.swiggy.dls.common_component_kit.model.u) obj);
                return;
            case 28:
                in.swiggy.android.dls.databinding.h hVar3 = (in.swiggy.android.dls.databinding.h) obj2;
                DetailHalfCardView detailHalfCardView = (DetailHalfCardView) obj;
                int i12 = DetailHalfCardView.t;
                if (((DlsTextView) hVar3.b).getLayout() == null) {
                    ((DlsTextView) hVar3.b).post(new in.swiggy.dls.do_component_kit.vouchercard.ui.c(detailHalfCardView, i4));
                    return;
                } else {
                    detailHalfCardView.s();
                    return;
                }
            default:
                DlsTextView dlsTextView2 = (DlsTextView) obj2;
                dlsTextView2.setText((CharSequence) obj);
                dlsTextView2.animate().alpha(1.0f).setDuration(100L).start();
                return;
        }
    }

    public /* synthetic */ e(int i2, Object obj, Object obj2) {
        this.f64639a = i2;
        this.b = obj;
        this.f64640c = obj2;
    }
}
