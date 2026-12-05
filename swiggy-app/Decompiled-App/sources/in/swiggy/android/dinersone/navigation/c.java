package in.swiggy.android.dinersone.navigation;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.work.impl.model.p;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dinersone.dineoutHalfCard.DineoutHalfCardDialogFragment;
import in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.DineoutOfferDetailsBottomSheetConfig;
import in.swiggy.android.dodineoutwidgets.viewmodels.offers.details.DineoutOfferDetailsBottomSheetFragment;
import in.swiggy.android.dogallery.ui.DineoutMenuActivity;
import in.swiggy.android.dovoucher.fragments.VoucherDetailCardFragment;
import in.swiggy.android.fragments.actionButton.ActionButtonDialogFragment;
import in.swiggy.android.fragments.outletTiming.OutletTimingDialogFragment;
import in.swiggy.android.mndutils.interfaces.h;
import in.swiggy.android.mndutils.interfaces.i;
import in.swiggy.android.mndutils.interfaces.j;
import in.swiggy.android.mndutils.interfaces.k;
import in.swiggy.android.mndutils.interfaces.l;
import in.swiggy.android.mndutils.interfaces.m;
import in.swiggy.android.mndutils.interfaces.n;
import in.swiggy.android.mndutils.interfaces.o;
import in.swiggy.android.mndutils.navigation.c1;
import in.swiggy.android.mndutils.navigation.d1;
import in.swiggy.android.mndutils.navigation.p2;
import in.swiggy.android.mndutils.navigation.q3;
import in.swiggy.android.mndutils.navigation.r;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.mndutils.navigation.u4;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.DineoutOffer;
import in.swiggy.android.tejas.commons.feature.dineout.offers.model.OfferTermsAndConditions;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ActionButtonData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTimingData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41565a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f41565a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FragmentManager supportFragmentManager;
        q1 q1VarBeginTransaction;
        FragmentManager supportFragmentManager2;
        q1 q1VarBeginTransaction2;
        String title;
        String logo;
        List<String> texts;
        FragmentManager supportFragmentManager3;
        q1 q1VarBeginTransaction3;
        String title2;
        FragmentManager supportFragmentManager4;
        q1 q1VarBeginTransaction4;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager5;
        FragmentManager supportFragmentManager6;
        int i2 = this.f41565a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                o oVar = (o) obj;
                oVar.getClass();
                if (oVar instanceof k) {
                    FragmentActivity fragmentActivity2 = dVar.f41568d;
                    if (fragmentActivity2 != null) {
                        k kVar = (k) oVar;
                        Intent intent = new Intent(fragmentActivity2, (Class<?>) DineoutMenuActivity.class);
                        intent.putParcelableArrayListExtra("menu_images", new ArrayList<>(kVar.f57145c));
                        intent.putExtra("business_line", kVar.f57144a);
                        intent.putExtra("theme_type", kVar.b);
                        intent.putExtra("start_index", kVar.f57146d);
                        intent.putExtra("skip_preview_page", true);
                        intent.putExtra("focusSearch", kVar.f57147e);
                        intent.putExtra("enableMenuSearch", kVar.f57148f);
                        fragmentActivity2.startActivity(intent);
                    }
                } else if (oVar instanceof i) {
                    i iVar = (i) oVar;
                    ActionButtonData actionButtonData = iVar.f57140a;
                    if (actionButtonData != null) {
                        e eVar = ActionButtonDialogFragment.g2;
                        String str = iVar.b;
                        BusinessLine businessLine = iVar.f57141c;
                        eVar.getClass();
                        str.getClass();
                        businessLine.getClass();
                        ActionButtonDialogFragment actionButtonDialogFragment = new ActionButtonDialogFragment();
                        kotlin.reflect.k[] kVarArr = ActionButtonDialogFragment.h2;
                        actionButtonDialogFragment.Z1.O(actionButtonDialogFragment, kVarArr[0], actionButtonData);
                        actionButtonDialogFragment.a2.O(actionButtonDialogFragment, kVarArr[1], str);
                        actionButtonDialogFragment.b2.O(actionButtonDialogFragment, kVarArr[2], businessLine);
                        FragmentActivity fragmentActivity3 = dVar.f41568d;
                        if (fragmentActivity3 != null && (supportFragmentManager4 = fragmentActivity3.getSupportFragmentManager()) != null && (q1VarBeginTransaction4 = supportFragmentManager4.beginTransaction()) != null) {
                            q1VarBeginTransaction4.g(0, actionButtonDialogFragment, "ActionButtonDialogFragment", 1);
                            q1VarBeginTransaction4.f();
                        }
                    }
                } else if (oVar instanceof l) {
                    l lVar = (l) oVar;
                    DineoutOffer dineoutOffer = lVar.f57149a;
                    String str2 = lVar.b;
                    BusinessLine businessLine2 = lVar.f57150c;
                    str2.getClass();
                    businessLine2.getClass();
                    TextInfoV2 titleV2 = dineoutOffer.getTitleV2();
                    String title3 = titleV2 != null ? titleV2.getTitle() : null;
                    if (title3 == null) {
                        title3 = "";
                    }
                    TextInfo secondarySubtext = dineoutOffer.getSecondarySubtext();
                    if (secondarySubtext == null || (title = secondarySubtext.getTitle()) == null) {
                        title = "";
                    }
                    LogoCtx offerLogo = dineoutOffer.getOfferLogo();
                    if (offerLogo == null || (logo = offerLogo.getLogo()) == null) {
                        logo = "";
                    }
                    CTA cta = dineoutOffer.getCta();
                    String text = cta != null ? cta.getText() : null;
                    CTA cta2 = dineoutOffer.getCta();
                    String link = cta2 != null ? cta2.getLink() : null;
                    OfferTermsAndConditions tnc = dineoutOffer.getTnc();
                    String str3 = (tnc == null || (title2 = tnc.getTitle()) == null) ? "" : title2;
                    OfferTermsAndConditions tnc2 = dineoutOffer.getTnc();
                    if (tnc2 == null || (texts = tnc2.getTexts()) == null) {
                        texts = EmptyList.f87280a;
                    }
                    DineoutOfferDetailsBottomSheetConfig dineoutOfferDetailsBottomSheetConfig = new DineoutOfferDetailsBottomSheetConfig(title3, title, logo, text, link, str3, texts, str2, businessLine2, dineoutOffer.getAnalytics());
                    DineoutOfferDetailsBottomSheetFragment.f2.getClass();
                    DineoutOfferDetailsBottomSheetFragment dineoutOfferDetailsBottomSheetFragment = new DineoutOfferDetailsBottomSheetFragment();
                    dineoutOfferDetailsBottomSheetFragment.Z1.O(dineoutOfferDetailsBottomSheetFragment, DineoutOfferDetailsBottomSheetFragment.g2[0], dineoutOfferDetailsBottomSheetConfig);
                    FragmentActivity fragmentActivity4 = dVar.f41568d;
                    if (fragmentActivity4 != null && (supportFragmentManager3 = fragmentActivity4.getSupportFragmentManager()) != null && (q1VarBeginTransaction3 = supportFragmentManager3.beginTransaction()) != null) {
                        q1VarBeginTransaction3.g(0, dineoutOfferDetailsBottomSheetFragment, "DineoutOfferDetailsBottomSheetFragment", 1);
                        q1VarBeginTransaction3.f();
                    }
                } else if (oVar instanceof m) {
                    in.swiggy.android.commonapp.navigator.a aVar = OutletTimingDialogFragment.a2;
                    OutletTimingData outletTimingData = ((m) oVar).f57151a;
                    aVar.getClass();
                    OutletTimingDialogFragment outletTimingDialogFragment = new OutletTimingDialogFragment();
                    outletTimingDialogFragment.Z1.O(outletTimingDialogFragment, OutletTimingDialogFragment.b2[0], outletTimingData);
                    FragmentActivity fragmentActivity5 = dVar.f41568d;
                    if (fragmentActivity5 != null && (supportFragmentManager2 = fragmentActivity5.getSupportFragmentManager()) != null && (q1VarBeginTransaction2 = supportFragmentManager2.beginTransaction()) != null) {
                        q1VarBeginTransaction2.g(0, outletTimingDialogFragment, "OutletTimingDialogFragment", 1);
                        q1VarBeginTransaction2.f();
                    }
                } else if (oVar instanceof n) {
                    int i3 = VoucherDetailCardFragment.c2;
                    n nVar = (n) oVar;
                    String str4 = nVar.f57152a;
                    String str5 = nVar.b;
                    VoucherDetailCardFragment voucherDetailCardFragment = new VoucherDetailCardFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("voucherId", str4);
                    bundle.putString("brandId", str5);
                    voucherDetailCardFragment.setArguments(bundle);
                    FragmentActivity fragmentActivity6 = dVar.f41568d;
                    if (fragmentActivity6 != null && (supportFragmentManager = fragmentActivity6.getSupportFragmentManager()) != null && (q1VarBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                        q1VarBeginTransaction.g(0, voucherDetailCardFragment, "VoucherDetailDialog", 1);
                        q1VarBeginTransaction.f();
                    }
                } else if (oVar instanceof h) {
                    LinkedHashMap linkedHashMap = in.swiggy.android.doutils.c.f47361a;
                    DineoutHalfCardDialogFragment.e2.getClass();
                    String str6 = DineoutHalfCardDialogFragment.g2;
                    str6.getClass();
                    in.swiggy.android.dash.tracking.cards.viewmodels.l lVar2 = new in.swiggy.android.dash.tracking.cards.viewmodels.l(3, oVar, dVar);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LinkedHashMap linkedHashMap2 = in.swiggy.android.doutils.c.f47361a;
                    Long l2 = (Long) linkedHashMap2.get(str6);
                    if (jCurrentTimeMillis - (l2 != null ? l2.longValue() : 0L) >= 1000) {
                        linkedHashMap2.put(str6, Long.valueOf(jCurrentTimeMillis));
                        lVar2.invoke();
                    }
                } else {
                    if (!(oVar instanceof j)) {
                        p.j();
                        return null;
                    }
                    FragmentActivity fragmentActivity7 = dVar.f41568d;
                    if (fragmentActivity7 != null) {
                        j jVar = (j) oVar;
                        in.swiggy.android.navigation.a.g(dVar.b, fragmentActivity7, jVar.f57142a, jVar.b, jVar.f57143c);
                    }
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.discovery.services.a aVar2 = dVar.f41566a;
                u4 u4Var = (u4) obj;
                u4Var.getClass();
                if (u4Var instanceof c1) {
                    c1 c1Var = (c1) u4Var;
                    aVar2.e(c1Var.f57239a, c1Var.b);
                } else if (u4Var instanceof d1) {
                    aVar2.g(((d1) u4Var).f57248a);
                } else if (u4Var instanceof r0) {
                    r0 r0Var = (r0) u4Var;
                    String str7 = r0Var.f57366a;
                    if (utils.a.b(str7)) {
                        in.swiggy.android.navigation.a aVar3 = dVar.b;
                        FragmentActivity fragmentActivity8 = dVar.f41568d;
                        fragmentActivity8.getClass();
                        aVar3.e(str7, (AppCompatActivity) fragmentActivity8, false);
                    } else if (utils.a.c(str7)) {
                        Pair pairD = utils.a.d(str7);
                        String str8 = (String) pairD.f87263a;
                        String str9 = (String) pairD.b;
                        in.swiggy.android.discovery.services.d dVar2 = dVar.f41569e;
                        if (dVar2 != null) {
                            dVar2.f42389c = true;
                            in.swiggy.android.dorestaurantdetail.ui.b bVar = dVar2.f42390d;
                            if (bVar != null) {
                                bVar.invoke();
                            }
                            dVar2.f42388a.setValue(new in.swiggy.android.commons.utils.l(new n(str8, str9)));
                        }
                    } else {
                        aVar2.c(str7, null, r0Var.b);
                    }
                } else if (u4Var instanceof p2) {
                    Function1 function1 = dVar.f41570f;
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(((p2) u4Var).f57354a));
                    }
                } else if (u4Var instanceof q3) {
                    FragmentActivity fragmentActivity9 = dVar.f41568d;
                    if (fragmentActivity9 != null && (supportFragmentManager6 = fragmentActivity9.getSupportFragmentManager()) != null) {
                        String str10 = TooltipHighlightFragment.C0;
                        if (supportFragmentManager6.findFragmentByTag(str10) == null) {
                            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.nux.fragments.b.H(((q3) u4Var).f57363a), supportFragmentManager6, str10, false);
                        }
                    }
                } else if ((u4Var instanceof r) && (fragmentActivity = dVar.f41568d) != null && (supportFragmentManager5 = fragmentActivity.getSupportFragmentManager()) != null) {
                    Fragment fragmentFindFragmentByTag = supportFragmentManager5.findFragmentByTag(TooltipHighlightFragment.C0);
                    TooltipHighlightFragment tooltipHighlightFragment = fragmentFindFragmentByTag instanceof TooltipHighlightFragment ? (TooltipHighlightFragment) fragmentFindFragmentByTag : null;
                    if (tooltipHighlightFragment != null) {
                        tooltipHighlightFragment.dismissAllowingStateLoss();
                    }
                }
                return Unit.f87273a;
        }
    }
}
