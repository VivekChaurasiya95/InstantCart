package in.swiggy.dls.componentkit.menuitem;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dodigitalmenu.viewmodel.w0;
import in.swiggy.android.dodigitalmenu.viewmodel.x0;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.componentkit.databinding.a1;
import in.swiggy.dls.componentkit.reels.ReelView;
import in.swiggy.dls.componentkit.reminderWidgetV2.ui.ReminderWidgetV2Item;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantListItem;
import in.swiggy.dls.componentkit.scanwidget.ui.ScanQrWidget;
import in.swiggy.dls.componentkit.segmentchip.DlsCkSegmentChip;
import in.swiggy.dls.componentkit.textbanner.TextBanner;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.BuyDealDateSlotWidget;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer.DealOfferListItem;
import in.swiggy.dls.do_component_kit.dineout.edp.ui.TicketPurchaseTncWidget;
import in.swiggy.dls.do_component_kit.dineout.stackedwidget.DineoutCustomSizeImageTab;
import in.swiggy.dls.do_component_kit.toptoolbarwidget.ui.DmTopToolBarWidget;
import in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2;
import java.util.List;
import kotlin.jvm.functions.Function0;
import npzhg.irjuc;
import rmqfk.cqqlq;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81030a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f81031c;

    public /* synthetic */ d0(int i2, Object obj, Object obj2) {
        this.f81030a = i2;
        this.b = obj;
        this.f81031c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View view2;
        int i2 = this.f81030a;
        Object obj = this.f81031c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                RecommendedMenuItemValueOffer.l((RecommendedMenuItemValueOffer) obj2, (Function0) obj);
                break;
            case 1:
                ((in.swiggy.dls.componentkit.overflow.viewholders.b) obj2).x.invoke((in.swiggy.dls.componentkit.overflow.datamodels.a) obj);
                break;
            case 2:
                in.swiggy.dls.componentkit.reels.e eVar = (in.swiggy.dls.componentkit.reels.e) obj2;
                int i3 = ReelView.o;
                ((in.swiggy.dls.componentkit.reels.a) eVar.f81678e.get(((ReelView) obj).org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String.f80813j.getCurrentItem() % eVar.f81678e.size())).f81671d.invoke();
                break;
            case 3:
                DlsTextView dlsTextView = ((ReminderWidgetV2Item) obj2).f81745a.F;
                dlsTextView.getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.C(dlsTextView, Haptic.Weak);
                ((in.swiggy.dls.componentkit.reminderWidgetV2.datamodels.d) obj).f81739g.invoke();
                break;
            case 4:
                in.swiggy.dls.componentkit.restaurantlist.datamodels.c0 c0Var = (in.swiggy.dls.componentkit.restaurantlist.datamodels.c0) obj;
                a1 a1Var = ((RestaurantListItem) obj2).s;
                if (a1Var != null && (view2 = a1Var.f10142e) != null) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
                }
                c0Var.b.invoke();
                break;
            case 5:
                int i4 = ScanQrWidget.f81936c;
                ((in.swiggy.android.docamerapaybill.viewmodels.i) obj2).invoke((in.swiggy.dls.componentkit.deals.datamodels.a) obj);
                break;
            case 6:
                int i5 = DlsCkSegmentChip.f82035d;
                view.getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, ((DlsCkSegmentChip) obj2).f82037c);
                ((View.OnClickListener) obj).onClick(view);
                break;
            case 7:
                TextBanner textBanner = (TextBanner) obj2;
                in.swiggy.android.widget.grid.meals.view.di.a.C(textBanner, textBanner.f82171a);
                ((in.swiggy.dls.componentkit.textbanner.d) obj).f82189m.invoke();
                break;
            case 8:
                in.swiggy.dls.componentkit.util.b bVar = (in.swiggy.dls.componentkit.util.b) obj2;
                LottieAnimationView lottieAnimationView = bVar.f82233a;
                in.swiggy.android.widget.grid.meals.view.di.a.C(lottieAnimationView, Haptic.Weak);
                lottieAnimationView.c(new in.swiggy.android.clusterwidget.b(17, bVar, (in.swiggy.android.dls.c) obj));
                lottieAnimationView.setSpeed(1.5f);
                lottieAnimationView.j();
                break;
            case 9:
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) obj2;
                in.swiggy.dls.do_component_kit.databinding.f fVar = ((BuyDealDateSlotWidget) obj).f82624e;
                int i6 = BuyDealDateSlotWidget.f82620f;
                if (aVar != null) {
                    aVar.f82519i.invoke(aVar);
                }
                ShimmerFrameLayout shimmerFrameLayout = fVar.z;
                shimmerFrameLayout.getClass();
                in.swiggy.android.nux.fragments.b.n0(shimmerFrameLayout, false);
                FrameLayout frameLayout = fVar.C;
                frameLayout.getClass();
                in.swiggy.android.nux.fragments.b.P(frameLayout, false);
                break;
            case 10:
                String str = (String) obj;
                int i7 = DealOfferListItem.f82641d;
                in.swiggy.android.dls.span.d dVar = ((in.swiggy.dls.common_component_kit.model.v) obj2).f79722e;
                if (dVar != null) {
                    dVar.invoke(str);
                }
                break;
            case 11:
                in.swiggy.dls.do_component_kit.dineout.edp.datamodel.g gVar = (in.swiggy.dls.do_component_kit.dineout.edp.datamodel.g) obj2;
                int i8 = TicketPurchaseTncWidget.f82747c;
                gVar.b = !gVar.b;
                ((TicketPurchaseTncWidget) obj).a(gVar);
                break;
            case 12:
                Function0 function0 = (Function0) obj;
                int i9 = DineoutCustomSizeImageTab.f82826f;
                if (!((DineoutCustomSizeImageTab) obj2).isSelected()) {
                    view.getClass();
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Neutral);
                    function0.invoke();
                }
                break;
            case 13:
                in.swiggy.dls.do_component_kit.toptoolbarwidget.model.c cVar = (in.swiggy.dls.do_component_kit.toptoolbarwidget.model.c) obj2;
                DmTopToolBarWidget dmTopToolBarWidget = (DmTopToolBarWidget) obj;
                int i10 = DmTopToolBarWidget.f83251d;
                cVar.f83242f.invoke();
                List list = cVar.f83239c;
                if (!list.isEmpty()) {
                    in.swiggy.android.searchresults.guidedsearch.d dVar2 = dmTopToolBarWidget.f83253c;
                    in.swiggy.android.dls.imageloading.h hVar = cVar.f83240d;
                    in.swiggy.android.dls.imageloading.g gVar2 = cVar.f83241e;
                    q0 q0Var = new q0(16, cVar, dmTopToolBarWidget);
                    x0 x0Var = cVar.f83245i;
                    w0 w0Var = cVar.f83244h;
                    dVar2.getClass();
                    list.getClass();
                    hVar.getClass();
                    gVar2.getClass();
                    Context context = (Context) dVar2.f64029a;
                    View viewInflate = LayoutInflater.from(context).inflate(in.swiggy.dls.do_component_kit.g.dls_ck_popup_menu_container, (ViewGroup) null, false);
                    RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(in.swiggy.dls.do_component_kit.f.rv_popup);
                    recyclerView.getClass();
                    dVar2.f64030c = new in.swiggy.dls.do_component_kit.toptoolbarwidget.ui.adapter.b(hVar, gVar2, q0Var, x0Var);
                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
                    recyclerView.setAdapter((in.swiggy.dls.do_component_kit.toptoolbarwidget.ui.adapter.b) dVar2.f64030c);
                    recyclerView.setHasFixedSize(true);
                    in.swiggy.dls.do_component_kit.toptoolbarwidget.ui.adapter.b bVar2 = (in.swiggy.dls.do_component_kit.toptoolbarwidget.ui.adapter.b) dVar2.f64030c;
                    if (bVar2 != null) {
                        bVar2.f11495d.b(list, null);
                    }
                    CardContainer cardContainer = (CardContainer) viewInflate.findViewById(in.swiggy.dls.do_component_kit.f.cl_action_item_container);
                    if (cardContainer != null) {
                        cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BORDER_SECONDARY_INVERSE, 2.0f), new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp), in.swiggy.android.dls.cardcontainer.h.f44054a, CardThemeColor.COLOR_BACKGROUND_OVERLAY_DARK, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
                    }
                    PopupWindow popupWindow = new PopupWindow(viewInflate, context.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_161dp), -2);
                    popupWindow.setFocusable(true);
                    popupWindow.setOutsideTouchable(true);
                    popupWindow.setElevation(12.0f);
                    dVar2.b = popupWindow;
                    popupWindow.setBackgroundDrawable(context.getDrawable(in.swiggy.dls.do_component_kit.e.dls_ck_do_black_round_corner_rad_16));
                    View viewFindViewById = viewInflate.findViewById(in.swiggy.dls.do_component_kit.f.closeButton);
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(new d0(15, w0Var, dVar2));
                    }
                    LinearLayout linearLayout = dmTopToolBarWidget.f83252a.x;
                    linearLayout.getClass();
                    int iD = (int) androidx.compose.ui.contentcapture.b.d(dmTopToolBarWidget.getContext(), 10);
                    PopupWindow popupWindow2 = (PopupWindow) dVar2.b;
                    if (popupWindow2 != null) {
                        in.swiggy.android.nux.fragments.b.e0(popupWindow2, linearLayout, 0, iD);
                    }
                }
                break;
            case 14:
                ((in.swiggy.dls.do_component_kit.toptoolbarwidget.ui.adapter.b) obj2).f83256g.invoke((in.swiggy.dls.do_component_kit.toptoolbarwidget.model.d) obj);
                break;
            case 15:
                ((w0) obj2).invoke();
                PopupWindow popupWindow3 = (PopupWindow) ((in.swiggy.android.searchresults.guidedsearch.d) obj).b;
                if (popupWindow3 != null) {
                    popupWindow3.dismiss();
                }
                break;
            case 16:
                int i11 = InstamartCartCroutonV2.M;
                ((InstamartCartCroutonV2) obj2).C(false);
                ((Function0) obj).invoke();
                break;
            case 17:
                in.swiggy.dls.im.componentkit.utils.c cVar2 = (in.swiggy.dls.im.componentkit.utils.c) obj2;
                in.swiggy.android.dls.c cVar3 = (in.swiggy.android.dls.c) obj;
                LottieAnimationView lottieAnimationView2 = cVar2.f84333a;
                Drawable drawable = lottieAnimationView2.getDrawable();
                if (drawable != null) {
                    drawable.setVisible(true, false);
                }
                in.swiggy.android.widget.grid.meals.view.di.a.C(lottieAnimationView2, Haptic.Weak);
                lottieAnimationView2.c(new in.swiggy.android.clusterwidget.b(20, cVar2, cVar3));
                lottieAnimationView2.f13953e.b.addPauseListener(new in.swiggy.dls.im.componentkit.utils.b(cVar2, cVar3));
                lottieAnimationView2.setSpeed(1.5f);
                lottieAnimationView2.j();
                break;
            default:
                ((irjuc) obj2).irjuc((cqqlq) obj, view);
                break;
        }
    }
}
