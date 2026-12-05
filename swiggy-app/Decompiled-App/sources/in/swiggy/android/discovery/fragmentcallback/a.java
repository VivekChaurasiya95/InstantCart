package in.swiggy.android.discovery.fragmentcallback;

import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.databinding.z;
import com.google.android.exoplayer2.ui.b0;
import in.swiggy.android.commonapp.databinding.o0;
import in.swiggy.android.commonapp.databinding.z0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.pageviewmodels.k;
import in.swiggy.android.discovery.usecases.o;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.dbbpopup.provider.g;
import in.swiggy.android.feature.landing.LandingCollectionFragment;
import in.swiggy.android.feature.landing.viewmodel.u;
import in.swiggy.android.feature.search.v;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogFragment;
import in.swiggy.android.mndutils.navigation.w1;
import in.swiggy.android.services.h;
import in.swiggy.android.widget.instamart.item.component.ImageContainerV4View;
import in.swiggy.android.widget.instamart.item.component.OpenFullItemV3Component;
import in.swiggy.android.widget.instamart.item.component.OpenItemV3Component;
import in.swiggy.android.widget.instamart.item.component.OpenItemV3CrossSellComponent;
import in.swiggy.android.widget.instamart.item.component.a1;
import in.swiggy.android.widget_instamart_item.databinding.j;
import in.swiggy.dls.componentkit.tabs.MediaItemView;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements ViewStub.OnInflateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41940a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(g gVar, in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar) {
        this.f41940a = 1;
        this.b = gVar;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        int i2 = this.f41940a;
        final int i3 = 1;
        Object obj = this.b;
        switch (i2) {
            case 0:
                final DiscoveryFragment discoveryFragment = (DiscoveryFragment) obj;
                z zVar = (z) ((z0) discoveryFragment.t1()).y.b;
                if (zVar != null) {
                    zVar.N(225, discoveryFragment.u1());
                    zVar.J(discoveryFragment);
                    zVar.j();
                    final o0 o0Var = (o0) zVar;
                    h hVar = new h(o0Var.x);
                    hVar.b(new b0(discoveryFragment, 17));
                    k kVar = (k) discoveryFragment.u1();
                    kVar.getClass();
                    o oVar = kVar.O3;
                    if (oVar != null) {
                        ThemeType themeTypeO4 = kVar.O4();
                        themeTypeO4.getClass();
                        oVar.V = hVar;
                        oVar.W = themeTypeO4;
                        oVar.A4(themeTypeO4);
                        q qVar = oVar.f42898d;
                        if (qVar.c() == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeTypeO4)) {
                            hVar.j();
                            hVar.l(themeTypeO4);
                            hVar.f(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                            if (themeTypeO4 == ThemeType.DINEOUT_DARK) {
                                hVar.a();
                            }
                        }
                        hVar.c(8);
                        Bundle bundle = qVar.f42935a;
                        oVar.B4(bundle != null ? bundle.getString("header_title") : null, null);
                    }
                    final int i4 = 0;
                    o0Var.S.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.discovery.fragmentcallback.b
                        @Override // android.view.ViewStub.OnInflateListener
                        public final void onInflate(ViewStub viewStub2, View view2) {
                            int i5 = i4;
                            DiscoveryFragment discoveryFragment2 = discoveryFragment;
                            o0 o0Var2 = o0Var;
                            switch (i5) {
                                case 0:
                                    z zVar2 = (z) o0Var2.S.b;
                                    if (zVar2 != null) {
                                        zVar2.N(225, discoveryFragment2.u1());
                                        zVar2.J(discoveryFragment2);
                                        zVar2.j();
                                    }
                                    break;
                                default:
                                    z zVar3 = (z) o0Var2.T.b;
                                    if (zVar3 != null) {
                                        zVar3.N(225, discoveryFragment2.u1());
                                        zVar3.J(discoveryFragment2);
                                        zVar3.j();
                                    }
                                    break;
                            }
                        }
                    });
                    o0Var.T.o(new ViewStub.OnInflateListener() { // from class: in.swiggy.android.discovery.fragmentcallback.b
                        @Override // android.view.ViewStub.OnInflateListener
                        public final void onInflate(ViewStub viewStub2, View view2) {
                            int i5 = i3;
                            DiscoveryFragment discoveryFragment2 = discoveryFragment;
                            o0 o0Var2 = o0Var;
                            switch (i5) {
                                case 0:
                                    z zVar2 = (z) o0Var2.S.b;
                                    if (zVar2 != null) {
                                        zVar2.N(225, discoveryFragment2.u1());
                                        zVar2.J(discoveryFragment2);
                                        zVar2.j();
                                    }
                                    break;
                                default:
                                    z zVar3 = (z) o0Var2.T.b;
                                    if (zVar3 != null) {
                                        zVar3.N(225, discoveryFragment2.u1());
                                        zVar3.J(discoveryFragment2);
                                        zVar3.j();
                                    }
                                    break;
                            }
                        }
                    });
                }
                break;
            case 1:
                g gVar = (g) obj;
                view.getClass();
                gVar.a();
                view.setOnApplyWindowInsetsListener(new in.swiggy.android.crosspollination.feature.bottommediasheet.f(gVar, 1));
                break;
            case 2:
                LandingCollectionFragment landingCollectionFragment = (LandingCollectionFragment) obj;
                int i5 = LandingCollectionFragment.X1;
                MatchHourFloatyView matchHourFloatyViewA1 = landingCollectionFragment.A1();
                if (matchHourFloatyViewA1 != null) {
                    matchHourFloatyViewA1.setInteractionListener(((u) landingCollectionFragment.u1()).e5());
                }
                view.getClass();
                if (view.getVisibility() == 0) {
                    u.Y5((u) landingCollectionFragment.u1());
                }
                break;
            case 3:
                SearchFragment searchFragment = (SearchFragment) obj;
                int i6 = SearchFragment.y2;
                MatchHourFloatyView matchHourFloatyViewE1 = searchFragment.E1();
                if (matchHourFloatyViewE1 != null) {
                    matchHourFloatyViewE1.setInteractionListener(((v) searchFragment.u1()).O4());
                }
                view.getClass();
                if (view.getVisibility() == 0) {
                    v vVar = (v) searchFragment.u1();
                    in.swiggy.matchhours_kit.state.f fVarE = vVar.O4().e();
                    if (fVarE != null) {
                        vVar.G2.setValue(new l(new w1(fVarE)));
                    }
                }
                break;
            case 4:
                in.swiggy.android.commonapp.navigator.d dVar = ScenesOnboardingDialogFragment.A0;
                z zVarA = androidx.databinding.h.a(view);
                zVarA.getClass();
                ((in.swiggy.android.widget.commons.databinding.e) zVarA).Z((in.swiggy.android.widget.commons.cardheader.h) ((in.swiggy.android.fragments.scenesOnboarding.d) ((ScenesOnboardingDialogFragment) obj).v1()).x.b);
                break;
            case 5:
                in.swiggy.android.dinersone.dineoutHalfCard.f fVar = (in.swiggy.android.dinersone.dineoutHalfCard.f) obj;
                int i7 = ImageContainerV4View.o;
                if (view != null) {
                    view.setOutlineProvider(fVar);
                }
                if (view != null) {
                    view.setClipToOutline(true);
                }
                break;
            case 6:
                int i8 = OpenFullItemV3Component.f73821l;
                view.getClass();
                ((OpenFullItemV3Component) obj).f73825e = j.a(view);
                break;
            case 7:
                int i9 = OpenItemV3Component.n;
                view.getClass();
                ((OpenItemV3Component) obj).f73837e = j.a(view);
                break;
            case 8:
                int i10 = OpenItemV3CrossSellComponent.f73846h;
                view.getClass();
                ((OpenItemV3CrossSellComponent) obj).f73850e = j.a(view);
                break;
            case 9:
                view.setOutlineProvider((in.swiggy.android.dinersone.dineoutHalfCard.f) obj);
                view.setClipToOutline(true);
                break;
            case 10:
                a1 a1Var = (a1) obj;
                a1Var.o = view;
                view.setOutlineProvider(a1Var.q);
                view.setClipToOutline(true);
                break;
            default:
                int i11 = MediaItemView.f82108e;
                view.getClass();
                ((Function1) obj).invoke(view);
                break;
        }
    }

    public /* synthetic */ a(Object obj, int i2) {
        this.f41940a = i2;
        this.b = obj;
    }
}
