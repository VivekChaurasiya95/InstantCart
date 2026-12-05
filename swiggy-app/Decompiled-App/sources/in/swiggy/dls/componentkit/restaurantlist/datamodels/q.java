package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.d1;
import com.google.android.material.card.MaterialCardView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.componentkit.searchbar.DineoutScenesSearchBarItem;
import in.swiggy.dls.componentkit.tabs.MediaItemView;
import in.swiggy.dls.componentkit.transitioningsearchbar.views.TransitioningSearchBar;
import in.swiggy.dls.componentkit.util.ExpandCollapseDlsTextView;
import in.swiggy.dls.do_component_kit.aireviewsummary.ui.AIReviewSummaryWidget;
import in.swiggy.dls.do_component_kit.balanceSummaryWidget.ui.BalanceSummaryWidget;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.DineoutProceedWidget;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.DealOfferListItem;
import in.swiggy.dls.do_component_kit.digitalMenuMasthead.ui.DoMenuMastheadView;
import in.swiggy.dls.do_component_kit.dineout.edp.ui.EdpBookNowWidget;
import in.swiggy.dls.do_component_kit.dineout.rdp.ui.TextInfoWidget;
import in.swiggy.dls.do_component_kit.toptoolbarwidget.ui.DmTablePinWidget;
import in.swiggy.dls.do_component_kit.vouchercard.ui.DetailHalfCardView;
import in.swiggy.dls.do_component_kit.vouchercard.ui.DineCashVoucherCardView;
import in.swiggy.dls.do_component_kit.vouchercard.ui.VoucherCardView;
import in.swiggy.dls.im.componentkit.items.MediaPlaybackIntent;
import in.swiggy.dls.im.componentkit.items.Priority;
import in.swiggy.dls.im.componentkit.items.ShoppingListThreeColumnCardItemComponent;
import in.swiggy.dls.im.componentkit.items.coloredChips.GradientInlineChipView;
import in.swiggy.dls.im.componentkit.items.offerPanel.OfferPanelFullWidthItemComponent;
import in.swiggy.dls.im.componentkit.items.offerPanel.OfferPanelItemComponent;
import in.swiggy.dls.im.componentkit.items.shoppingList.ShoppingListItemComponent;
import in.swiggy.dls.im.componentkit.items.w0;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81902a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i2) {
        this.f81902a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iP;
        int iP2;
        int iP3;
        int iIntValue;
        int i2 = this.f81902a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                RestaurantListItem.p((RestaurantListItem) obj);
                break;
            case 1:
                int i3 = RestaurantListItem.t;
                view.getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                ((h) obj).f81876c.invoke(view);
                break;
            case 2:
                DineoutScenesSearchBarItem dineoutScenesSearchBarItem = (DineoutScenesSearchBarItem) obj;
                int i4 = DineoutScenesSearchBarItem.f81975e;
                in.swiggy.android.widget.grid.meals.view.di.a.C(dineoutScenesSearchBarItem, Haptic.Strong);
                Function0 function0 = dineoutScenesSearchBarItem.f81977c;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 3:
                in.swiggy.dls.componentkit.tabs.viewholders.a aVar = (in.swiggy.dls.componentkit.tabs.viewholders.a) obj;
                in.swiggy.dls.componentkit.tabs.b bVar = aVar.x;
                ArrayList arrayList = aVar.v;
                in.swiggy.android.blpathways.databinding.h hVar = (in.swiggy.android.blpathways.databinding.h) aVar.y;
                if (!bVar.a() && (iP = aVar.p()) != -1) {
                    in.swiggy.dls.componentkit.tabs.i iVar = (in.swiggy.dls.componentkit.tabs.i) arrayList.get(iP);
                    if (iP != ((Number) ((in.swiggy.dls.componentkit.tabs.m) aVar.z).invoke()).intValue()) {
                        view.performHapticFeedback(3);
                        ((DlsTextView) hVar.f30564c).setTextStyleV2((TextStyleV2) iVar.b.f82169c.f23455a);
                        ((DlsTextView) hVar.f30564c).setTextColor((TextColor) iVar.b.b.f23455a);
                        kotlin.jvm.functions.c cVar = aVar.w;
                        ConstraintLayout constraintLayout = (ConstraintLayout) hVar.b;
                        constraintLayout.getClass();
                        cVar.invoke(constraintLayout, arrayList.get(iP), Integer.valueOf(iP));
                        break;
                    }
                }
                break;
            case 4:
                in.swiggy.dls.componentkit.tabs.viewholders.a aVar2 = (in.swiggy.dls.componentkit.tabs.viewholders.a) obj;
                in.swiggy.dls.componentkit.tabs.b bVar2 = aVar2.x;
                ArrayList arrayList2 = aVar2.v;
                in.swiggy.android.clusterwidget.databinding.g gVar = (in.swiggy.android.clusterwidget.databinding.g) aVar2.y;
                if (!bVar2.a() && (iP2 = aVar2.p()) != -1) {
                    in.swiggy.dls.componentkit.tabs.i iVar2 = (in.swiggy.dls.componentkit.tabs.i) arrayList2.get(iP2);
                    if (iP2 != ((Number) ((in.swiggy.dls.componentkit.tabs.m) aVar2.z).invoke()).intValue()) {
                        view.performHapticFeedback(3);
                        MaterialCardView materialCardView = (MaterialCardView) gVar.f31142d;
                        DlsTextView dlsTextView = (DlsTextView) gVar.f31141c;
                        Context context = view.getContext();
                        context.getClass();
                        in.swiggy.dls.componentkit.tabs.l lVar = iVar2.f82142c;
                        in.swiggy.dls.componentkit.tabs.o oVar = iVar2.b;
                        materialCardView.setBackgroundTintList(ColorStateList.valueOf(in.swiggy.android.foodcartcommons.services.c.h0(context, lVar.f82157a, 0)));
                        in.swiggy.android.feature.home.bookinghud.f.Z(materialCardView, iVar2.f82142c.f82160e, materialCardView.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp));
                        dlsTextView.setTextStyleV2((TextStyleV2) oVar.f82169c.f23455a);
                        dlsTextView.setTextColor((TextColor) oVar.b.f23455a);
                        kotlin.jvm.functions.c cVar2 = aVar2.w;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) gVar.b;
                        constraintLayout2.getClass();
                        cVar2.invoke(constraintLayout2, arrayList2.get(iP2), Integer.valueOf(iP2));
                        break;
                    }
                }
                break;
            case 5:
                in.swiggy.dls.componentkit.tabs.viewholders.a aVar3 = (in.swiggy.dls.componentkit.tabs.viewholders.a) obj;
                in.swiggy.dls.componentkit.tabs.b bVar3 = aVar3.x;
                ArrayList arrayList3 = aVar3.v;
                in.swiggy.android.commonsui.ui.databinding.j jVar = (in.swiggy.android.commonsui.ui.databinding.j) aVar3.y;
                if (!bVar3.a() && (iP3 = aVar3.p()) != -1 && iP3 != ((Number) ((in.swiggy.dls.componentkit.tabs.m) aVar3.z).invoke()).intValue()) {
                    in.swiggy.dls.componentkit.tabs.j jVar2 = (in.swiggy.dls.componentkit.tabs.j) arrayList3.get(iP3);
                    view.performHapticFeedback(3);
                    ((DlsTextView) jVar.f32424g).setTextColor((TextColor) jVar2.b.b.f23455a);
                    MaterialCardView materialCardView2 = (MaterialCardView) jVar.f32420c;
                    Context context2 = view.getContext();
                    context2.getClass();
                    materialCardView2.setBackgroundTintList(ColorStateList.valueOf(in.swiggy.android.foodcartcommons.services.c.h0(context2, jVar2.f82149d.f82157a, 0)));
                    DlsTextView dlsTextView2 = (DlsTextView) jVar.f32421d;
                    in.swiggy.dls.componentkit.tabs.o oVar2 = jVar2.f82148c;
                    TextStyleV2 textStyleV2 = (TextStyleV2) oVar2.f82169c.f23455a;
                    TextColor textColor = (TextColor) oVar2.b.f23455a;
                    dlsTextView2.setTextStyleV2(textStyleV2);
                    dlsTextView2.setTextColor(textColor);
                    ((MediaItemView) jVar.f32423f).setDataModel(((in.swiggy.dls.componentkit.tabs.j) arrayList3.get(iP3)).f82150e);
                    kotlin.jvm.functions.c cVar3 = aVar3.w;
                    ConstraintLayout constraintLayout3 = (ConstraintLayout) jVar.b;
                    constraintLayout3.getClass();
                    cVar3.invoke(constraintLayout3, arrayList3.get(iP3), Integer.valueOf(iP3));
                }
                break;
            case 6:
                TransitioningSearchBar transitioningSearchBar = (TransitioningSearchBar) obj;
                in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.c cVar4 = transitioningSearchBar.model;
                if (cVar4 != null) {
                    cVar4.f82220h.invoke();
                }
                transitioningSearchBar.viewBinding.f80703f.F(in.swiggy.dls.componentkit.g.bl_visibles);
                break;
            case 7:
                ExpandCollapseDlsTextView expandCollapseDlsTextView = (ExpandCollapseDlsTextView) obj;
                int i5 = ExpandCollapseDlsTextView.I;
                if (expandCollapseDlsTextView.getMaxLines() != Integer.MAX_VALUE || expandCollapseDlsTextView.H != null) {
                    int maxLines = expandCollapseDlsTextView.getMaxLines();
                    int i6 = expandCollapseDlsTextView.D;
                    expandCollapseDlsTextView.setMaxLines(maxLines != i6 ? i6 : Integer.MAX_VALUE);
                    expandCollapseDlsTextView.D();
                }
                break;
            case 8:
                Function0 function1 = (Function0) ((in.swiggy.dls.componentkit.overflow.adapters.b) obj).f81448i;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
            case 9:
                int i7 = AIReviewSummaryWidget.f82350c;
                ((in.swiggy.dls.do_component_kit.aireviewsummary.model.b) obj).f82341d.invoke();
                break;
            case 10:
                in.swiggy.dls.do_component_kit.balanceSummaryWidget.ui.a aVar4 = (in.swiggy.dls.do_component_kit.balanceSummaryWidget.ui.a) obj;
                in.swiggy.dls.common_component_kit.util.viewAnimationHelper.a aVar5 = aVar4.f82374d;
                ValueAnimator valueAnimator = aVar5.f79779f;
                if ((valueAnimator == null || !valueAnimator.isRunning()) && aVar4.f82372a.isAttachedToWindow()) {
                    boolean z = !aVar4.f82377g;
                    aVar4.f82377g = z;
                    in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.a aVar6 = aVar4.f82375e;
                    if (aVar6 != null) {
                        aVar6.n.invoke(Boolean.valueOf(z));
                    }
                    aVar4.b.f80487l.setRotation(aVar4.f82377g ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 180.0f);
                    boolean z2 = aVar4.f82377g;
                    boolean z3 = !z2;
                    in.swiggy.android.widget_item_textbanner.c cVar5 = new in.swiggy.android.widget_item_textbanner.c(aVar4, 10);
                    View view2 = aVar5.b;
                    ValueAnimator valueAnimator2 = aVar5.f79779f;
                    if ((valueAnimator2 == null || !valueAnimator2.isRunning()) && aVar5.f79775a.isAttachedToWindow()) {
                        int iC = !z2 ? in.swiggy.dls.common_component_kit.util.viewAnimationHelper.a.c(aVar5) : 0;
                        if (z2) {
                            int height = view2.getHeight();
                            Integer numValueOf = Integer.valueOf(height);
                            if (height <= 0) {
                                numValueOf = null;
                            }
                            iIntValue = numValueOf != null ? numValueOf.intValue() : in.swiggy.dls.common_component_kit.util.viewAnimationHelper.a.c(aVar5);
                        } else {
                            iIntValue = 0;
                        }
                        if (iC != iIntValue && (z2 || iC > 0)) {
                            aVar5.f79781h = iC;
                            aVar5.f79780g = iIntValue;
                            view2.setVisibility(0);
                            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                            if (layoutParams == null) {
                                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            } else {
                                layoutParams.height = iIntValue;
                                view2.setLayoutParams(layoutParams);
                                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iIntValue, iC);
                                valueAnimatorOfInt.setDuration(aVar5.f79777d);
                                valueAnimatorOfInt.setInterpolator(aVar5.f79778e);
                                valueAnimatorOfInt.addUpdateListener(new d1(6, aVar5, valueAnimatorOfInt));
                                valueAnimatorOfInt.addListener(new com.google.android.material.transformation.b(aVar5, z3, cVar5));
                                aVar5.f79779f = valueAnimatorOfInt;
                                valueAnimatorOfInt.start();
                            }
                        }
                    }
                    aVar4.a();
                }
                break;
            case 11:
                int i8 = BalanceSummaryWidget.f82367f;
                ((in.swiggy.dls.do_component_kit.balanceSummaryWidget.datamodel.a) obj).f82360j.invoke();
                break;
            case 12:
                Function0 function2 = ((DineoutProceedWidget) obj).f82602a;
                if (function2 != null) {
                    function2.invoke();
                }
                break;
            case 13:
                int i9 = DealOfferListItem.f82641d;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.b bVar4 = ((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.c) obj).f82577d;
                bVar4.f82574d.invoke(bVar4.f82573c);
                break;
            case 14:
                in.swiggy.android.dish.dishviewmodels.e eVar = ((DoMenuMastheadView) obj).b;
                if (eVar != null) {
                    eVar.invoke();
                }
                break;
            case 15:
                int i10 = EdpBookNowWidget.f82745c;
                ((in.swiggy.dls.do_component_kit.dineout.datamodel.a) obj).f82690d.invoke();
                break;
            case 16:
                int i11 = TextInfoWidget.f82773c;
                ((in.swiggy.android.dodineoutwidgets.viewmodels.rdp.d) obj).invoke();
                break;
            case 17:
                in.swiggy.dls.componentkit.dineout.rdp.datamodel.b bVar5 = (in.swiggy.dls.componentkit.dineout.rdp.datamodel.b) obj;
                int i12 = TextInfoWidget.f82773c;
                bVar5.f80882k.invoke(bVar5.f80881j);
                break;
            case 18:
                in.swiggy.dls.do_component_kit.toptoolbarwidget.model.b bVar6 = (in.swiggy.dls.do_component_kit.toptoolbarwidget.model.b) obj;
                int i13 = DmTablePinWidget.f83249c;
                bVar6.b.invoke(bVar6.f83237a);
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                DetailHalfCardView detailHalfCardView = (DetailHalfCardView) obj;
                if (detailHalfCardView.f83326d) {
                    detailHalfCardView.f83325c = !detailHalfCardView.f83325c;
                    detailHalfCardView.o();
                    break;
                }
                break;
            case 20:
                in.swiggy.dls.do_component_kit.vouchercard.datamodel.a aVar7 = ((DineCashVoucherCardView) obj).b;
                if (aVar7 != null) {
                    aVar7.p.invoke();
                }
                break;
            case 21:
                in.swiggy.dls.do_component_kit.vouchercard.datamodel.d dVar = ((VoucherCardView) obj).b;
                if (dVar != null) {
                    dVar.o.invoke();
                }
                break;
            case 22:
                ShoppingListThreeColumnCardItemComponent shoppingListThreeColumnCardItemComponent = (ShoppingListThreeColumnCardItemComponent) obj;
                w0 w0Var = shoppingListThreeColumnCardItemComponent.b;
                if (w0Var != null) {
                    w0Var.f84193f.invoke(shoppingListThreeColumnCardItemComponent);
                }
                break;
            case 23:
                int i14 = GradientInlineChipView.f83779c;
                ((in.swiggy.android.mxn.coloredChips.b) obj).b.invoke();
                break;
            case 24:
                int i15 = OfferPanelFullWidthItemComponent.f83929c;
                ((in.swiggy.dls.im.componentkit.items.offerPanel.b) obj).invoke(view);
                break;
            case 25:
                int i16 = OfferPanelItemComponent.f83931c;
                ((in.swiggy.dls.im.componentkit.items.offerPanel.b) obj).invoke(view);
                break;
            case 26:
                int i17 = ShoppingListItemComponent.f84003c;
                ((in.swiggy.dls.im.componentkit.items.shoppingList.h) obj).f84023e.invoke();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((in.swiggy.dls.im.componentkit.items.q) obj).invoke();
                break;
            default:
                in.swiggy.dls.im.componentkit.items.viewholder.g gVar2 = (in.swiggy.dls.im.componentkit.items.viewholder.g) obj;
                com.google.android.exoplayer2.r rVar = gVar2.w;
                if (rVar != null && rVar.a0()) {
                    com.google.android.exoplayer2.r rVar2 = gVar2.w;
                    if (rVar2 != null) {
                        rVar2.pause();
                    }
                } else {
                    gVar2.S(MediaPlaybackIntent.USER_INITIATED, Priority.Immediate);
                }
                break;
        }
    }
}
