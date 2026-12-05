package in.swiggy.android.clusterwidget;

import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.z;
import app.rive.runtime.kotlin.RiveAnimationView;
import in.swiggy.android.commonapp.databinding.a1;
import in.swiggy.android.commonapp.databinding.c2;
import in.swiggy.android.commonapp.databinding.h2;
import in.swiggy.android.commonapp.databinding.j4;
import in.swiggy.android.commonapp.databinding.q0;
import in.swiggy.android.commonapp.databinding.z0;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.pageviewmodels.k;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.food.fragment.FoodDiscoveryFragment;
import in.swiggy.android.food.pageviewmodels.y;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListResultsFragment;
import in.swiggy.android.view.SwiggyToolbar;
import in.swiggy.dls.componentkit.databinding.d0;
import in.swiggy.dls.componentkit.menuitem.DealRushOfferDataModel;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItem;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemV2;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToing;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToingBoldV2;
import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToingV2;
import in.swiggy.dls.componentkit.menuitem.RecommendedMenuItem;
import in.swiggy.dls.componentkit.menuitem.RecommendedMenuItemValueOffer;
import in.swiggy.dls.componentkit.menuitem.c0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantListItem;
import in.swiggy.dls.componentkit.srp.CompactMenuItem;
import in.swiggy.dls.componentkit.srp.CompactMenuItemV2;
import in.swiggy.dls.toing.componentkit.unavailableButton.UnavailableItemButtonToingVariant;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements ViewStub.OnInflateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31172a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31173c;

    public /* synthetic */ e(int i2, Object obj, Object obj2) {
        this.f31172a = i2;
        this.b = obj;
        this.f31173c = obj2;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        androidx.compose.runtime.internal.b bVar;
        androidx.compose.runtime.internal.b bVar2;
        androidx.compose.runtime.internal.b bVar3;
        androidx.compose.runtime.internal.b bVar4;
        SwiggyToolbar swiggyToolbar;
        Resources resources;
        Resources resources2;
        int i2 = this.f31172a;
        final int i3 = 2;
        final int i4 = 1;
        final int dimensionPixelSize = 0;
        Object obj = this.f31173c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ClusterWidget clusterWidget = (ClusterWidget) obj2;
                in.swiggy.android.clusterwidget.datamodel.d dVar = (in.swiggy.android.clusterwidget.datamodel.d) obj;
                int i5 = ClusterWidget.C;
                int i6 = p.background_rive;
                RiveAnimationView riveAnimationView = (RiveAnimationView) com.facebook.appevents.c.u(view, i6);
                if (riveAnimationView == null) {
                    com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i6)));
                    return;
                }
                FrameLayout frameLayout = (FrameLayout) view;
                clusterWidget.n = new in.swiggy.android.clusterwidget.databinding.g(frameLayout, (View) riveAnimationView, frameLayout, 0);
                clusterWidget.r(dVar);
                return;
            case 1:
                ClusterWidget clusterWidget2 = (ClusterWidget) obj2;
                int i7 = ClusterWidget.C;
                clusterWidget2.f31096m = (in.swiggy.android.clusterwidget.databinding.f) androidx.databinding.h.a(view);
                clusterWidget2.q((in.swiggy.android.clusterwidget.datamodel.c) obj);
                return;
            case 2:
                final DiscoveryFragment discoveryFragment = (DiscoveryFragment) obj2;
                final in.swiggy.android.discovery.fragmentcallback.e eVar = (in.swiggy.android.discovery.fragmentcallback.e) obj;
                final z zVar = (z) ((z0) discoveryFragment.t1()).A.b;
                if (zVar != null) {
                    zVar.N(225, discoveryFragment.u1());
                    zVar.J(discoveryFragment);
                    zVar.j();
                    boolean z = zVar instanceof a1;
                    a1 a1Var = z ? (a1) zVar : null;
                    if (a1Var != null && (bVar4 = a1Var.A) != null) {
                        bVar4.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.discovery.fragmentcallback.d
                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub2, View view2) {
                                q0 q0Var;
                                int i8 = dimensionPixelSize;
                                int i9 = 3;
                                DiscoveryFragment discoveryFragment2 = discoveryFragment;
                                e eVar2 = eVar;
                                z zVar2 = zVar;
                                switch (i8) {
                                    case 0:
                                        a1 a1Var2 = (a1) zVar2;
                                        z zVar3 = (z) a1Var2.A.b;
                                        if (zVar3 != null) {
                                            q0Var = zVar3 instanceof q0 ? (q0) zVar3 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var2.x.o(new in.swiggy.android.clusterwidget.e(i9, a1Var2, eVar2));
                                            DiscoveryFragment discoveryFragment3 = eVar2.f41947a;
                                            discoveryFragment3.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment3);
                                            zVar3.N(225, discoveryFragment2.u1());
                                            zVar3.J(discoveryFragment2);
                                            zVar3.j();
                                        }
                                        break;
                                    case 1:
                                        a1 a1Var3 = (a1) zVar2;
                                        z zVar4 = (z) a1Var3.z.b;
                                        if (zVar4 != null) {
                                            q0Var = zVar4 instanceof q0 ? (q0) zVar4 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var3.x.o(new in.swiggy.android.clusterwidget.e(i9, a1Var3, eVar2));
                                            DiscoveryFragment discoveryFragment4 = eVar2.f41947a;
                                            discoveryFragment4.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment4);
                                            zVar4.N(225, discoveryFragment2.u1());
                                            zVar4.J(discoveryFragment2);
                                            zVar4.j();
                                        }
                                        break;
                                    case 2:
                                        a1 a1Var4 = (a1) zVar2;
                                        z zVar5 = (z) a1Var4.G.b;
                                        if (zVar5 != null) {
                                            q0Var = zVar5 instanceof q0 ? (q0) zVar5 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var4.x.o(new in.swiggy.android.clusterwidget.e(i9, a1Var4, eVar2));
                                            DiscoveryFragment discoveryFragment5 = eVar2.f41947a;
                                            discoveryFragment5.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment5);
                                            zVar5.N(225, discoveryFragment2.u1());
                                            zVar5.J(discoveryFragment2);
                                            zVar5.j();
                                            ((k) discoveryFragment2.u1()).t4().w4().e4();
                                        }
                                        break;
                                    default:
                                        a1 a1Var5 = (a1) zVar2;
                                        z zVar6 = (z) a1Var5.H.b;
                                        if (zVar6 != null) {
                                            q0Var = zVar6 instanceof q0 ? (q0) zVar6 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var5.x.o(new in.swiggy.android.clusterwidget.e(i9, a1Var5, eVar2));
                                            DiscoveryFragment discoveryFragment6 = eVar2.f41947a;
                                            discoveryFragment6.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment6);
                                            zVar6.N(225, discoveryFragment2.u1());
                                            zVar6.J(discoveryFragment2);
                                            zVar6.j();
                                            ((k) discoveryFragment2.u1()).t4().w4().e4();
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    a1 a1Var2 = z ? (a1) zVar : null;
                    if (a1Var2 != null && (bVar3 = a1Var2.z) != null) {
                        bVar3.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.discovery.fragmentcallback.d
                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub2, View view2) {
                                q0 q0Var;
                                int i8 = i4;
                                int i9 = 3;
                                DiscoveryFragment discoveryFragment2 = discoveryFragment;
                                e eVar2 = eVar;
                                z zVar2 = zVar;
                                switch (i8) {
                                    case 0:
                                        a1 a1Var3 = (a1) zVar2;
                                        z zVar3 = (z) a1Var3.A.b;
                                        if (zVar3 != null) {
                                            q0Var = zVar3 instanceof q0 ? (q0) zVar3 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var3.x.o(new in.swiggy.android.clusterwidget.e(i9, a1Var3, eVar2));
                                            DiscoveryFragment discoveryFragment3 = eVar2.f41947a;
                                            discoveryFragment3.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment3);
                                            zVar3.N(225, discoveryFragment2.u1());
                                            zVar3.J(discoveryFragment2);
                                            zVar3.j();
                                        }
                                        break;
                                    case 1:
                                        a1 a1Var4 = (a1) zVar2;
                                        z zVar4 = (z) a1Var4.z.b;
                                        if (zVar4 != null) {
                                            q0Var = zVar4 instanceof q0 ? (q0) zVar4 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var4.x.o(new in.swiggy.android.clusterwidget.e(i9, a1Var4, eVar2));
                                            DiscoveryFragment discoveryFragment4 = eVar2.f41947a;
                                            discoveryFragment4.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment4);
                                            zVar4.N(225, discoveryFragment2.u1());
                                            zVar4.J(discoveryFragment2);
                                            zVar4.j();
                                        }
                                        break;
                                    case 2:
                                        a1 a1Var5 = (a1) zVar2;
                                        z zVar5 = (z) a1Var5.G.b;
                                        if (zVar5 != null) {
                                            q0Var = zVar5 instanceof q0 ? (q0) zVar5 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var5.x.o(new in.swiggy.android.clusterwidget.e(i9, a1Var5, eVar2));
                                            DiscoveryFragment discoveryFragment5 = eVar2.f41947a;
                                            discoveryFragment5.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment5);
                                            zVar5.N(225, discoveryFragment2.u1());
                                            zVar5.J(discoveryFragment2);
                                            zVar5.j();
                                            ((k) discoveryFragment2.u1()).t4().w4().e4();
                                        }
                                        break;
                                    default:
                                        a1 a1Var6 = (a1) zVar2;
                                        z zVar6 = (z) a1Var6.H.b;
                                        if (zVar6 != null) {
                                            q0Var = zVar6 instanceof q0 ? (q0) zVar6 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var6.x.o(new in.swiggy.android.clusterwidget.e(i9, a1Var6, eVar2));
                                            DiscoveryFragment discoveryFragment6 = eVar2.f41947a;
                                            discoveryFragment6.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment6);
                                            zVar6.N(225, discoveryFragment2.u1());
                                            zVar6.J(discoveryFragment2);
                                            zVar6.j();
                                            ((k) discoveryFragment2.u1()).t4().w4().e4();
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    a1 a1Var3 = z ? (a1) zVar : null;
                    if (a1Var3 != null && (bVar2 = a1Var3.G) != null) {
                        bVar2.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.discovery.fragmentcallback.d
                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub2, View view2) {
                                q0 q0Var;
                                int i8 = i3;
                                int i9 = 3;
                                DiscoveryFragment discoveryFragment2 = discoveryFragment;
                                e eVar2 = eVar;
                                z zVar2 = zVar;
                                switch (i8) {
                                    case 0:
                                        a1 a1Var4 = (a1) zVar2;
                                        z zVar3 = (z) a1Var4.A.b;
                                        if (zVar3 != null) {
                                            q0Var = zVar3 instanceof q0 ? (q0) zVar3 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var4.x.o(new in.swiggy.android.clusterwidget.e(i9, a1Var4, eVar2));
                                            DiscoveryFragment discoveryFragment3 = eVar2.f41947a;
                                            discoveryFragment3.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment3);
                                            zVar3.N(225, discoveryFragment2.u1());
                                            zVar3.J(discoveryFragment2);
                                            zVar3.j();
                                        }
                                        break;
                                    case 1:
                                        a1 a1Var5 = (a1) zVar2;
                                        z zVar4 = (z) a1Var5.z.b;
                                        if (zVar4 != null) {
                                            q0Var = zVar4 instanceof q0 ? (q0) zVar4 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var5.x.o(new in.swiggy.android.clusterwidget.e(i9, a1Var5, eVar2));
                                            DiscoveryFragment discoveryFragment4 = eVar2.f41947a;
                                            discoveryFragment4.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment4);
                                            zVar4.N(225, discoveryFragment2.u1());
                                            zVar4.J(discoveryFragment2);
                                            zVar4.j();
                                        }
                                        break;
                                    case 2:
                                        a1 a1Var6 = (a1) zVar2;
                                        z zVar5 = (z) a1Var6.G.b;
                                        if (zVar5 != null) {
                                            q0Var = zVar5 instanceof q0 ? (q0) zVar5 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var6.x.o(new in.swiggy.android.clusterwidget.e(i9, a1Var6, eVar2));
                                            DiscoveryFragment discoveryFragment5 = eVar2.f41947a;
                                            discoveryFragment5.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment5);
                                            zVar5.N(225, discoveryFragment2.u1());
                                            zVar5.J(discoveryFragment2);
                                            zVar5.j();
                                            ((k) discoveryFragment2.u1()).t4().w4().e4();
                                        }
                                        break;
                                    default:
                                        a1 a1Var7 = (a1) zVar2;
                                        z zVar6 = (z) a1Var7.H.b;
                                        if (zVar6 != null) {
                                            q0Var = zVar6 instanceof q0 ? (q0) zVar6 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var7.x.o(new in.swiggy.android.clusterwidget.e(i9, a1Var7, eVar2));
                                            DiscoveryFragment discoveryFragment6 = eVar2.f41947a;
                                            discoveryFragment6.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment6);
                                            zVar6.N(225, discoveryFragment2.u1());
                                            zVar6.J(discoveryFragment2);
                                            zVar6.j();
                                            ((k) discoveryFragment2.u1()).t4().w4().e4();
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    a1 a1Var4 = z ? (a1) zVar : null;
                    if (a1Var4 != null && (bVar = a1Var4.H) != null) {
                        final int i8 = 3;
                        bVar.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.discovery.fragmentcallback.d
                            @Override // android.view.ViewStub.OnInflateListener
                            public final void onInflate(ViewStub viewStub2, View view2) {
                                q0 q0Var;
                                int i9 = i8;
                                int i10 = 3;
                                DiscoveryFragment discoveryFragment2 = discoveryFragment;
                                e eVar2 = eVar;
                                z zVar2 = zVar;
                                switch (i9) {
                                    case 0:
                                        a1 a1Var5 = (a1) zVar2;
                                        z zVar3 = (z) a1Var5.A.b;
                                        if (zVar3 != null) {
                                            q0Var = zVar3 instanceof q0 ? (q0) zVar3 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var5.x.o(new in.swiggy.android.clusterwidget.e(i10, a1Var5, eVar2));
                                            DiscoveryFragment discoveryFragment3 = eVar2.f41947a;
                                            discoveryFragment3.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment3);
                                            zVar3.N(225, discoveryFragment2.u1());
                                            zVar3.J(discoveryFragment2);
                                            zVar3.j();
                                        }
                                        break;
                                    case 1:
                                        a1 a1Var6 = (a1) zVar2;
                                        z zVar4 = (z) a1Var6.z.b;
                                        if (zVar4 != null) {
                                            q0Var = zVar4 instanceof q0 ? (q0) zVar4 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var6.x.o(new in.swiggy.android.clusterwidget.e(i10, a1Var6, eVar2));
                                            DiscoveryFragment discoveryFragment4 = eVar2.f41947a;
                                            discoveryFragment4.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment4);
                                            zVar4.N(225, discoveryFragment2.u1());
                                            zVar4.J(discoveryFragment2);
                                            zVar4.j();
                                        }
                                        break;
                                    case 2:
                                        a1 a1Var7 = (a1) zVar2;
                                        z zVar5 = (z) a1Var7.G.b;
                                        if (zVar5 != null) {
                                            q0Var = zVar5 instanceof q0 ? (q0) zVar5 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var7.x.o(new in.swiggy.android.clusterwidget.e(i10, a1Var7, eVar2));
                                            DiscoveryFragment discoveryFragment5 = eVar2.f41947a;
                                            discoveryFragment5.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment5);
                                            zVar5.N(225, discoveryFragment2.u1());
                                            zVar5.J(discoveryFragment2);
                                            zVar5.j();
                                            ((k) discoveryFragment2.u1()).t4().w4().e4();
                                        }
                                        break;
                                    default:
                                        a1 a1Var8 = (a1) zVar2;
                                        z zVar6 = (z) a1Var8.H.b;
                                        if (zVar6 != null) {
                                            q0Var = zVar6 instanceof q0 ? (q0) zVar6 : null;
                                            if (q0Var != null) {
                                                eVar2.b(q0Var);
                                            }
                                            a1Var8.x.o(new in.swiggy.android.clusterwidget.e(i10, a1Var8, eVar2));
                                            DiscoveryFragment discoveryFragment6 = eVar2.f41947a;
                                            discoveryFragment6.C1();
                                            in.swiggy.android.commonapp.navigator.e.s(discoveryFragment6);
                                            zVar6.N(225, discoveryFragment2.u1());
                                            zVar6.J(discoveryFragment2);
                                            zVar6.j();
                                            ((k) discoveryFragment2.u1()).t4().w4().e4();
                                        }
                                        break;
                                }
                            }
                        });
                    }
                    ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).V3.f(!s.O(discoveryFragment.B1()));
                    ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).W3.f(s.O(discoveryFragment.B1()));
                    return;
                }
                return;
            case 3:
                in.swiggy.android.discovery.fragmentcallback.e eVar2 = (in.swiggy.android.discovery.fragmentcallback.e) obj;
                DiscoveryFragment discoveryFragment2 = eVar2.f41947a;
                z zVar2 = (z) ((a1) obj2).x.b;
                j4 j4Var = zVar2 instanceof j4 ? (j4) zVar2 : null;
                if (j4Var != null) {
                    j4Var.N(225, discoveryFragment2.u1());
                }
                if (j4Var != null) {
                    j4Var.J(discoveryFragment2);
                }
                if (j4Var != null) {
                    j4Var.j();
                }
                if (j4Var == null || (swiggyToolbar = j4Var.w) == null) {
                    return;
                }
                swiggyToolbar.setSubtitleTextAppearance(in.swiggy.android.dls.q.TextAppearance_Swiggy_Body3_Medium);
                swiggyToolbar.D();
                swiggyToolbar.setTextStyle(TextStyle.SUBHEADER1_BOLD);
                Context context = discoveryFragment2.getF30397e();
                swiggyToolbar.setSubtitleColorOfToolbar(context != null ? context.getColor(in.swiggy.android.dls.g.magenta3) : -16777216);
                swiggyToolbar.setTextColor(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                if (s.O(((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment2.u1()).f42242d)) {
                    swiggyToolbar.B(in.swiggy.android.viewutils.e.ic_search_instamart);
                    Context context2 = discoveryFragment2.getF30397e();
                    if (context2 != null && (resources2 = context2.getResources()) != null) {
                        dimensionPixelSize = resources2.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                    }
                    swiggyToolbar.setSearchIconEndMargin(dimensionPixelSize);
                } else {
                    swiggyToolbar.B(in.swiggy.android.commonsui.ui.h.ic_scrolled_search);
                    Context context3 = discoveryFragment2.getF30397e();
                    if (context3 != null && (resources = context3.getResources()) != null) {
                        dimensionPixelSize = resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                    }
                    swiggyToolbar.setSearchIconEndPadding(dimensionPixelSize);
                }
                Context context4 = discoveryFragment2.getF30397e();
                swiggyToolbar.setSubtitleIconTint(context4 != null ? context4.getColor(in.swiggy.android.dls.g.magenta3) : -16777216);
                swiggyToolbar.setNavigationClickListener(new in.swiggy.android.commonapp.search.compose.result.overlays.m(eVar2, i3));
                return;
            case 4:
                FoodDiscoveryFragment foodDiscoveryFragment = (FoodDiscoveryFragment) obj;
                int i9 = FoodDiscoveryFragment.m2;
                z zVar3 = (z) ((in.swiggy.android.food.databinding.a) obj2).A.b;
                in.swiggy.android.food.databinding.q qVar = zVar3 instanceof in.swiggy.android.food.databinding.q ? (in.swiggy.android.food.databinding.q) zVar3 : null;
                if (qVar != null) {
                    qVar.c0((y) foodDiscoveryFragment.u1());
                    qVar.a0(((y) foodDiscoveryFragment.u1()).F4());
                    qVar.Z(true);
                    qVar.J(foodDiscoveryFragment);
                    qVar.j();
                    return;
                }
                return;
            case 5:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj2;
                FoodDiscoveryFragment foodDiscoveryFragment2 = (FoodDiscoveryFragment) obj;
                int i10 = FoodDiscoveryFragment.m2;
                in.swiggy.android.food.databinding.e eVar3 = (in.swiggy.android.food.databinding.e) androidx.databinding.h.a(view);
                if (eVar3 == null) {
                    return;
                }
                eVar3.Z((in.swiggy.android.smart_filters.localsearch.c) ((y) foodDiscoveryFragment2.u1()).C4().get());
                eVar3.J(foodDiscoveryFragment2);
                eVar3.j();
                ref$ObjectRef.f87429a = eVar3.x.f10142e;
                return;
            case 6:
                FoodDiscoveryFragment foodDiscoveryFragment3 = (FoodDiscoveryFragment) obj2;
                int i11 = FoodDiscoveryFragment.m2;
                view.setVisibility(0);
                foodDiscoveryFragment3.W1 = view.findViewById(in.swiggy.android.food.d.primary_widget_top_gradient);
                foodDiscoveryFragment3.X1 = (FrameLayout) view.findViewById(in.swiggy.android.food.d.primary_widget_bottom_gradient_container);
                ((in.swiggy.android.feature.home.b) obj).invoke();
                return;
            case 7:
                SearchFragment searchFragment = (SearchFragment) obj2;
                in.swiggy.android.discovery.gifting.f fVar = (in.swiggy.android.discovery.gifting.f) obj;
                int i12 = SearchFragment.y2;
                z zVar4 = (z) ((c2) searchFragment.t1()).c0.b;
                if (zVar4 instanceof h2) {
                    h2 h2Var = (h2) zVar4;
                    h2Var.N(225, fVar.a());
                    h2Var.J(searchFragment);
                    View view2 = h2Var.f10142e;
                    view2.getClass();
                    in.swiggy.android.feature.logout.a.c(view2);
                    return;
                }
                return;
            case 8:
                ShoppingListResultsFragment shoppingListResultsFragment = (ShoppingListResultsFragment) obj2;
                h1 h1Var = (h1) obj;
                int i13 = ShoppingListResultsFragment.y1;
                z zVar5 = (z) ((in.swiggy.android.imshoppinglist.databinding.i) shoppingListResultsFragment.t1()).y.b;
                dagger.a aVar = shoppingListResultsFragment.g1;
                if (aVar == null) {
                    Intrinsics.l("commonAppUtil");
                    throw null;
                }
                ((in.swiggy.android.discovery.usecases.g) aVar.get()).getClass();
                if (zVar5 instanceof in.swiggy.android.commonapp_kit.databinding.b) {
                    dagger.a aVar2 = shoppingListResultsFragment.g1;
                    if (aVar2 == null) {
                        Intrinsics.l("commonAppUtil");
                        throw null;
                    }
                    ((in.swiggy.android.discovery.usecases.g) aVar2.get()).getClass();
                    zVar5.N(89, h1Var.a());
                    zVar5.J(shoppingListResultsFragment);
                    return;
                }
                return;
            case 9:
                HorizontalMenuItem horizontalMenuItem = (HorizontalMenuItem) obj2;
                int i14 = HorizontalMenuItem.n;
                d0 d0VarA = d0.a(view);
                horizontalMenuItem.f80933e = d0VarA;
                UnavailableItemButtonToingVariant unavailableItemButtonToingVariant = d0VarA.f80415c;
                unavailableItemButtonToingVariant.setVisibility(0);
                unavailableItemButtonToingVariant.setLabel(((in.swiggy.dls.componentkit.menuitem.b) obj).f81014a);
                androidx.work.impl.utils.a.k(unavailableItemButtonToingVariant);
                horizontalMenuItem.r();
                return;
            case 10:
                HorizontalMenuItemV2 horizontalMenuItemV2 = (HorizontalMenuItemV2) obj2;
                int i15 = HorizontalMenuItemV2.f80945g;
                d0 d0VarA2 = d0.a(view);
                horizontalMenuItemV2.f80949e = d0VarA2;
                UnavailableItemButtonToingVariant unavailableItemButtonToingVariant2 = d0VarA2.f80415c;
                unavailableItemButtonToingVariant2.setVisibility(0);
                unavailableItemButtonToingVariant2.setLabel(((in.swiggy.dls.componentkit.menuitem.b) obj).f81014a);
                androidx.work.impl.utils.a.k(unavailableItemButtonToingVariant2);
                horizontalMenuItemV2.m();
                return;
            case 11:
                RecommendedDishFirstRevampedItemToing recommendedDishFirstRevampedItemToing = (RecommendedDishFirstRevampedItemToing) obj2;
                int i16 = RecommendedDishFirstRevampedItemToing.f80965g;
                recommendedDishFirstRevampedItemToing.f80967c = d0.b(view);
                recommendedDishFirstRevampedItemToing.f80966a.b.f80343c.setVisibility(8);
                in.swiggy.dls.componentkit.menuitem.b bVar5 = (in.swiggy.dls.componentkit.menuitem.b) ((in.swiggy.android.widget.rxcards.viewmodels.rig.h) obj);
                d0 d0Var = recommendedDishFirstRevampedItemToing.f80967c;
                if (d0Var != null) {
                    d0Var.f80415c.setVisibility(0);
                }
                d0 d0Var2 = recommendedDishFirstRevampedItemToing.f80967c;
                if (d0Var2 != null) {
                    d0Var2.f80415c.setLabel(bVar5.f81014a);
                    return;
                }
                return;
            case 12:
                RecommendedDishFirstRevampedItemToing recommendedDishFirstRevampedItemToing2 = (RecommendedDishFirstRevampedItemToing) obj2;
                c0 c0Var = (c0) obj;
                int i17 = RecommendedDishFirstRevampedItemToing.f80965g;
                recommendedDishFirstRevampedItemToing2.b = in.swiggy.android.dls.databinding.h.c(view);
                recommendedDishFirstRevampedItemToing2.m(c0Var.f81017a);
                recommendedDishFirstRevampedItemToing2.n(c0Var);
                return;
            case 13:
                RecommendedDishFirstRevampedItemToingBoldV2 recommendedDishFirstRevampedItemToingBoldV2 = (RecommendedDishFirstRevampedItemToingBoldV2) obj2;
                StateListAnimator stateListAnimator = RecommendedDishFirstRevampedItemToingBoldV2.n;
                recommendedDishFirstRevampedItemToingBoldV2.b = d0.b(view);
                recommendedDishFirstRevampedItemToingBoldV2.q();
                in.swiggy.dls.componentkit.menuitem.b bVar6 = (in.swiggy.dls.componentkit.menuitem.b) ((in.swiggy.android.widget.rxcards.viewmodels.rig.h) obj);
                d0 d0Var3 = recommendedDishFirstRevampedItemToingBoldV2.b;
                if (d0Var3 != null) {
                    d0Var3.f80415c.setVisibility(0);
                }
                d0 d0Var4 = recommendedDishFirstRevampedItemToingBoldV2.b;
                if (d0Var4 != null) {
                    d0Var4.f80415c.setLabel(bVar6.f81014a);
                    return;
                }
                return;
            case 14:
                RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV2 = (RecommendedDishFirstRevampedItemToingV2) obj2;
                c0 c0Var2 = (c0) obj;
                int i18 = RecommendedDishFirstRevampedItemToingV2.o;
                recommendedDishFirstRevampedItemToingV2.b = in.swiggy.android.dls.databinding.h.c(view);
                recommendedDishFirstRevampedItemToingV2.q(c0Var2.f81017a);
                recommendedDishFirstRevampedItemToingV2.r(c0Var2);
                return;
            case 15:
                RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV3 = (RecommendedDishFirstRevampedItemToingV2) obj2;
                int i19 = RecommendedDishFirstRevampedItemToingV2.o;
                recommendedDishFirstRevampedItemToingV3.f80984c = d0.b(view);
                recommendedDishFirstRevampedItemToingV3.f80983a.b.f80343c.setVisibility(8);
                in.swiggy.dls.componentkit.menuitem.b bVar7 = (in.swiggy.dls.componentkit.menuitem.b) ((in.swiggy.android.widget.rxcards.viewmodels.rig.h) obj);
                d0 d0Var5 = recommendedDishFirstRevampedItemToingV3.f80984c;
                if (d0Var5 != null) {
                    d0Var5.f80415c.setVisibility(0);
                }
                d0 d0Var6 = recommendedDishFirstRevampedItemToingV3.f80984c;
                if (d0Var6 != null) {
                    d0Var6.f80415c.setLabel(bVar7.f81014a);
                    return;
                }
                return;
            case 16:
                RecommendedMenuItem recommendedMenuItem = (RecommendedMenuItem) obj2;
                DealRushOfferDataModel dealRushOfferDataModel = (DealRushOfferDataModel) obj;
                int i20 = RecommendedMenuItem.f80995e;
                if (view != null) {
                    int i21 = in.swiggy.dls.componentkit.databinding.j.D;
                    androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                    in.swiggy.dls.componentkit.databinding.j jVar = (in.swiggy.dls.componentkit.databinding.j) z.e(in.swiggy.dls.componentkit.i.dls_ck_deal_rush_offer_item, view, null);
                    recommendedMenuItem.b = jVar;
                    if (jVar != null) {
                        jVar.Z(dealRushOfferDataModel);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                RecommendedMenuItemValueOffer recommendedMenuItemValueOffer = (RecommendedMenuItemValueOffer) obj2;
                DealRushOfferDataModel dealRushOfferDataModel2 = (DealRushOfferDataModel) obj;
                int i22 = RecommendedMenuItemValueOffer.f80999g;
                if (view != null) {
                    int i23 = in.swiggy.dls.componentkit.databinding.j.D;
                    androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                    in.swiggy.dls.componentkit.databinding.j jVar2 = (in.swiggy.dls.componentkit.databinding.j) z.e(in.swiggy.dls.componentkit.i.dls_ck_deal_rush_offer_item, view, null);
                    recommendedMenuItemValueOffer.b = jVar2;
                    if (jVar2 != null) {
                        jVar2.Z(dealRushOfferDataModel2);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                RestaurantListItem.t((RestaurantListItem) obj2, (in.swiggy.dls.componentkit.restaurantlist.datamodels.c0) obj, view);
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                CompactMenuItem compactMenuItem = (CompactMenuItem) obj2;
                DealRushOfferDataModel dealRushOfferDataModel3 = (DealRushOfferDataModel) obj;
                int i24 = CompactMenuItem.f82074f;
                if (view != null) {
                    int i25 = in.swiggy.dls.componentkit.databinding.j.D;
                    androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl3 = androidx.databinding.h.f10124a;
                    in.swiggy.dls.componentkit.databinding.j jVar3 = (in.swiggy.dls.componentkit.databinding.j) z.e(in.swiggy.dls.componentkit.i.dls_ck_deal_rush_offer_item, view, null);
                    compactMenuItem.f82078e = jVar3;
                    if (jVar3 != null) {
                        jVar3.Z(dealRushOfferDataModel3);
                        return;
                    }
                    return;
                }
                return;
            default:
                CompactMenuItemV2 compactMenuItemV2 = (CompactMenuItemV2) obj2;
                DealRushOfferDataModel dealRushOfferDataModel4 = (DealRushOfferDataModel) obj;
                int i26 = CompactMenuItemV2.f82079g;
                if (view != null) {
                    int i27 = in.swiggy.dls.componentkit.databinding.j.D;
                    androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl4 = androidx.databinding.h.f10124a;
                    in.swiggy.dls.componentkit.databinding.j jVar4 = (in.swiggy.dls.componentkit.databinding.j) z.e(in.swiggy.dls.componentkit.i.dls_ck_deal_rush_offer_item, view, null);
                    compactMenuItemV2.f82082d = jVar4;
                    if (jVar4 != null) {
                        jVar4.Z(dealRushOfferDataModel4);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
