package in.swiggy.android.composer.common;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.compose.runtime.h1;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp.databinding.s1;
import in.swiggy.android.commonsui.swipeslider.SwipeSliderView;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.pageskeleton.request.SkeletonTrigger;
import in.swiggy.android.discovery.usecases.i1;
import in.swiggy.android.discovery.views.EventsDropDownFilter;
import in.swiggy.android.dls.filterchip.active.ActiveChip;
import in.swiggy.android.dls.filterchip.active.LabelAnimationType;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.docombinedinventory.ui.CombinedInventoryFragment;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.splashrevamped.fragment.SplashLocationFragmentRevamped;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.feature.launch.model.consumable.Disposition;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackItem;
import in.swiggy.android.widget_item_dinersone_restaurant.view.DineoutRestaurantListingItemV2;
import in.swiggy.dls.componentkit.reels.v2.BytesDetailOverlayLayout;
import in.swiggy.dls.componentkit.reels.v2.FoodReelView;
import in.swiggy.dls.componentkit.view.recycler.AutoScrollRecyclerView;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferPanelV2;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferPanelV3;
import in.swiggy.dls.do_component_kit.vouchercard.ui.DetailHalfCardView;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37727a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37728c;

    public /* synthetic */ m(int i2, Object obj, Object obj2) {
        this.f37727a = i2;
        this.b = obj;
        this.f37728c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:213:0x040c  */
    /* JADX WARN: Code duplicated, block: B:217:0x0423  */
    /* JADX WARN: Code duplicated, block: B:227:0x0435 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x041d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        String str;
        AutoScrollRecyclerView autoScrollRecyclerView;
        AutoScrollRecyclerView autoScrollRecyclerView2;
        AutoScrollRecyclerView autoScrollRecyclerView3;
        in.swiggy.dls.do_component_kit.offerwidget.model.g gVar;
        in.swiggy.dls.do_component_kit.offerwidget.model.g gVar2;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        Map map;
        int i3 = this.f37727a;
        mapC = null;
        mapC = null;
        Map mapC = null;
        Object obj = this.f37728c;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                ((MutableLiveData) obj2).postValue(((ObservableField) obj).e());
                break;
            case 1:
                in.swiggy.android.dash.feedback.viewmodels.b bVar = (in.swiggy.android.dash.feedback.viewmodels.b) obj;
                ObservableArrayList observableArrayList = bVar.f40809g;
                ObservableInt observableInt = bVar.f40807e;
                FeedbackItem feedbackItem = bVar.f40804a;
                nVar.getClass();
                in.swiggy.android.dash.feedback.b bVar2 = (in.swiggy.android.dash.feedback.b) ((com.google.android.gms.dynamic.d) obj2).b;
                ObservableArrayList<in.swiggy.android.dash.feedback.viewmodels.b> observableArrayList2 = bVar2.f40797d;
                ObservableBoolean observableBoolean2 = bVar2.f40800g;
                for (in.swiggy.android.dash.feedback.viewmodels.b bVar3 : observableArrayList2) {
                    ObservableField observableField2 = bVar2.f40799f;
                    observableBoolean2.f(true);
                    observableField2.f(bVar2.f40796c.getString(in.swiggy.android.dash.l.submit_feedback));
                    if (!bVar3.f40810h.b(Integer.valueOf(bVar3.f40807e.b))) {
                        observableBoolean2.f(false);
                        String str2 = bVar3.f40810h.f32045a;
                        str2.getClass();
                        observableField2.f(str2);
                        ObservableField observableField3 = bVar.f40808f;
                        String str3 = (String) feedbackItem.getDispositionTitles().get(Integer.valueOf(observableInt.b));
                        observableField3.f(str3 != null ? str3 : "");
                        observableArrayList.clear();
                        for (Disposition disposition : feedbackItem.getDispositions()) {
                            if (kotlin.collections.x.s(observableInt.b, disposition.getPossibleRatings())) {
                                observableArrayList.add(new in.swiggy.android.dash.feedback.viewmodels.a(disposition.getId(), disposition.getValue()));
                            }
                        }
                        break;
                    }
                }
                ObservableField observableField4 = bVar.f40808f;
                String str4 = (String) feedbackItem.getDispositionTitles().get(Integer.valueOf(observableInt.b));
                observableField4.f(str4 != null ? str4 : "");
                observableArrayList.clear();
                while (r13.hasNext()) {
                    if (kotlin.collections.x.s(observableInt.b, disposition.getPossibleRatings())) {
                        observableArrayList.add(new in.swiggy.android.dash.feedback.viewmodels.a(disposition.getId(), disposition.getValue()));
                    }
                }
                break;
            case 2:
                DineoutScenesFragment dineoutScenesFragment = (DineoutScenesFragment) obj;
                ObservableBoolean observableBoolean3 = ((in.swiggy.android.lottieloader.l) obj2).f55623m;
                if (observableBoolean3.b) {
                    FragmentActivity activity = dineoutScenesFragment.getActivity();
                    in.swiggy.android.commoninterfaces.g gVar3 = activity instanceof in.swiggy.android.commoninterfaces.g ? (in.swiggy.android.commoninterfaces.g) activity : null;
                    if (gVar3 != null) {
                        ((HomeActivity) gVar3).v1().s.f(true);
                    }
                    ((in.swiggy.android.dinersone.viewmodel.scenes.i) dineoutScenesFragment.u1()).u2.f(true);
                    observableBoolean3.y3(this);
                    dineoutScenesFragment.B1();
                }
                break;
            case 3:
                in.swiggy.android.discovery.services.y yVar = (in.swiggy.android.discovery.services.y) obj2;
                DiscoveryWrapperFragment discoveryWrapperFragment = yVar.f42432a;
                if (discoveryWrapperFragment.getView() != null) {
                    i1 i1Var = (i1) obj;
                    boolean z = i1Var.f42853i.b;
                    if (z && !yVar.f42440j) {
                        yVar.k(i1Var);
                    }
                    if (yVar.f42440j) {
                        ((View) ((s1) discoveryWrapperFragment.t1()).A.f6553c).setVisibility(z ? 0 : 8);
                    }
                    break;
                }
                break;
            case 4:
                ((in.swiggy.android.discovery.usecases.y) obj2).Y1.f(((ObservableBoolean) obj).b);
                break;
            case 5:
                EventsDropDownFilter eventsDropDownFilter = (EventsDropDownFilter) obj;
                eventsDropDownFilter.p(Boolean.valueOf(((in.swiggy.android.dinersone.dataModels.a) obj2).f41539h.b), eventsDropDownFilter.f43329a);
                break;
            case 6:
                ActiveChip activeChip = (ActiveChip) obj2;
                if (activeChip.f45023c == 0) {
                    activeChip.f45023c = activeChip.getChipLabelView().getWidth();
                }
                LabelAnimationType labelAnimationType = (LabelAnimationType) ((ObservableField) obj).e();
                int i4 = labelAnimationType == null ? -1 : in.swiggy.android.dls.filterchip.active.b.f45031a[labelAnimationType.ordinal()];
                if (i4 == 1) {
                    ActiveChip.o(activeChip, true);
                    break;
                } else if (i4 == 2) {
                    ActiveChip.o(activeChip, false);
                    break;
                }
                break;
            case 7:
                CombinedInventoryFragment combinedInventoryFragment = (CombinedInventoryFragment) obj2;
                String str5 = (String) ((in.swiggy.android.docombinedinventory.viewmodels.a) combinedInventoryFragment.u1()).O.b;
                if (((View) obj).isAttachedToWindow() && combinedInventoryFragment.isAdded() && str5 != null && str5.length() != 0) {
                    ((in.swiggy.android.docombinedinventory.databinding.g) combinedInventoryFragment.t1()).A.setContentDescription(combinedInventoryFragment.getString(in.swiggy.dls.do_component_kit.j.dls_ck_combined_inv_toolbar, str5));
                    break;
                }
                break;
            case 8:
                ((in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) obj2).y = ((ObservableBoolean) obj).b;
                break;
            case 9:
                in.swiggy.android.food.utils.m mVar = (in.swiggy.android.food.utils.m) obj;
                ObservableBoolean observableBoolean4 = (ObservableBoolean) obj2;
                if (nVar == observableBoolean4 && !observableBoolean4.b) {
                    mVar.h(false);
                }
                mVar.l();
                break;
            case 10:
                int i5 = MenuFragmentV4.p2;
                ((MenuFragmentV4) obj2).W1((in.swiggy.android.menupage.databinding.y) obj);
                break;
            case 11:
                View view = (View) obj2;
                float f2 = ((ObservableFloat) obj).b;
                view.setAlpha(f2);
                view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setVisibility(f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 4 : 0);
                break;
            case 12:
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g gVar4 = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g) obj;
                if (((ObservableBoolean) obj2).b) {
                    gVar4.F = in.swiggy.android.mxn.feature.home.video.f.W1;
                    in.swiggy.android.mxn.feature.home.video.f fVar = gVar4.E;
                    if (fVar != null) {
                        fVar.i();
                    }
                    gVar4.e(gVar4.A);
                    in.swiggy.android.mxn.feature.home.video.f fVar2 = gVar4.E;
                    if (fVar2 != null) {
                        fVar2.g(in.swiggy.android.mxn.feature.home.video.f.W1);
                    }
                } else {
                    gVar4.F = in.swiggy.android.mxn.feature.home.video.f.W1;
                    in.swiggy.android.mxn.feature.home.video.f fVar3 = gVar4.E;
                    if (fVar3 != null) {
                        fVar3.h();
                    }
                }
                break;
            case 13:
                ObservableField observableField5 = (ObservableField) obj;
                if (Intrinsics.e(nVar, observableField5) && (str = (String) observableField5.e()) != null) {
                    ((q0) obj2).l(null, str);
                    break;
                }
                break;
            case 14:
                in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar = (in.swiggy.dls.componentkit.addressSelector.datamodel.a) ((in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.splashrevamped.viewmodel.a) ((SplashLocationFragmentRevamped) obj2).u1()).e4()).m0.b;
                if (aVar != null) {
                    ((in.swiggy.android.splash_revamped.databinding.a) obj).w.setDataModel(aVar);
                }
                break;
            case 15:
                SplashLocationFragmentRevamped splashLocationFragmentRevamped = (SplashLocationFragmentRevamped) obj2;
                in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) ((in.swiggy.android.discovery.viewmodels.i) ((in.swiggy.android.splashrevamped.viewmodel.a) splashLocationFragmentRevamped.u1()).e4()).J.b;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj;
                if (!Intrinsics.e(ref$ObjectRef.f87429a, eVar)) {
                    FragmentActivity activity2 = splashLocationFragmentRevamped.getActivity();
                    in.swiggy.android.splashcommon.interfaces.b bVar4 = activity2 instanceof in.swiggy.android.splashcommon.interfaces.b ? (in.swiggy.android.splashcommon.interfaces.b) activity2 : null;
                    if (bVar4 != null) {
                        HomeActivity homeActivity = (HomeActivity) bVar4;
                        u1 u1Var = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).t;
                        if (u1Var != null) {
                            in.swiggy.android.commons.utils.p.c(u1Var);
                        }
                        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) homeActivity.A1().get())).F(false);
                        ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).B5(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).X4().get())).f85010f.getValue()).f84864a, SkeletonTrigger.APP_STARTUP);
                    }
                    ref$ObjectRef.f87429a = eVar;
                }
                break;
            case 16:
                MenuItem menuItem = (MenuItem) obj;
                in.swiggy.android.widget.menu.reorder.compose.factory.d dVar = (in.swiggy.android.widget.menu.reorder.compose.factory.d) obj2;
                ObservableBoolean observableBoolean5 = nVar instanceof ObservableBoolean ? (ObservableBoolean) nVar : null;
                if (observableBoolean5 != null && observableBoolean5.b) {
                    String str6 = dVar.f75772m;
                    String str7 = menuItem.mId;
                    if (Intrinsics.e(str6, str7 != null ? str7 : "")) {
                        new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.splashrevamped.helper.e(11, dVar, menuItem), 500L);
                    }
                    break;
                }
                break;
            case 17:
                DineoutRestaurantListingItemV2 dineoutRestaurantListingItemV2 = (DineoutRestaurantListingItemV2) obj;
                in.swiggy.android.widget_item_dinersone_restaurant.databinding.c cVar = dineoutRestaurantListingItemV2.f79342f;
                in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a aVar2 = (in.swiggy.dls.do_component_kit.dineout.restaurantlisting.datamodels.a) obj2;
                ObservableBoolean observableBoolean6 = aVar2.r;
                Boolean boolValueOf = observableBoolean6 != null ? Boolean.valueOf(observableBoolean6.b) : null;
                if (cVar != null && (autoScrollRecyclerView3 = cVar.F) != null) {
                    autoScrollRecyclerView3.E0();
                }
                if (Intrinsics.e(boolValueOf, Boolean.TRUE) && aVar2.f82788l.size() > 1 && dineoutRestaurantListingItemV2.getExoPlayerCustomVideoModel() == null) {
                    if (cVar != null && (autoScrollRecyclerView2 = cVar.F) != null) {
                        autoScrollRecyclerView2.p2 = false;
                    }
                    if (cVar != null && (autoScrollRecyclerView = cVar.F) != null) {
                        autoScrollRecyclerView.F0();
                        break;
                    }
                }
                break;
            case 18:
                ImageCard imageCard = ((BytesDetailOverlayLayout) obj2).getBinding().f80413m;
                if (!((in.swiggy.dls.componentkit.reels.v2.c) obj).f81716l.b) {
                    if (imageCard.getVisibility() == 0) {
                        imageCard.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).withEndAction(new in.swiggy.android.widget.multisizemxn.item.e(imageCard, 10));
                    }
                    break;
                } else if (imageCard.getVisibility() != 0) {
                    imageCard.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    imageCard.setVisibility(0);
                    imageCard.animate().alpha(1.0f).setDuration(300L);
                    break;
                }
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((FoodReelView) obj2).getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().q.setVisibility(((in.swiggy.dls.componentkit.reels.v2.c) obj).f81716l.b ? 0 : 8);
                break;
            case 20:
                boolean z2 = ((ObservableBoolean) obj).b;
                AutoScrollRecyclerView autoScrollRecyclerView4 = ((in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.b) obj2).f82807a;
                autoScrollRecyclerView4.E0();
                if (z2) {
                    autoScrollRecyclerView4.p2 = false;
                    autoScrollRecyclerView4.F0();
                }
                break;
            case 21:
                LifeCycleVideoViewConstants lifeCycleVideoViewConstants = (LifeCycleVideoViewConstants) ((ObservableField) obj).e();
                if (lifeCycleVideoViewConstants != null) {
                    ((in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui.b) obj2).b.onVideoViewStateChanged(lifeCycleVideoViewConstants);
                }
                break;
            case 22:
                in.swiggy.dls.do_component_kit.offerwidget.model.e eVar2 = (in.swiggy.dls.do_component_kit.offerwidget.model.e) obj2;
                int i6 = eVar2.f82977f.b;
                if (!eVar2.f82980i && i6 > 60 && (gVar = (in.swiggy.dls.do_component_kit.offerwidget.model.g) CollectionsKt.firstOrNull(eVar2.f82973a)) != null) {
                    int i7 = OfferPanelV2.q;
                    ((OfferPanelV2) obj).h(gVar, i6);
                    break;
                }
                break;
            case 23:
                in.swiggy.dls.do_component_kit.offerwidget.model.e eVar3 = (in.swiggy.dls.do_component_kit.offerwidget.model.e) obj2;
                int i8 = eVar3.f82977f.b;
                if (!eVar3.f82980i && i8 > 60 && (gVar2 = (in.swiggy.dls.do_component_kit.offerwidget.model.g) CollectionsKt.firstOrNull(eVar3.f82973a)) != null) {
                    int i9 = OfferPanelV3.n;
                    ((OfferPanelV3) obj).k(gVar2, i8);
                    break;
                }
                break;
            case 24:
                in.swiggy.dls.do_component_kit.vouchercard.datamodel.e eVar4 = (in.swiggy.dls.do_component_kit.vouchercard.datamodel.e) obj;
                DetailHalfCardView detailHalfCardView = (DetailHalfCardView) obj2;
                if (detailHalfCardView.isAttachedToWindow() && (observableBoolean = detailHalfCardView.r) != null && observableBoolean.b) {
                    observableBoolean.f(false);
                    in.swiggy.android.commonsui.swipeslider.c cVar2 = eVar4.P;
                    if (cVar2 != null) {
                        SwipeSliderView swipeSliderView = detailHalfCardView.f83324a.R;
                        swipeSliderView.getClass();
                        swipeSliderView.setLoading(false);
                        swipeSliderView.j();
                        detailHalfCardView.q(eVar4, cVar2, new in.swiggy.dls.do_component_kit.vouchercard.ui.a(eVar4, 3));
                        break;
                    }
                }
                break;
            case 25:
                h1 h1Var = (h1) obj;
                in.swiggy.android.widget.multisizemxn.item.d dVar2 = (in.swiggy.android.widget.multisizemxn.item.d) obj2;
                if (dVar2 != null && (observableField = dVar2.f75923i) != null && (map = (Map) observableField.b) != null) {
                    mapC = p0.o(map);
                }
                if (mapC == null) {
                    mapC = p0.c();
                }
                h1Var.setValue(mapC);
                break;
            default:
                ((in.swiggy.matchhours.ui.usecase.a) obj2).a((in.swiggy.android.widget.multisizemxn.item.d) obj);
                break;
        }
    }

    public /* synthetic */ m(ObservableField observableField, Object obj, int i2) {
        this.f37727a = i2;
        this.f37728c = observableField;
        this.b = obj;
    }
}
