package androidx.compose.foundation.pager;

import android.util.DisplayMetrics;
import android.view.View;
import androidx.compose.ui.text.x0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.LoadState;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.UploadState;
import in.swiggy.android.feature.collection.n0;
import in.swiggy.android.imPdp.viewmodels.m0;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.BoltMenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.instamart.item.grid.viewModel.k1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.q1;
import in.swiggy.android.widget.rig.compose.factory.p0;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItem;
import in.swiggy.dls.componentkit.menuitem.PriceComparisonStripView;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToingBoldV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4382a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4383c;

    public /* synthetic */ h0(int i2, Object obj, int i3) {
        this.f4382a = i3;
        this.b = i2;
        this.f4383c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:202:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Pair pair;
        int iIntValue;
        int iIntValue2;
        String strT3;
        in.swiggy.android.listingkit.handlers.a aVar;
        in.swiggy.android.listingkit.handlers.a aVar2;
        in.swiggy.android.listingkit.handlers.a aVar3;
        in.swiggy.android.listingkit.handlers.a aVar4;
        in.swiggy.android.listingkit.handlers.a aVar5;
        int i2 = this.f4382a;
        boolean z = true;
        int iN = this.b;
        Object obj = this.f4383c;
        switch (i2) {
            case 0:
                return new c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, iN, (Function0) obj);
            case 1:
                return Integer.valueOf(((x0) ((androidx.collection.i) obj).f2148e).b.d(iN));
            case 2:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler onSyncFailure(): " + ((com.moengage.campaigns.core.internal.model.ulink.g) obj) + " failed with error code " + iN;
            case 3:
                return "RichPush_6.4.1_TemplateHelper scaleBitmap() : Scaled dimensions: width: " + ((Ref$IntRef) obj).f87427a + " height: " + iN;
            case 4:
                return "RichPush_6.4.1_TemplateHelper scaleBitmap() : Scaled dimensions: width: " + ((DisplayMetrics) obj).widthPixels + " height: " + iN;
            case 5:
                return ((com.moengage.sdk.debugger.internal.viewmodel.d) obj).f24883d + " enableDebuggerLogs(): logLevel = " + iN;
            case 6:
                in.swiggy.address.formV2.m mVar = ((in.swiggy.address.formV2.actionHandler.b) obj).f27832a;
                in.swiggy.address.formV2.analytics.b bVar = mVar.f27868i;
                bVar.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar, "click-address-photo", null, null, 14);
                in.swiggy.address.formV2.statemanagers.buildingPhoto.g gVar = mVar.f27866g;
                Iterable<in.swiggy.address.formV2.statemanagers.buildingPhoto.c> iterable = (Iterable) gVar.f27952l.getValue();
                ArrayList arrayList = new ArrayList();
                for (in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar : iterable) {
                    if (cVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.a) {
                        in.swiggy.address.formV2.statemanagers.buildingPhoto.a aVar6 = (in.swiggy.address.formV2.statemanagers.buildingPhoto.a) cVar;
                        if (aVar6.b == UploadState.SUCCESS) {
                            pair = new Pair(cVar.a(), new in.swiggy.address.formV2.statemanagers.buildingPhoto.h(aVar6.f27929a));
                        } else {
                            pair = null;
                        }
                    } else {
                        if (!(cVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.b)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        in.swiggy.address.formV2.statemanagers.buildingPhoto.b bVar2 = (in.swiggy.address.formV2.statemanagers.buildingPhoto.b) cVar;
                        if (bVar2.b == LoadState.LOADED) {
                            String strA = cVar.a();
                            String str = bVar2.f27932c;
                            pair = new Pair(strA, str != null ? new in.swiggy.address.formV2.statemanagers.buildingPhoto.i(str) : null);
                        } else {
                            pair = null;
                        }
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    in.swiggy.address.formV2.statemanagers.buildingPhoto.j jVar = (in.swiggy.address.formV2.statemanagers.buildingPhoto.j) ((Pair) it.next()).b;
                    if (jVar != null) {
                        arrayList2.add(jVar);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    q0 q0Var = gVar.t;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        String str2 = (String) ((Pair) it2.next()).f87263a;
                        if (str2 != null) {
                            arrayList3.add(str2);
                        }
                    }
                    in.swiggy.address.formV2.data.j jVar2 = new in.swiggy.address.formV2.data.j(arrayList2, arrayList3, kotlin.ranges.r.d(iN, 0, arrayList2.size() - 1));
                    q0Var.getClass();
                    q0Var.l(null, jVar2);
                    q0 q0Var2 = gVar.s;
                    Boolean bool = Boolean.TRUE;
                    q0Var2.getClass();
                    q0Var2.l(null, bool);
                }
                return Unit.f87273a;
            case 7:
                return Integer.valueOf(kotlin.ranges.r.d((int) (((Number) ((androidx.compose.animation.core.b) obj).d()).floatValue() * iN), 0, iN - 1));
            case 8:
                in.swiggy.android.dovoucher.viewmodels.f fVar = (in.swiggy.android.dovoucher.viewmodels.f) obj;
                if (iN > 0) {
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = fVar.q;
                    if (cVar2 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    iIntValue = com.facebook.appevents.c.c(iN, cVar2);
                } else {
                    iIntValue = ((Number) fVar.t.getF87262a()).intValue();
                }
                return Integer.valueOf(iIntValue);
            case 9:
                in.swiggy.android.dovoucher.viewmodels.j jVar3 = (in.swiggy.android.dovoucher.viewmodels.j) obj;
                if (iN > 0) {
                    in.swiggy.android.commons.utils.contextservice.c cVar3 = jVar3.q;
                    if (cVar3 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    iIntValue2 = com.facebook.appevents.c.c(iN, cVar3);
                } else {
                    iIntValue2 = ((Number) jVar3.u.getF87262a()).intValue();
                }
                return Integer.valueOf(iIntValue2);
            case 10:
                n0 n0Var = (n0) obj;
                n0Var.p = n0Var.q;
                n0Var.X3(iN);
                n0Var.f48086k.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.discovery.pager.a(iN)));
                return Unit.f87273a;
            case 11:
                in.swiggy.android.imPdp.viewmodels.l0 l0Var = (in.swiggy.android.imPdp.viewmodels.l0) obj;
                ObservableInt observableInt = l0Var.s;
                l0Var.n = iN;
                ObservableBoolean observableBoolean = l0Var.t;
                observableBoolean.f(Intrinsics.e(l0Var.f52912m.get(Integer.valueOf(iN)), Boolean.TRUE));
                ObservableArrayList observableArrayList = l0Var.f52909j;
                observableArrayList.clear();
                ArrayList arrayList4 = l0Var.f52903d;
                observableArrayList.add(arrayList4.get(iN));
                ObservableArrayList<m0> observableArrayList2 = l0Var.f52908i;
                for (m0 m0Var : observableArrayList2) {
                    m0Var.f52919i.f(iN == m0Var.f52915e);
                }
                if (observableBoolean.b) {
                    observableInt.f(-2);
                } else {
                    observableInt.f(((Number) l0Var.r.getF87262a()).intValue());
                }
                observableInt.b();
                m0 m0Var2 = (m0) CollectionsKt.W(iN, observableArrayList2);
                if ((m0Var2 == null || (strT3 = m0Var2.f52914d) == null) && (strT3 = in.swiggy.android.imPdp.viewmodels.l0.T3((in.swiggy.android.mvvm.base.a) arrayList4.get(iN))) == null) {
                    strT3 = "";
                }
                if (!StringsKt.T(strT3)) {
                    l0Var.R3(iN, "click-desc-tab", strT3, false);
                }
                l0Var.q.f(iN);
                return Unit.f87273a;
            case 12:
                RecyclerView recyclerView = (RecyclerView) obj;
                try {
                    if (!in.swiggy.android.instamart_widgets_kit.bindingadapters.f.i(recyclerView, iN - 1)) {
                        in.swiggy.android.instamart_widgets_kit.bindingadapters.f.h(recyclerView, Math.max(iN, 0));
                    }
                    break;
                } catch (Exception unused) {
                    in.swiggy.android.instamart_widgets_kit.bindingadapters.f.h(recyclerView, Math.max(iN, 0));
                }
                return Unit.f87273a;
            case 13:
                in.swiggy.android.mvvm.base.a aVar7 = (in.swiggy.android.mvvm.base.a) obj;
                if (iN <= 3) {
                    if (iN == 3) {
                        in.swiggy.android.widget.rxcards.viewmodels.item.d dVar = (in.swiggy.android.widget.rxcards.viewmodels.item.d) ((in.swiggy.android.widget.rxcards.kit.contracts.a) aVar7);
                        if (dVar.k2) {
                            dVar.m2 = false;
                        } else {
                            dVar.k2 = true;
                            dVar.m2 = true;
                        }
                    } else {
                        ((in.swiggy.android.widget.rxcards.viewmodels.item.d) ((in.swiggy.android.widget.rxcards.kit.contracts.a) aVar7)).k2 = true;
                    }
                }
                in.swiggy.android.widget.rxcards.viewmodels.item.d dVar2 = (in.swiggy.android.widget.rxcards.viewmodels.item.d) ((in.swiggy.android.widget.rxcards.kit.contracts.a) aVar7);
                ObservableFloat observableFloat = dVar2.h2;
                observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                observableFloat.b();
                dVar2.i2.f(true);
                dVar2.j2 = 1.3f;
                return Unit.f87273a;
            case 14:
                View view = (View) obj;
                if (iN != 0) {
                    view.setBackground(view.getContext().getDrawable(iN));
                }
                view.setTag(in.swiggy.android.searchcommons.j.progress_animator_tag, null);
                return Unit.f87273a;
            case 15:
                in.swiggy.android.searchcommons.tabs.n nVar = (in.swiggy.android.searchcommons.tabs.n) obj;
                nVar.f63566d.c(iN * nVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_82dp));
                return Unit.f87273a;
            case 16:
                in.swiggy.android.widget.clustercard.i iVar = (in.swiggy.android.widget.clustercard.i) obj;
                iVar.L = false;
                iVar.k1(iN);
                return Unit.f87273a;
            case 17:
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.f fVar2 = (in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.f) obj;
                boolean z2 = fVar2.f73404l;
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.h hVar = fVar2.f73394a;
                if (z2) {
                    return Unit.f87273a;
                }
                in.swiggy.android.mndutils.m mVar2 = fVar2.b;
                MenuItem menuItem = hVar.f73408c.getMenuItem();
                Restaurant restaurant = hVar.f73409d;
                menuItem.getClass();
                if (mVar2.m(restaurant).getCart().c0(menuItem) <= iN) {
                    return Unit.f87273a;
                }
                p0 p0Var = hVar.p.b;
                if (p0Var == null) {
                    return Unit.f87273a;
                }
                fVar2.c();
                MenuItemV2Entity menuItemV2Entity = fVar2.f73400h;
                menuItemV2Entity.getClass();
                p0Var.f77558a.Q0(menuItemV2Entity);
                return Unit.f87273a;
            case 18:
                return Integer.valueOf(iN - ((k1) obj).l2.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                q1 q1Var = (q1) obj;
                if (q1Var.p0 == WidgetVariant.VARIANT_SPLIT_CARD_ITEM) {
                    iN -= q1Var.T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_38_5dp);
                }
                return Integer.valueOf(iN);
            case 20:
                List list = ((androidx.compose.foundation.lazy.grid.y) obj).h().f3849m;
                if ((list instanceof Collection) && list.isEmpty()) {
                    z = false;
                } else {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (((androidx.compose.foundation.lazy.grid.q) it3.next()).f3850a == iN) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 21:
                in.swiggy.android.widget.rxcards.viewmodels.rdg.b bVar3 = (in.swiggy.android.widget.rxcards.viewmodels.rdg.b) obj;
                int iC0 = bVar3.d().c0(bVar3.f78019a.getMenuItem());
                MenuItemV2Entity menuItemV2Entity2 = bVar3.y1;
                if (menuItemV2Entity2 != null && iC0 > iN && (aVar = bVar3.f78029l) != null) {
                    aVar.Q0(menuItemV2Entity2);
                    bVar3.n();
                    bVar3.W = false;
                }
                return Unit.f87273a;
            case 22:
                in.swiggy.android.widget.rxcards.viewmodels.rdg.e eVar = (in.swiggy.android.widget.rxcards.viewmodels.rdg.e) obj;
                int iC1 = eVar.d().c0(eVar.f78019a.getMenuItem());
                MenuItemV2Entity menuItemV2Entity3 = eVar.A1;
                if (menuItemV2Entity3 != null && iC1 > iN && (aVar2 = eVar.f78029l) != null) {
                    aVar2.Q0(menuItemV2Entity3);
                    eVar.n();
                    eVar.W = false;
                }
                return Unit.f87273a;
            case 23:
                in.swiggy.android.widget.rxcards.viewmodels.rdg.i iVar2 = (in.swiggy.android.widget.rxcards.viewmodels.rdg.i) obj;
                if (iVar2.d().c0(iVar2.f78019a.getMenuItem()) > iN && (aVar3 = iVar2.f78029l) != null) {
                    iVar2.n();
                    aVar3.Q0((BoltMenuItemEntity) iVar2.F.getF87262a());
                    iVar2.W = false;
                }
                return Unit.f87273a;
            case 24:
                in.swiggy.android.widget.rxcards.viewmodels.rig.m mVar3 = (in.swiggy.android.widget.rxcards.viewmodels.rig.m) obj;
                if (mVar3.a().c0(mVar3.f78074a.getMenuItem()) > iN && (aVar4 = mVar3.f78081i) != null) {
                    mVar3.e();
                    MenuItemV2Entity menuItemV2Entity4 = mVar3.G;
                    if (menuItemV2Entity4 == null) {
                        Intrinsics.l("menuItemV2Entity");
                        throw null;
                    }
                    aVar4.Q0(menuItemV2Entity4);
                }
                return Unit.f87273a;
            case 25:
                in.swiggy.android.widget.rxcards.viewmodels.rig.p pVar = (in.swiggy.android.widget.rxcards.viewmodels.rig.p) obj;
                if (pVar.b().c0(pVar.f78088a.getMenuItem()) > iN && (aVar5 = pVar.f78095i) != null) {
                    pVar.h();
                    MenuItemV2Entity menuItemV2Entity5 = pVar.H;
                    if (menuItemV2Entity5 == null) {
                        Intrinsics.l("menuItemV2Entity");
                        throw null;
                    }
                    aVar5.Q0(menuItemV2Entity5);
                }
                return Unit.f87273a;
            case 26:
                HorizontalMenuItem horizontalMenuItem = (HorizontalMenuItem) obj;
                horizontalMenuItem.f80937i = iN;
                if (horizontalMenuItem.f80938j) {
                    int i3 = horizontalMenuItem.f80939k;
                    if (i3 <= 0 || iN != 1) {
                        horizontalMenuItem.f80934f.postDelayed(horizontalMenuItem.f80941m, 3500L);
                    } else {
                        int i4 = horizontalMenuItem.f80940l + 1;
                        horizontalMenuItem.f80940l = i4;
                        if (i4 < i3) {
                            horizontalMenuItem.f80934f.postDelayed(horizontalMenuItem.f80941m, 3500L);
                        }
                    }
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                PriceComparisonStripView priceComparisonStripView = (PriceComparisonStripView) obj;
                priceComparisonStripView.f80960i = iN;
                if (priceComparisonStripView.f80961j && priceComparisonStripView.e()) {
                    int i5 = priceComparisonStripView.f80962k;
                    if (i5 <= 0 || iN != 1) {
                        priceComparisonStripView.f80957f.postDelayed(priceComparisonStripView.o, 3500L);
                    } else {
                        int i6 = priceComparisonStripView.f80963l + 1;
                        priceComparisonStripView.f80963l = i6;
                        if (i6 < i5) {
                            priceComparisonStripView.f80957f.postDelayed(priceComparisonStripView.o, 3500L);
                        }
                    }
                }
                return Unit.f87273a;
            default:
                RecommendedDishFirstRevampedItemToingBoldV2 recommendedDishFirstRevampedItemToingBoldV2 = (RecommendedDishFirstRevampedItemToingBoldV2) obj;
                recommendedDishFirstRevampedItemToingBoldV2.f80978i = iN;
                if (recommendedDishFirstRevampedItemToingBoldV2.f80979j) {
                    int i7 = recommendedDishFirstRevampedItemToingBoldV2.f80980k;
                    if (i7 <= 0 || iN != 1) {
                        recommendedDishFirstRevampedItemToingBoldV2.f80974e.postDelayed(recommendedDishFirstRevampedItemToingBoldV2.f80982m, 3500L);
                    } else {
                        int i8 = recommendedDishFirstRevampedItemToingBoldV2.f80981l + 1;
                        recommendedDishFirstRevampedItemToingBoldV2.f80981l = i8;
                        if (i8 < i7) {
                            recommendedDishFirstRevampedItemToingBoldV2.f80974e.postDelayed(recommendedDishFirstRevampedItemToingBoldV2.f80982m, 3500L);
                        }
                    }
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ h0(Object obj, int i2, int i3) {
        this.f4382a = i3;
        this.f4383c = obj;
        this.b = i2;
    }

    public /* synthetic */ h0(Object obj, Object obj2, int i2, int i3) {
        this.f4382a = i3;
        this.f4383c = obj2;
        this.b = i2;
    }
}
