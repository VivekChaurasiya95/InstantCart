package in.swiggy.android.widget.rig.compose;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewStub;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatImageView;
import com.airbnb.lottie.LottieAnimationView;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardExplicitSignalAction;
import in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.PayModalOfferWidget;
import in.swiggy.dls.componentkit.overlay.Overlay;
import in.swiggy.dls.componentkit.tabs.MediaItemView;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.BuyDealSlotTabLayoutView;
import in.swiggy.dls.do_component_kit.offerwidget.v1.OfferPanelV1;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferPanelV2;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferPanelV3;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.SideNavigationMenuBarWidget;
import in.swiggy.dls.do_component_kit.toptoolbarwidget.ui.DmTopToolBarWidget;
import in.swiggy.swiggylytics.core.eventHandler.CommonEventTable;
import in.swiggy.swiggylytics.core.metadata.EventMetaDao_AppDatabase_Impl;
import in.swiggy.swiggylytics.core.metadata.EventMetaDao_CommonEventsDatabase_Impl;
import in.swiggy.swiggylytics.core.metadata.EventMetaDao_NonConfigAppDatabase_Impl;
import in.swiggy.swiggylytics.core.store.CommonEventsDao_Impl;
import in.swiggy.swiggylytics.core.store.EventDao_AppDatabase_Impl;
import in.swiggy.swiggylytics.core.store.EventDao_NonConfigAppDatabase_Impl;
import in.swiggy.swiggylytics.core.store.EventTable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.cache.DiskLruCache;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class q0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77889a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f77890c;

    public /* synthetic */ q0(int i2, Object obj, Object obj2) {
        this.f77889a = i2;
        this.b = obj;
        this.f77890c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        String str2;
        String str3;
        int i2 = this.f77889a;
        int i3 = 6;
        Object obj2 = this.f77890c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                RigRestaurantCardExplicitSignalAction rigRestaurantCardExplicitSignalAction = (RigRestaurantCardExplicitSignalAction) obj;
                rigRestaurantCardExplicitSignalAction.getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, Haptic.Weak);
                ((Function1) obj2).invoke(new in.swiggy.android.widget.rig.compose.kit.h0(rigRestaurantCardExplicitSignalAction));
                return Unit.f87273a;
            case 1:
                SharedPreferences sharedPreferences = (SharedPreferences) ((in.swiggy.android.searchresults.guidedsearch.d) obj3).b;
                boolean zBooleanValue = Boolean.valueOf(sharedPreferences.getBoolean("IS_MENU_ON_PAUSE", true)).booleanValue();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean("CART_CHANGED", true);
                editorEdit.putBoolean("IS_CART_CHANGED_FROM_MENU", !zBooleanValue);
                editorEdit.apply();
                ((Function0) obj2).invoke();
                return Unit.f87273a;
            case 2:
                in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) obj2;
                in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
                bVar.getClass();
                if (((Boolean) ((Function0) obj3).invoke()).booleanValue()) {
                    h0Var.t.invoke(bVar);
                }
                return Unit.f87273a;
            case 3:
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                String str4 = ((in.swiggy.android.widget.search.error.compose.b) obj3).f78120a;
                androidx.compose.ui.semantics.y.h(b0Var, str4);
                androidx.compose.ui.semantics.y.l(b0Var, 0);
                androidx.compose.ui.semantics.y.e(b0Var, str4, new in.swiggy.android.track.v4.ui.orderinfo.widgets.i(8, (Function0) obj2));
                return Unit.f87273a;
            case 4:
                Function0 function0 = (Function0) obj3;
                androidx.compose.ui.graphics.m0 m0Var = (androidx.compose.ui.graphics.m0) obj2;
                androidx.compose.ui.node.h0 h0Var2 = (androidx.compose.ui.node.h0) obj;
                h0Var2.getClass();
                h0Var2.a();
                androidx.compose.ui.graphics.drawscope.b bVar2 = h0Var2.f7814a;
                androidx.work.impl.model.z zVar = bVar2.b;
                long jY = zVar.y();
                zVar.k().save();
                try {
                    androidx.appcompat.app.v vVar = (androidx.appcompat.app.v) zVar.b;
                    androidx.work.impl.model.z zVar2 = (androidx.work.impl.model.z) vVar.b;
                    vVar.B((Float.intBitsToFloat((int) (zVar2.y() >> 32)) * 2.0f * ((Number) function0.invoke()).floatValue()) + (-Float.intBitsToFloat((int) (zVar2.y() >> 32))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    vVar.v(com.bumptech.glide.e.l(zVar2.y()), 20.0f);
                    androidx.compose.ui.graphics.drawscope.d.A(h0Var2, m0Var, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar2.h() >> 32)) * (-2.0f))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar2.h() & 4294967295L)) * (-2.0f))) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar2.h() >> 32)) * 6.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar2.h() & 4294967295L)) * 6.0f)) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 56);
                    return Unit.f87273a;
                } finally {
                    defpackage.w.C(zVar, jY);
                }
            case 5:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj3;
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = (in.swiggy.android.tejas.commons.feature.dishfirst.a) obj2;
                String str5 = (String) obj;
                str5.getClass();
                if (!"INVALID".equalsIgnoreCase(str5)) {
                    String lowerCase = str5.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    linkedHashMap.put(PaymentConstants.OFFER_APPLIED, lowerCase);
                    linkedHashMap.put("shown_price", String.valueOf(aVar.getMenuItem().getMenuItem().mFinalPrice));
                    linkedHashMap.put("actual_price", String.valueOf(aVar.getMenuItem().getMenuItem().mPrice));
                }
                return Unit.f87273a;
            case 6:
                PayModalOfferWidget payModalOfferWidget = (PayModalOfferWidget) obj2;
                ((Integer) obj).getClass();
                int i4 = PayModalOfferWidget.f80285e;
                String str6 = ((in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.b) obj3).f80267c;
                if (str6 != null && str6.length() > 0) {
                    DLSLottieAnimationView dLSLottieAnimationView = payModalOfferWidget.b.y;
                    dLSLottieAnimationView.setVisibility(0);
                    dLSLottieAnimationView.setAnimationFromUrl(str6);
                    dLSLottieAnimationView.j();
                }
                return Unit.f87273a;
            case 7:
                com.google.android.material.datepicker.c cVar = (com.google.android.material.datepicker.c) obj3;
                in.swiggy.dls.componentkit.overflow.datamodels.e eVar = (in.swiggy.dls.componentkit.overflow.datamodels.e) obj2;
                in.swiggy.dls.componentkit.overflow.datamodels.a aVar2 = (in.swiggy.dls.componentkit.overflow.datamodels.a) obj;
                if (aVar2 != null) {
                    PopupWindow popupWindow = (PopupWindow) cVar.f22073d;
                    View contentView = popupWindow != null ? popupWindow.getContentView() : null;
                    if (contentView != null) {
                        in.swiggy.android.widget.grid.meals.view.di.a.C(contentView, Haptic.Neutral);
                    }
                    eVar.f81463d.invoke(aVar2);
                }
                return Unit.f87273a;
            case 8:
                ImageCard imageCard = (ImageCard) obj3;
                in.swiggy.dls.componentkit.overlay.f fVar = (in.swiggy.dls.componentkit.overlay.f) obj2;
                View view = (View) obj;
                view.getClass();
                if (view instanceof Overlay) {
                    fVar.b = Math.round(imageCard.getMeasuredWidth() / (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0f));
                    ((Overlay) view).setDataModel(fVar);
                }
                return Unit.f87273a;
            case 9:
                MediaItemView mediaItemView = (MediaItemView) obj3;
                in.swiggy.dls.componentkit.tabs.e eVar2 = (in.swiggy.dls.componentkit.tabs.e) obj2;
                View view2 = (View) obj;
                int i5 = MediaItemView.f82108e;
                view2.getClass();
                AppCompatImageView appCompatImageView = (AppCompatImageView) view2;
                mediaItemView.f82110c = appCompatImageView;
                in.swiggy.android.dls.imageloading.a aVar3 = eVar2.b;
                aVar3.b.R(aVar3.f45171a.b(mediaItemView.getMeasuredHeight(), mediaItemView.getMeasuredWidth(), eVar2.f82133a), new in.swiggy.android.notificationkit.utils.j(i3, mediaItemView, appCompatImageView, eVar2));
                ((ViewStub) mediaItemView.f82109a.b).setVisibility(0);
                return Unit.f87273a;
            case 10:
                MediaItemView mediaItemView2 = (MediaItemView) obj3;
                in.swiggy.dls.componentkit.tabs.f fVar2 = (in.swiggy.dls.componentkit.tabs.f) obj2;
                View view3 = (View) obj;
                int i6 = MediaItemView.f82108e;
                view3.getClass();
                LottieAnimationView lottieAnimationView = (LottieAnimationView) view3;
                mediaItemView2.f82111d = lottieAnimationView;
                com.airbnb.lottie.d0 d0VarK = com.airbnb.lottie.n.k(mediaItemView2.getContext(), fVar2.f82135a);
                d0VarK.b(new in.swiggy.android.commonsui.bindingadapters.k(i3, mediaItemView2, lottieAnimationView, fVar2));
                d0VarK.a(new com.swiggy.android.dw.renderer.view.ui.view.e(9, mediaItemView2, fVar2));
                ((ViewStub) mediaItemView2.f82109a.f44994c).setVisibility(0);
                return Unit.f87273a;
            case 11:
                BuyDealSlotTabLayoutView buyDealSlotTabLayoutView = (BuyDealSlotTabLayoutView) obj2;
                int iIntValue = ((Integer) obj).intValue();
                int i7 = BuyDealSlotTabLayoutView.f82609g;
                in.swiggy.dls.do_component_kit.offerwidget.model.h hVar = (in.swiggy.dls.do_component_kit.offerwidget.model.h) CollectionsKt.W(iIntValue, (ArrayList) obj3);
                if ((hVar == null || !hVar.f83000g) && buyDealSlotTabLayoutView.b != iIntValue) {
                    buyDealSlotTabLayoutView.b = iIntValue;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar4 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c = null;
                    Iterator it = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82594k.iterator();
                    while (it.hasNext()) {
                        ((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e) it.next()).i();
                    }
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82587d = null;
                    Iterator it2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82595l.iterator();
                    while (it2.hasNext()) {
                        ((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d) it2.next()).J();
                    }
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.g();
                    buyDealSlotTabLayoutView.o(iIntValue);
                    List list = buyDealSlotTabLayoutView.model;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b bVar3 = list != null ? (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b) CollectionsKt.W(iIntValue, list) : null;
                    if (bVar3 != null) {
                        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.l(bVar3, false);
                    }
                }
                return Unit.f87273a;
            case 12:
                OfferPanelV1 offerPanelV1 = (OfferPanelV1) obj3;
                in.swiggy.dls.do_component_kit.offerwidget.model.g gVar = (in.swiggy.dls.do_component_kit.offerwidget.model.g) obj2;
                int iIntValue2 = ((Integer) obj).intValue();
                int i8 = OfferPanelV1.n;
                if (iIntValue2 != -1) {
                    in.swiggy.dls.do_component_kit.offerwidget.model.j jVar = (in.swiggy.dls.do_component_kit.offerwidget.model.j) CollectionsKt.W(iIntValue2, gVar.f82986d);
                    if (jVar != null && (str = jVar.b) != null) {
                        gVar.f82994l.invoke(gVar.f82984a, str);
                    }
                    offerPanelV1.f83050c.i(iIntValue2, true);
                }
                return Unit.f87273a;
            case 13:
                OfferPanelV2 offerPanelV2 = (OfferPanelV2) obj3;
                in.swiggy.dls.do_component_kit.offerwidget.model.g gVar2 = (in.swiggy.dls.do_component_kit.offerwidget.model.g) obj2;
                int iIntValue3 = ((Integer) obj).intValue();
                int i9 = OfferPanelV2.q;
                if (iIntValue3 != -1) {
                    in.swiggy.dls.do_component_kit.offerwidget.model.j jVar2 = (in.swiggy.dls.do_component_kit.offerwidget.model.j) CollectionsKt.W(iIntValue3, gVar2.f82986d);
                    if (jVar2 != null && (str2 = jVar2.b) != null) {
                        gVar2.f82994l.invoke(gVar2.f82984a, str2);
                    }
                    offerPanelV2.f83088c.i(iIntValue3, true);
                }
                return Unit.f87273a;
            case 14:
                OfferPanelV3 offerPanelV3 = (OfferPanelV3) obj3;
                in.swiggy.dls.do_component_kit.offerwidget.model.g gVar3 = (in.swiggy.dls.do_component_kit.offerwidget.model.g) obj2;
                int iIntValue4 = ((Integer) obj).intValue();
                int i10 = OfferPanelV3.n;
                if (iIntValue4 != -1) {
                    in.swiggy.dls.do_component_kit.offerwidget.model.j jVar3 = (in.swiggy.dls.do_component_kit.offerwidget.model.j) CollectionsKt.W(iIntValue4, gVar3.f82986d);
                    if (jVar3 != null && (str3 = jVar3.b) != null) {
                        gVar3.f82994l.invoke(gVar3.f82984a, str3);
                    }
                    offerPanelV3.f83160h.i(iIntValue4, true);
                }
                return Unit.f87273a;
            case 15:
                SideNavigationMenuBarWidget sideNavigationMenuBarWidget = (SideNavigationMenuBarWidget) obj3;
                in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b bVar4 = (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) obj;
                int i11 = SideNavigationMenuBarWidget.f83226j;
                bVar4.getClass();
                sideNavigationMenuBarWidget.f83234i.x.postDelayed(new androidx.camera.camera2.internal.i(sideNavigationMenuBarWidget, 27), 1000L);
                ((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.f) obj2).f83221g.invoke(bVar4);
                return Unit.f87273a;
            case 16:
                in.swiggy.dls.do_component_kit.toptoolbarwidget.model.d dVar = (in.swiggy.dls.do_component_kit.toptoolbarwidget.model.d) obj;
                int i12 = DmTopToolBarWidget.f83251d;
                dVar.getClass();
                ((in.swiggy.dls.do_component_kit.toptoolbarwidget.model.c) obj3).f83243g.invoke(dVar);
                PopupWindow popupWindow2 = (PopupWindow) ((DmTopToolBarWidget) obj2).f83253c.b;
                if (popupWindow2 != null) {
                    popupWindow2.dismiss();
                }
                return Unit.f87273a;
            case 17:
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.getClass();
                w0Var.F(((Number) ((androidx.compose.animation.core.b) obj3).d()).floatValue() * ((Number) ((androidx.compose.runtime.h1) obj2).getValue()).intValue());
                return Unit.f87273a;
            case 18:
                androidx.sqlite.a aVar5 = (androidx.sqlite.a) obj;
                aVar5.getClass();
                ((EventMetaDao_AppDatabase_Impl) obj3).b.f(aVar5, (ArrayList) obj2);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.sqlite.a aVar6 = (androidx.sqlite.a) obj;
                aVar6.getClass();
                ((EventMetaDao_CommonEventsDatabase_Impl) obj3).b.f(aVar6, (ArrayList) obj2);
                return Unit.f87273a;
            case 20:
                androidx.sqlite.a aVar7 = (androidx.sqlite.a) obj;
                aVar7.getClass();
                ((EventMetaDao_NonConfigAppDatabase_Impl) obj3).b.f(aVar7, (ArrayList) obj2);
                return Unit.f87273a;
            case 21:
                androidx.sqlite.a aVar8 = (androidx.sqlite.a) obj;
                aVar8.getClass();
                ((CommonEventsDao_Impl) obj3).b.g(aVar8, (CommonEventTable[]) obj2);
                return Unit.f87273a;
            case 22:
                androidx.sqlite.a aVar9 = (androidx.sqlite.a) obj;
                aVar9.getClass();
                ((EventDao_AppDatabase_Impl) obj3).b.g(aVar9, (EventTable[]) obj2);
                return Unit.f87273a;
            case 23:
                androidx.sqlite.a aVar10 = (androidx.sqlite.a) obj;
                aVar10.getClass();
                ((EventDao_AppDatabase_Impl) obj3).b.e(aVar10, (EventTable) obj2);
                return Unit.f87273a;
            case 24:
                androidx.sqlite.a aVar11 = (androidx.sqlite.a) obj;
                aVar11.getClass();
                ((EventDao_NonConfigAppDatabase_Impl) obj3).b.e(aVar11, (EventTable) obj2);
                return Unit.f87273a;
            default:
                return DiskLruCache.Editor.newSink$lambda$0$0((DiskLruCache) obj3, (DiskLruCache.Editor) obj2, (IOException) obj);
        }
    }
}
