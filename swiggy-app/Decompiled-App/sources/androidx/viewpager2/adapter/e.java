package androidx.viewpager2.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w1;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dogallery.ui.DineoutMenuFragment;
import in.swiggy.android.feature.dbbpopup.view.BottomBarPopup;
import in.swiggy.android.menupage.viewmodel.q;
import in.swiggy.android.mxn.grid.viewmodels.SwipeDirection;
import in.swiggy.android.mxn.grid.viewmodels.d0;
import in.swiggy.android.mxn.grid.viewmodels.f0;
import in.swiggy.android.reels.fragment.ReelsFragment;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferTabbedPageV3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends androidx.viewpager2.widget.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12260a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f12260a = i2;
        this.b = obj;
    }

    @Override // androidx.viewpager2.widget.j
    public void a(int i2) {
        int i3;
        RecyclerView recyclerView;
        View view;
        w1 w1VarL;
        View view2;
        int i4 = this.f12260a;
        int i5 = 0;
        Object obj = this.b;
        switch (i4) {
            case 0:
                ((h) obj).d(false);
                break;
            case 3:
                f0 f0Var = (f0) obj;
                int i6 = f0Var.b;
                ViewPager2 viewPager2 = f0Var.f59578a;
                if (i2 == 0) {
                    int currentItem = viewPager2.getCurrentItem();
                    int i7 = 1;
                    if (i6 == 0) {
                        i3 = 0;
                    } else {
                        i3 = ((currentItem - 1) % i6) + 1;
                        if (i3 < 1) {
                            i3 += i6;
                        }
                    }
                    View childAt = viewPager2.getChildAt(0);
                    RecyclerView recyclerView2 = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
                    if (recyclerView2 != null && (w1VarL = recyclerView2.L(currentItem)) != null && (view2 = w1VarL.f11577a) != null) {
                        view2.setAlpha(1.0f);
                        view2.setScaleX(1.0f);
                        view2.setScaleY(1.0f);
                    }
                    if (f0Var.f59582f != -1) {
                        SwipeDirection swipeDirection = f0Var.f59583g;
                        if (swipeDirection == SwipeDirection.RIGHT) {
                            View childAt2 = viewPager2.getChildAt(0);
                            recyclerView = childAt2 instanceof RecyclerView ? (RecyclerView) childAt2 : null;
                            if (recyclerView != null) {
                                int currentItem2 = viewPager2.getCurrentItem();
                                if (i6 != 0 && (i5 = ((currentItem2 - 1) % i6) + 1) < 1) {
                                    i5 += i6;
                                }
                                w1 w1VarL2 = recyclerView.L(i5);
                                if (w1VarL2 != null && (view = w1VarL2.f11577a) != null) {
                                    view.setTranslationX(25.0f);
                                    androidx.dynamicanimation.animation.h hVar = new androidx.dynamicanimation.animation.h(view, androidx.dynamicanimation.animation.h.n, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    androidx.dynamicanimation.animation.i iVar = new androidx.dynamicanimation.animation.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                    iVar.c(50.0f);
                                    iVar.a(0.75f);
                                    hVar.f10512l = iVar;
                                    hVar.h();
                                }
                            }
                        } else if (!f0Var.f59581e && (swipeDirection == SwipeDirection.LEFT || swipeDirection == SwipeDirection.NO_SWIPE)) {
                            View childAt3 = viewPager2.getChildAt(0);
                            recyclerView = childAt3 instanceof RecyclerView ? (RecyclerView) childAt3 : null;
                            if (recyclerView != null) {
                                in.swiggy.android.mxn.grid.viewmodels.c cVar = new in.swiggy.android.mxn.grid.viewmodels.c(f0Var, recyclerView);
                                if (viewPager2.getCurrentItem() == 1) {
                                    recyclerView.postDelayed(new d0(cVar, i7), 100L);
                                } else {
                                    cVar.invoke();
                                }
                            }
                        }
                    }
                    f0Var.f59582f = i3;
                }
                break;
            case 4:
                ((ReelsFragment) obj).B1().getClass();
                break;
        }
    }

    @Override // androidx.viewpager2.widget.j
    public void b(int i2, float f2, int i3) {
        switch (this.f12260a) {
            case 4:
                ((ReelsFragment) this.b).B1().getClass();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager2.widget.j
    public final void c(int i2) {
        in.swiggy.android.dogallery.ui.k kVar;
        String str;
        String str2;
        String str3;
        String requestId;
        String str4;
        String str5;
        String str6;
        String str7;
        int i3 = this.f12260a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                ((h) obj).d(false);
                break;
            case 1:
                DineoutMenuFragment dineoutMenuFragment = (DineoutMenuFragment) obj;
                int i4 = DineoutMenuFragment.A1;
                dineoutMenuFragment.I1(i2);
                dineoutMenuFragment.J1(i2);
                in.swiggy.android.dogallery.ui.i iVar = dineoutMenuFragment.c0;
                if (iVar != null && (kVar = (in.swiggy.android.dogallery.ui.k) iVar.f47128i) != null) {
                    kVar.v.onVideoViewStateChanged(LifeCycleVideoViewConstants.ON_DISAPPEARED);
                    break;
                }
                break;
            case 2:
                BottomBarPopup bottomBarPopup = (BottomBarPopup) obj;
                in.swiggy.android.feature.dbbpopup.datamodel.b bVar = bottomBarPopup.f48377e;
                if (bVar != null) {
                    bottomBarPopup.b(i2);
                    in.swiggy.android.feature.dbbpopup.view.utils.timer.a aVar = bottomBarPopup.f48378f;
                    if (aVar != null) {
                        aVar.b();
                    }
                    bVar.q.f48289c.invoke(Integer.valueOf(i2));
                }
                break;
            case 3:
                break;
            case 4:
                ReelsFragment reelsFragment = (ReelsFragment) obj;
                if (i2 < ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R.size() && i2 >= 0) {
                    in.swiggy.android.reels.player.impl.d dVarB1 = reelsFragment.B1();
                    if (dVarB1 == null) {
                        dVarB1 = null;
                    }
                    if (dVarB1 != null) {
                        dVarB1.o = false;
                    }
                    T t = ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R.get(i2);
                    in.swiggy.android.mxn.feature.reels.a aVar2 = t instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) t : null;
                    if (reelsFragment.A1 != i2) {
                        Object objW = CollectionsKt.W(i2 - 1, ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R);
                        in.swiggy.android.mxn.feature.reels.a aVar3 = objW instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) objW : null;
                        long jB = 0;
                        if ((aVar3 != null ? Intrinsics.e(aVar3.f59120f, Boolean.TRUE) : false) && aVar3 != null) {
                            jB = aVar3.b();
                        }
                        long j2 = jB;
                        long jE = reelsFragment.B1().e(reelsFragment.A1);
                        String str8 = "";
                        if (aVar3 instanceof in.swiggy.android.reels.viewmodel.b) {
                            in.swiggy.android.reels.viewmodel.b bVar2 = (in.swiggy.android.reels.viewmodel.b) aVar3;
                            ReelListingEntity reelListingEntity = bVar2.f62513i;
                            LinkedHashSet linkedHashSet = bVar2.w;
                            in.swiggy.android.mxn.feature.reels.analytics.b bVar3 = ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).f62459g;
                            String strE = reelListingEntity.getData().e();
                            int i5 = bVar2.f62514j;
                            String strQ = reelListingEntity.getData().q();
                            boolean z = reelsFragment.A1 < i2;
                            boolean zE = Intrinsics.e(bVar2.f59120f, Boolean.TRUE);
                            in.swiggy.android.mxn.feature.reels.usecase.a aVar4 = bVar2.f62516l;
                            if (aVar4 != null && (str7 = aVar4.f59134a) != null) {
                                str8 = str7;
                            }
                            ArrayList arrayList = new ArrayList(b0.q(linkedHashSet, 10));
                            Iterator it = linkedHashSet.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((in.swiggy.android.tejas.commons.feature.reels.a) it.next()).b());
                            }
                            ArrayList arrayList2 = new ArrayList(b0.q(linkedHashSet, 10));
                            Iterator it2 = linkedHashSet.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(((in.swiggy.android.tejas.commons.feature.reels.a) it2.next()).d());
                            }
                            ArrayList arrayList3 = new ArrayList(b0.q(linkedHashSet, 10));
                            Iterator it3 = linkedHashSet.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add(((in.swiggy.android.tejas.commons.feature.reels.a) it3.next()).c());
                            }
                            bVar3.getClass();
                            strE.getClass();
                            strQ.getClass();
                            in.swiggy.android.analytics.interfaces.a aVar5 = bVar3.b;
                            aVar5.a(aVar5.s(bVar3.f59124a, "reels_scroll", strE, i5, "-", p0.g(new Pair("reel_id", strQ), new Pair("source", str8), new Pair("render_flag", String.valueOf(zE)), new Pair("watched_time", String.valueOf(j2 / 1000)), new Pair("reel_time", String.valueOf(jE / 1000)), new Pair("scroll_direction", z ? "upwards" : "downwards"), new Pair("offer_id", CollectionsKt.b0(arrayList, ",", null, null, new q(26), 30)), new Pair("offer_title", CollectionsKt.b0(arrayList2, ",", null, null, new q(27), 30)), new Pair("offer_deal_category", CollectionsKt.b0(arrayList3, ",", null, null, new q(28), 30)))));
                        } else if (aVar3 instanceof in.swiggy.android.mxn.feature.reels.d) {
                            in.swiggy.android.mxn.feature.reels.d dVar = (in.swiggy.android.mxn.feature.reels.d) aVar3;
                            ReelListingEntity reelListingEntity2 = dVar.f59126i;
                            in.swiggy.android.mxn.feature.reels.analytics.b bVar4 = ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).f62459g;
                            Restaurant restaurantJ = reelListingEntity2.getData().j();
                            String str9 = (restaurantJ == null || (str6 = restaurantJ.mId) == null) ? "" : str6;
                            MenuItem menuItemG = reelListingEntity2.getData().g();
                            String str10 = (menuItemG == null || (str5 = menuItemG.mId) == null) ? "" : str5;
                            int i6 = dVar.f59127j;
                            String strB = reelListingEntity2.getData().b();
                            in.swiggy.android.mxn.feature.reels.usecase.a aVar6 = dVar.f59128k;
                            String str11 = (aVar6 == null || (str4 = aVar6.f59134a) == null) ? "" : str4;
                            RequestContextMetadata contextMetadata = reelListingEntity2.getContextMetadata();
                            String str12 = (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) ? "" : requestId;
                            RequestContextMetadata contextMetadata2 = reelListingEntity2.getContextMetadata();
                            String str13 = (contextMetadata2 == null || (str3 = contextMetadata2.getMetaData().get("veg_mode_state")) == null) ? "" : str3;
                            RequestContextMetadata contextMetadata3 = reelListingEntity2.getContextMetadata();
                            String str14 = (contextMetadata3 == null || (str2 = contextMetadata3.getMetaData().get("filter_applied")) == null) ? "" : str2;
                            RequestContextMetadata contextMetadata4 = reelListingEntity2.getContextMetadata();
                            bVar4.c(str9, str10, i6, strB, j2, jE, str11, str12, str13, str14, (contextMetadata4 == null || (str = contextMetadata4.getMetaData().get("filter_state")) == null) ? "" : str);
                        }
                    }
                    in.swiggy.android.reels.player.impl.d dVarB2 = reelsFragment.B1();
                    dVarB2.l(i2, ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).X3());
                    dVarB2.l(i2 - 1, false);
                    dVarB2.l(i2 + 1, false);
                    Object objW2 = CollectionsKt.W(reelsFragment.A1, ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R);
                    in.swiggy.android.mxn.feature.reels.a aVar7 = objW2 instanceof in.swiggy.android.mxn.feature.reels.a ? (in.swiggy.android.mxn.feature.reels.a) objW2 : null;
                    if (aVar7 != null) {
                        aVar7.f59122h.a();
                    }
                    reelsFragment.A1 = i2;
                    if (aVar2 != null ? Intrinsics.e(aVar2.f59120f, Boolean.TRUE) : false) {
                        aVar2.g();
                        aVar2.f();
                    } else if (aVar2 != null) {
                        aVar2.g();
                    }
                    if ((i2 == ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R.size() - 3 || ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R.size() < 3) && ((in.swiggy.android.reels.fragment.e) reelsFragment.u1()).R.size() != 0) {
                        in.swiggy.android.reels.fragment.e eVar = (in.swiggy.android.reels.fragment.e) reelsFragment.u1();
                        if (((in.swiggy.android.pagination.d) eVar.S.getF87262a()).f61614k && !eVar.Q) {
                            eVar.Z3();
                        }
                    }
                    reelsFragment.A1().f62508f = i2;
                    break;
                }
                break;
            case 5:
                try {
                    ViewPager2 viewPager2 = (ViewPager2) ((WeakReference) obj).get();
                    if (viewPager2 != null) {
                        in.swiggy.android.dodineoutwidgets.di.a.U(viewPager2, i2);
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                int i7 = OfferTabbedPageV3.f83166j;
                ((OfferTabbedPageV3) obj).l(i2);
                break;
        }
    }

    private final void d(int i2) {
    }
}
