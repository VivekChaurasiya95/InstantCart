package in.swiggy.android.food.feature.offers.bottomsheet;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.activity.d0;
import androidx.camera.camera2.internal.f2;
import androidx.databinding.ObservableField;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.q1;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.d;
import in.swiggy.android.foodcart.partialcart.c;
import in.swiggy.android.fragments.DeleteVDConfirmationDialogFragment;
import in.swiggy.android.fragments.OFOEntryPointBottomDialogFragment;
import in.swiggy.android.fragments.combinedinventory.OfferAlertDialogFragment;
import in.swiggy.android.fragments.locationgps.LocationGPSHalfcardFragment;
import in.swiggy.android.fragments.outletTiming.OutletTimingDialogFragment;
import in.swiggy.android.imOverlay.ui.ImFullScreenPreviewFragment;
import in.swiggy.android.imOverlay.ui.MiniMxnFragment;
import in.swiggy.android.imPdp.views.IMPdpChildLayout;
import in.swiggy.android.imPdp.views.IMPdpFragment;
import in.swiggy.android.instamart.repository.i;
import in.swiggy.android.instamart_tooltip_kit.c0;
import in.swiggy.android.instamart_tooltip_kit.e0;
import in.swiggy.android.instamart_tooltip_kit.j0;
import in.swiggy.android.instamart_tooltip_kit.j1;
import in.swiggy.android.instamart_tooltip_kit.k;
import in.swiggy.android.instamart_tooltip_kit.l0;
import in.swiggy.android.instamart_tooltip_kit.l1;
import in.swiggy.android.instamart_tooltip_kit.u;
import in.swiggy.android.instamart_tooltip_kit.v0;
import in.swiggy.android.instamart_tooltip_kit.x0;
import in.swiggy.android.locationhalfcard.h;
import in.swiggy.android.locationhalfcard.j;
import in.swiggy.android.menucommons.datamodel.q;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mvvm.utils.f;
import in.swiggy.android.partialcart.p;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50796a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f50796a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0090  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        i iVar;
        MenuItem menuItemM;
        MenuItem menuItemM2;
        int i2 = this.f50796a;
        boolean z = false;
        int i3 = 1;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                PCFilterSeeAllBottomSheet pCFilterSeeAllBottomSheet = (PCFilterSeeAllBottomSheet) obj2;
                in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.b bVar = (in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.b) obj;
                int i4 = PCFilterSeeAllBottomSheet.e2;
                if (bVar != null) {
                    d dVar = (d) pCFilterSeeAllBottomSheet.d2.getF87262a();
                    dVar.getClass();
                    dVar.f50818f.setValue(new l(bVar));
                }
                return Unit.f87273a;
            case 1:
                f2 f2Var = (f2) obj2;
                p pVar = (p) obj;
                ((Function1) f2Var.f1069d).invoke(pVar);
                ((c) f2Var.f1071f).d(pVar != null);
                return Unit.f87273a;
            case 2:
                DeleteVDConfirmationDialogFragment deleteVDConfirmationDialogFragment = (DeleteVDConfirmationDialogFragment) obj2;
                int i5 = DeleteVDConfirmationDialogFragment.C0;
                if (((Boolean) obj).booleanValue()) {
                    deleteVDConfirmationDialogFragment.dismissAllowingStateLoss();
                }
                return Unit.f87273a;
            case 3:
                OFOEntryPointBottomDialogFragment oFOEntryPointBottomDialogFragment = (OFOEntryPointBottomDialogFragment) obj2;
                e eVar = OFOEntryPointBottomDialogFragment.g2;
                if (((Boolean) obj).booleanValue()) {
                    oFOEntryPointBottomDialogFragment.dismissAllowingStateLoss();
                }
                return Unit.f87273a;
            case 4:
                OfferAlertDialogFragment offerAlertDialogFragment = (OfferAlertDialogFragment) obj2;
                in.swiggy.android.commonapp.navigator.a aVar = OfferAlertDialogFragment.c2;
                if (((Boolean) obj).booleanValue()) {
                    offerAlertDialogFragment.dismissAllowingStateLoss();
                }
                return Unit.f87273a;
            case 5:
                return LocationGPSHalfcardFragment.L1((LocationGPSHalfcardFragment) obj2, (Boolean) obj);
            case 6:
                OutletTimingDialogFragment outletTimingDialogFragment = (OutletTimingDialogFragment) obj2;
                in.swiggy.android.commonapp.navigator.a aVar2 = OutletTimingDialogFragment.a2;
                if (((Boolean) obj).booleanValue()) {
                    outletTimingDialogFragment.dismissAllowingStateLoss();
                }
                return Unit.f87273a;
            case 7:
                in.swiggy.android.imCart.crouton.l lVar = (in.swiggy.android.imCart.crouton.l) obj2;
                lVar.f52151h.f(false);
                lVar.n.f(null);
                io.reactivex.disposables.b bVar2 = lVar.f52150g;
                if (bVar2 != null) {
                    bVar2.dispose();
                }
                if (lVar.o.length() > 0 && (iVar = lVar.f52147d) != null) {
                    iVar.e("STEAL_DEAL_UNLOCKED_TOAST_PREVIOUS_SESSION", true);
                }
                return Unit.f87273a;
            case 8:
                ((in.swiggy.android.imCart.customisation.viewModel.b) obj2).w.f(false);
                return Unit.f87273a;
            case 9:
                ((in.swiggy.android.imOverlay.multivariant.viewmodel.e) obj2).r.f(false);
                return Unit.f87273a;
            case 10:
                ((ImFullScreenPreviewFragment) obj2).t1().x.y0(((Integer) obj).intValue());
                return Unit.f87273a;
            case 11:
                Fragment fragment = (MiniMxnFragment) obj2;
                int i6 = MiniMxnFragment.f2;
                if (((Boolean) obj).booleanValue()) {
                    q1 q1VarBeginTransaction = fragment.getParentFragmentManager().beginTransaction();
                    q1VarBeginTransaction.i(fragment);
                    ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                }
                return Unit.f87273a;
            case 12:
                IMPdpFragment iMPdpFragment = (IMPdpFragment) obj2;
                in.swiggy.android.imPdp.d dVar2 = (in.swiggy.android.imPdp.d) obj;
                in.swiggy.android.commonapp.navigator.a aVar3 = IMPdpFragment.g2;
                dVar2.getClass();
                if (dVar2 instanceof in.swiggy.android.imPdp.b) {
                    IMPdpChildLayout iMPdpChildLayout = ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E;
                    iMPdpChildLayout.getClass();
                    IMPdpChildLayout.o(iMPdpChildLayout);
                } else {
                    if (!(dVar2 instanceof in.swiggy.android.imPdp.c)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    iMPdpFragment.H1(((in.swiggy.android.imPdp.c) dVar2).f52736a);
                }
                return Unit.f87273a;
            case 13:
                in.swiggy.android.instamart.discovery.landing.c cVar = (in.swiggy.android.instamart.discovery.landing.c) obj2;
                cVar.f53535c = false;
                cVar.f53536d = false;
                cVar.f53534a.f62804e = false;
                cVar.b.e();
                return Unit.f87273a;
            case 14:
                k kVar = (k) obj2;
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) obj;
                toolTipTargetData.getClass();
                View viewA = toolTipTargetData.a();
                if (viewA != null) {
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
                    u.a(viewA);
                }
                kVar.f54368e.invoke(new in.swiggy.android.instamart_tooltip_kit.i(toolTipTargetData));
                return Unit.f87273a;
            case 15:
                ToolTipTargetData toolTipTargetData2 = (ToolTipTargetData) obj;
                toolTipTargetData2.getClass();
                ((e0) obj2).f54335f.invoke(new c0(toolTipTargetData2));
                return Unit.f87273a;
            case 16:
                ToolTipTargetData toolTipTargetData3 = (ToolTipTargetData) obj;
                toolTipTargetData3.getClass();
                ((l0) obj2).f54377f.invoke(new j0(toolTipTargetData3));
                return Unit.f87273a;
            case 17:
                ToolTipTargetData toolTipTargetData4 = (ToolTipTargetData) obj;
                toolTipTargetData4.getClass();
                ((x0) obj2).f54464g.invoke(new v0(toolTipTargetData4));
                return Unit.f87273a;
            case 18:
                l1 l1Var = (l1) obj2;
                ToolTipTargetData toolTipTargetData5 = (ToolTipTargetData) obj;
                toolTipTargetData5.getClass();
                View viewA2 = toolTipTargetData5.a();
                if (viewA2 != null) {
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = u.f54442a;
                    u.a(viewA2);
                }
                l1Var.f54390j.invoke(new j1(toolTipTargetData5));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.instamart_widgets.colorvariant.e eVar2 = (in.swiggy.android.instamart_widgets.colorvariant.e) obj;
                eVar2.getClass();
                ((in.swiggy.android.instamart_widgets.colorvariant.b) obj2).a(eVar2, true);
                return Unit.f87273a;
            case 20:
                in.swiggy.android.instamart_widgets.imagevariant.e eVar3 = (in.swiggy.android.instamart_widgets.imagevariant.e) obj;
                eVar3.getClass();
                ((in.swiggy.android.instamart_widgets.imagevariant.b) obj2).a(eVar3, true);
                return Unit.f87273a;
            case 21:
                in.swiggy.android.instamart_widgets.quantityvariant.e eVar4 = (in.swiggy.android.instamart_widgets.quantityvariant.e) obj;
                eVar4.getClass();
                ((in.swiggy.android.instamart_widgets.quantityvariant.b) obj2).a(eVar4, true);
                return Unit.f87273a;
            case 22:
                in.swiggy.android.instamart_widgets.sizevariant.e eVar5 = (in.swiggy.android.instamart_widgets.sizevariant.e) obj;
                eVar5.getClass();
                ((in.swiggy.android.instamart_widgets.sizevariant.b) obj2).a(eVar5, true);
                return Unit.f87273a;
            case 23:
                in.swiggy.android.instamartcommons.viewmodels.a aVar4 = (in.swiggy.android.instamartcommons.viewmodels.a) obj2;
                String str = (String) obj;
                str.getClass();
                in.swiggy.android.mvvm.services.k kVar2 = aVar4.f55254g;
                if (kVar2 == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                int iS = (int) kVar2.s(g.dimen_96dp);
                HashMap mapE = p0.e(new Pair("widgetId", aVar4.f55249a.getWidgetId()));
                ObservableField observableField = aVar4.f55258k;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = aVar4.f55253f;
                if (cVar2 != null) {
                    observableField.f(((in.swiggy.android.commons.utils.contextservice.b) cVar2).y(iS, iS, str, false, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).r(), mapE));
                    return Unit.f87273a;
                }
                Intrinsics.l("contextService");
                throw null;
            case 24:
                dagger.a aVar5 = (dagger.a) obj2;
                String str2 = (String) obj;
                str2.getClass();
                try {
                    return ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar5.get())).d(str2, "");
                } catch (Throwable unused) {
                    return null;
                }
            case 25:
                in.swiggy.android.launchApi.consumers.b bVar3 = (in.swiggy.android.launchApi.consumers.b) obj2;
                String str3 = (String) obj;
                str3.getClass();
                Object obj3 = bVar3.f55398d.get();
                obj3.getClass();
                in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) obj3;
                String str4 = bVar3.y;
                str4.getClass();
                aVar6.d(in.swiggy.android.overlays.imRatingCrouton.util.a.b("click-rate-past-orders", aVar6, str4, null, null, null, 56));
                in.swiggy.android.services.c cVar3 = (in.swiggy.android.services.c) bVar3.f55404j.getF87262a();
                if (cVar3 != null) {
                    List listC = z.c("RATING_TYPE_INSTAMART");
                    String str5 = bVar3.x;
                    listC.getClass();
                    str5.getClass();
                    try {
                        Context context = cVar3.f64348a;
                        context.getClass();
                        try {
                            Context applicationContext = context.getApplicationContext();
                            CommonAppApplication commonAppApplication = applicationContext instanceof CommonAppApplication ? (CommonAppApplication) applicationContext : null;
                            Activity activityM = commonAppApplication != null ? commonAppApplication.m() : null;
                            if (activityM != null && !activityM.isFinishing() && !activityM.isDestroyed()) {
                                context = activityM;
                            }
                        } catch (Exception unused2) {
                        }
                        if (context instanceof FragmentActivity) {
                            if (context instanceof HomeActivity) {
                                androidx.camera.core.impl.utils.executor.i.i0((FragmentActivity) context, str3, (String[]) listC.toArray(new String[0]), str5);
                            } else {
                                w.l("FeedbackService", new Exception("openInstamartRatingScreen can only be called from HomeActivity, but was called from: ".concat(context.getClass().getSimpleName())));
                            }
                        }
                    } catch (Exception e2) {
                        w.l("FeedbackService", e2);
                    }
                    break;
                }
                return Unit.f87273a;
            case 26:
                in.swiggy.android.locationhalfcard.k kVar3 = (in.swiggy.android.locationhalfcard.k) obj2;
                f fVar = kVar3.f55519d;
                in.swiggy.android.locationhalfcard.a aVar7 = kVar3.f55517a;
                j jVar = (j) obj;
                jVar.getClass();
                if (jVar instanceof in.swiggy.android.locationhalfcard.b) {
                    ((in.swiggy.android.mndutils.interfaces.u) fVar.getValue(kVar3, in.swiggy.android.locationhalfcard.k.f55516e[0])).w();
                    aVar7.f55493a.dismiss();
                } else if (jVar instanceof in.swiggy.android.locationhalfcard.c) {
                    aVar7.f55493a.dismiss();
                } else if (jVar instanceof in.swiggy.android.locationhalfcard.d) {
                    ((in.swiggy.android.mndutils.interfaces.u) fVar.getValue(kVar3, in.swiggy.android.locationhalfcard.k.f55516e[0])).I(((in.swiggy.android.locationhalfcard.d) jVar).f55496a);
                } else if (jVar instanceof in.swiggy.android.locationhalfcard.f) {
                    in.swiggy.android.locationhalfcard.viewmodels.e eVar6 = ((in.swiggy.android.locationhalfcard.f) jVar).f55498a;
                    Context context2 = aVar7.f55493a.getF30397e();
                    if (context2 != null && androidx.compose.ui.graphics.b.a(context2, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        z = true;
                    }
                    eVar6.invoke(Boolean.valueOf(z));
                } else if (jVar instanceof in.swiggy.android.locationhalfcard.g) {
                    int i7 = ((in.swiggy.android.locationhalfcard.g) jVar).f55499a;
                    Context context3 = aVar7.f55493a.getF30397e();
                    if (context3 != null) {
                        in.swiggy.android.orderdetails.utils.b.a0(context3, context3.getResources().getString(i7), 0);
                    }
                } else if (jVar instanceof h) {
                    ((in.swiggy.android.mndutils.interfaces.u) fVar.getValue(kVar3, in.swiggy.android.locationhalfcard.k.f55516e[0])).G();
                    aVar7.f55493a.dismiss();
                } else if (jVar instanceof in.swiggy.android.locationhalfcard.i) {
                    kVar3.b.getClass();
                } else {
                    if (!(jVar instanceof in.swiggy.android.locationhalfcard.e)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    in.swiggy.android.locationhalfcard.viewmodels.e eVar7 = ((in.swiggy.android.locationhalfcard.e) jVar).f55497a;
                    Context context4 = aVar7.f55493a.getF30397e();
                    if (context4 != null && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                        z = true;
                    }
                    eVar7.invoke(Boolean.valueOf(z));
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.menu.componentviewmodel.pop.b bVar4 = (in.swiggy.android.menu.componentviewmodel.pop.b) obj2;
                MenuItemInCart menuItemInCart = (MenuItemInCart) obj;
                HashMap map = bVar4.L;
                if (menuItemInCart != null && (menuItemM2 = menuItemInCart.m()) != null) {
                    in.swiggy.android.repositories.cart.interfaces.cart.a aVarL4 = bVar4.l4();
                    if (com.facebook.appevents.j.C(aVarL4 != null ? Boolean.valueOf(aVarL4.J(menuItemM2)) : null) && Boolean.valueOf(map.containsKey(menuItemM2.mId)).equals(Boolean.TRUE)) {
                        map.remove(menuItemM2.mId);
                    } else {
                        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL5 = bVar4.l4();
                        Boolean boolValueOf = aVarL5 != null ? Boolean.valueOf(aVarL5.J(menuItemM2)) : null;
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.e(boolValueOf, bool) && Boolean.valueOf(map.containsKey(menuItemM2.mId)).equals(bool)) {
                            map.put(menuItemM2.mId, menuItemInCart);
                        } else {
                            in.swiggy.android.repositories.cart.interfaces.cart.a aVarL6 = bVar4.l4();
                            if (Intrinsics.e(aVarL6 != null ? Boolean.valueOf(aVarL6.J(menuItemM2)) : null, bool) && com.facebook.appevents.j.C(Boolean.valueOf(map.containsKey(menuItemM2.mId))) && bVar4.x4(menuItemM2)) {
                                map.put(menuItemM2.mId, menuItemInCart);
                            }
                        }
                    }
                }
                bVar4.C4(false);
                HashMap map2 = bVar4.M;
                if (menuItemInCart != null && (menuItemM = menuItemInCart.m()) != null) {
                    in.swiggy.android.repositories.cart.interfaces.cart.a aVarL7 = bVar4.l4();
                    if (com.facebook.appevents.j.C(aVarL7 != null ? Boolean.valueOf(aVarL7.J(menuItemM)) : null) && Boolean.valueOf(map2.containsKey(menuItemM.mId)).equals(Boolean.TRUE)) {
                        map2.remove(menuItemM.mId);
                    } else {
                        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL8 = bVar4.l4();
                        Boolean boolValueOf2 = aVarL8 != null ? Boolean.valueOf(aVarL8.J(menuItemM)) : null;
                        Boolean bool2 = Boolean.TRUE;
                        if (Intrinsics.e(boolValueOf2, bool2) && Boolean.valueOf(map2.containsKey(menuItemM.mId)).equals(bool2)) {
                            map2.put(menuItemM.mId, menuItemInCart);
                        } else {
                            in.swiggy.android.repositories.cart.interfaces.cart.a aVarL9 = bVar4.l4();
                            if (Intrinsics.e(aVarL9 != null ? Boolean.valueOf(aVarL9.J(menuItemM)) : null, bool2) && com.facebook.appevents.j.C(Boolean.valueOf(map2.containsKey(menuItemM.mId))) && in.swiggy.android.menu.componentviewmodel.pop.b.z4(menuItemM)) {
                                map2.put(menuItemM.mId, menuItemInCart);
                            }
                        }
                    }
                }
                bVar4.C4(false);
                return Unit.f87273a;
            case 28:
                MenuV2Activity menuV2Activity = (MenuV2Activity) obj2;
                d0 d0Var = (d0) obj;
                int i8 = MenuV2Activity.C;
                d0Var.getClass();
                List<Fragment> fragments = menuV2Activity.getSupportFragmentManager().getFragments();
                fragments.getClass();
                boolean zOnBackPress = false;
                for (int size = fragments.size() - 1; -1 < size; size--) {
                    Fragment fragment2 = fragments.get(size);
                    if ((fragment2 instanceof in.swiggy.android.listingkit.interfaces.h) && (zOnBackPress = ((in.swiggy.android.listingkit.interfaces.h) fragment2).onBackPress())) {
                        if (!zOnBackPress) {
                            d0Var.setEnabled(false);
                            menuV2Activity.onBackPressed();
                        }
                        return Unit.f87273a;
                    }
                }
                if (!zOnBackPress) {
                    d0Var.setEnabled(false);
                    menuV2Activity.onBackPressed();
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.menupage.provider.e eVar8 = (in.swiggy.android.menupage.provider.e) obj2;
                in.swiggy.android.menu.impl.a aVar8 = eVar8.f56525j;
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                listingCardEntity.getClass();
                if (listingCardEntity instanceof MenuItemV2Entity) {
                    MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
                    aVar8.e("MenuFragmentViewModel", menuItemV2Entity.getData().getMenuItem(), menuItemV2Entity.getData().getRestaurant(), menuItemV2Entity.getAnalyticsData(), new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(i3, eVar8, listingCardEntity), false);
                } else if (listingCardEntity instanceof MenuComboEntity) {
                    MenuComboEntity menuComboEntity = (MenuComboEntity) listingCardEntity;
                    MenuComboItem data = menuComboEntity.getData();
                    AnalyticsData analyticsData = menuComboEntity.getAnalyticsData();
                    data.getClass();
                    aVar8.f56022a.setValue(new l(new q(data, analyticsData)));
                }
                return Unit.f87273a;
        }
    }
}
