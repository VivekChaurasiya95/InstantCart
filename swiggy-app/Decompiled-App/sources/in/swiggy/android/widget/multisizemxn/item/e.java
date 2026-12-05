package in.swiggy.android.widget.multisizemxn.item;

import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Handler;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.qa;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.dls.common_component_kit.view.SemiCircleBackgroundView;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonView;
import in.swiggy.dls.componentkit.databinding.s2;
import in.swiggy.dls.componentkit.deals.DealInfoCard;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import in.swiggy.dls.componentkit.restaurantcard.RestaurantCardItem;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantListItem;
import in.swiggy.dls.componentkit.scenes.CountDownTimerComponent;
import in.swiggy.dls.componentkit.tabs.TabsComponentV2;
import in.swiggy.dls.componentkit.transitioningsearchbar.views.TransitioningSearchBar;
import in.swiggy.dls.componentkit.view.scratchView.ui.DlsCkScratchView;
import in.swiggy.dls.do_component_kit.aireviewsummary.ui.AIReviewSummaryWidget;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.BuyDealOfferWidget;
import in.swiggy.dls.do_component_kit.databinding.i1;
import in.swiggy.dls.do_component_kit.dineout.rdp.ui.DineoutRestaurantHighlightWidgetV2;
import in.swiggy.dls.im.componentkit.image.ZoomableImageView;
import in.swiggy.dls.im.componentkit.items.selectButton.SelectableButton;
import in.swiggy.swiggylytics.core.impl.SwiggylyticsCore;
import in.swiggy.swiggylytics.core.impl.s;
import in.swiggy.swiggylytics.core.utils.BoundedSchedulers;
import in.swiggy.swiggylytics.core.utils.RxSwiggylytics;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import jmbjl.cqqlq;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75928a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f75928a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strB;
        String name;
        int i2 = this.f75928a;
        int i3 = 3;
        Object obj = this.b;
        switch (i2) {
            case 0:
                g gVar = (g) obj;
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.g gVar2 = gVar.f75930a;
                if (!gVar.C) {
                    if (g.class.isAnonymousClass()) {
                        name = g.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = g.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    w.e(name, "Lottie not cached");
                    return;
                }
                if (((Boolean) gVar.A.getF87262a()).booleanValue()) {
                    String strB2 = gVar2 != null ? gVar2.b() : null;
                    if (strB2 != null && strB2.length() != 0) {
                        if (gVar2 == null || (strB = gVar2.b()) == null) {
                            strB = "";
                        }
                        String str = strB;
                        gVar.f75937i.invoke(new in.swiggy.android.widget.multisizemxn.rvaction.b(new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(gVar.b.f(in.swiggy.android.commonsui.ui.h.ic_close_icon_explicit_signal), new in.swiggy.android.widget.menu.filter.badge.compose.b(i3, gVar, str)), gVar.B, false, (in.swiggy.android.dls.a) null, 82)));
                        gVar.f75935g.a(gVar.f75935g.i(gVar.f75936h.getScreenName(), "impression-snack-bar", "-", "-", str, new LinkedHashMap()));
                    }
                    gVar.p.f(gVar2 != null);
                    return;
                }
                return;
            case 1:
                ObservableBoolean observableBoolean = ((in.swiggy.android.widget.primaryfilters.internal.c) obj).W1;
                observableBoolean.f(true);
                observableBoolean.b();
                return;
            case 2:
                in.swiggy.android.widget.primaryfilters.b bVar = (in.swiggy.android.widget.primaryfilters.b) obj;
                if (bVar.N) {
                    return;
                }
                WeakReference weakReference = bVar.y;
                RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
                in.swiggy.android.food.pageviewmodels.m mVar = bVar.w;
                j0 j0Var = new j0(bVar, 14);
                if (recyclerView == null || mVar == null) {
                    return;
                }
                j0Var.invoke(recyclerView, mVar);
                return;
            case 3:
                ((in.swiggy.android.widgetitem.dishfirst.o) obj).O = false;
                return;
            case 4:
                ((DotIndicator) obj).scrollTo(0, 0);
                return;
            case 5:
                int i4 = CroutonView.f80181i;
                ((in.swiggy.android.compose.instamart.giftcard.orders.ui.c) obj).invoke();
                return;
            case 6:
                CroutonView croutonView = (CroutonView) obj;
                croutonView.b = null;
                croutonView.n();
                return;
            case 7:
                int i5 = CroutonView.f80181i;
                ((qa) obj).invoke();
                return;
            case 8:
                in.swiggy.dls.componentkit.databinding.k kVar = ((DealInfoCard) obj).f80834a;
                float y = kVar.f80540d.getY();
                float y2 = ((kVar.r.getY() * 2.0f) + kVar.r.getHeight()) / 2.0f;
                SemiCircleBackgroundView semiCircleBackgroundView = kVar.f80540d;
                semiCircleBackgroundView.setPercentage((y2 - y) / semiCircleBackgroundView.getHeight());
                return;
            case 9:
                ((OrderTrackingStatusCardView) obj).A = false;
                return;
            case 10:
                ((ImageCard) obj).setVisibility(8);
                return;
            case 11:
                RestaurantCardItem.c((RestaurantCardItem) obj);
                return;
            case 12:
                RestaurantListItem.v((RestaurantListItem) obj);
                return;
            case 13:
                CountDownTimerComponent.setTimerToZero$lambda$0((CountDownTimerComponent) obj);
                return;
            case 14:
                ((in.swiggy.dls.componentkit.snackbar.helpers.b) obj).invoke();
                return;
            case 15:
                TabsComponentV2.setupRecyclerView$lambda$1((TabsComponentV2) obj);
                return;
            case 16:
                TransitioningSearchBar transitioningSearchBar = (TransitioningSearchBar) obj;
                s2 s2Var = transitioningSearchBar.b;
                in.swiggy.android.discovery.viewmodels.l.I(s2Var.b.getWidth(), s2Var.f80704g, new in.swiggy.dls.componentkit.transitioningsearchbar.views.b(transitioningSearchBar, 1));
                return;
            case 17:
                DlsCkScratchView dlsCkScratchView = (DlsCkScratchView) obj;
                dlsCkScratchView.B = false;
                dlsCkScratchView.b();
                return;
            case 18:
                AIReviewSummaryWidget aIReviewSummaryWidget = (AIReviewSummaryWidget) obj;
                int i6 = AIReviewSummaryWidget.f82350c;
                boolean zIsAttachedToWindow = aIReviewSummaryWidget.isAttachedToWindow();
                i1 i1Var = aIReviewSummaryWidget.b;
                if (zIsAttachedToWindow) {
                    DlsTextView dlsTextView = i1Var.D;
                    float fMeasureText = dlsTextView.getPaint().measureText(dlsTextView.getText().toString());
                    if (fMeasureText > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        try {
                            dlsTextView.getPaint().setShader(new LinearGradient(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fMeasureText, dlsTextView.getTextSize(), new int[]{Color.parseColor("#EF84A7"), Color.parseColor("#EF84A7"), Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR)}, (float[]) null, Shader.TileMode.CLAMP));
                            dlsTextView.invalidate();
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.dls.componentkit.basecrouton.ui.o oVar = ((BuyDealOfferWidget) obj).f82640d;
                if (oVar != null) {
                    oVar.h();
                    return;
                }
                return;
            case 20:
                int i7 = DineoutRestaurantHighlightWidgetV2.f82771c;
                ((DineoutRestaurantHighlightWidgetV2) obj).l();
                return;
            case 21:
                in.swiggy.dls.do_component_kit.pagesection.a aVar = (in.swiggy.dls.do_component_kit.pagesection.a) obj;
                if (aVar.R != aVar.getScrollX()) {
                    Handler handler = aVar.T;
                    e eVar = aVar.U;
                    if (eVar != null) {
                        handler.postDelayed(eVar, 100L);
                        return;
                    } else {
                        Intrinsics.l("checkIdleRunnable");
                        throw null;
                    }
                }
                if (aVar.S) {
                    aVar.S = false;
                    Function2 function2 = aVar.c0;
                    if (function2 != null) {
                        function2.invoke(0, Integer.valueOf(aVar.getScrollX()));
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ConstraintLayout constraintLayout = (ConstraintLayout) obj;
                constraintLayout.setRotationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                constraintLayout.setPivotX(constraintLayout.getWidth() / 2);
                constraintLayout.setPivotY(constraintLayout.getHeight() / 2);
                return;
            case 23:
                SelectableButton selectableButton = (SelectableButton) obj;
                selectableButton.f83994c = selectableButton.f83993a.b.getWidth();
                return;
            case 24:
                ((ZoomableImageView) ((in.swiggy.dls.im.componentkit.items.viewholder.b) obj).u.f31141c).d();
                return;
            case 25:
                SwiggylyticsCore swiggylyticsCore = (SwiggylyticsCore) obj;
                swiggylyticsCore.getClass();
                RxSwiggylytics.a(new androidx.work.impl.utils.g(swiggylyticsCore, 18), BoundedSchedulers.a()).subscribe(new com.google.gson.internal.c(18), new s(swiggylyticsCore, i3));
                return;
            default:
                ((cqqlq) obj).jmbjl();
                return;
        }
    }
}
