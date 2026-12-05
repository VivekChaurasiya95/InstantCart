package in.swiggy.android.menupage.subpages.pockethero;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import com.facebook.appevents.internal.e;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.instamart_widgets.pdp.infocard.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuHeaderPopUp;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuText;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56651a;
    public final /* synthetic */ PocketHeroOfferPopUpFragment b;

    public /* synthetic */ a(PocketHeroOfferPopUpFragment pocketHeroOfferPopUpFragment, int i2) {
        this.f56651a = i2;
        this.b = pocketHeroOfferPopUpFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ArrayList arrayList;
        String ctaText;
        String bottomText;
        List offers;
        String bannerImageId;
        int i2 = this.f56651a;
        PocketHeroOfferPopUpFragment pocketHeroOfferPopUpFragment = this.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e.e(ThemeColorMode.Light, g.d(1257418689, new a(pocketHeroOfferPopUpFragment, i3), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    c cVarU1 = pocketHeroOfferPopUpFragment.u1();
                    in.swiggy.android.commons.utils.contextservice.c cVarJ3 = cVarU1.J3();
                    PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = cVarU1.f56654a;
                    String str = (pocketHeroMenuHeaderPopUp == null || (bannerImageId = pocketHeroMenuHeaderPopUp.getBannerImageId()) == null) ? "" : bannerImageId;
                    k kVar = cVarU1.f56658f;
                    if (kVar == null) {
                        Intrinsics.l("resourcesService");
                        throw null;
                    }
                    int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_140dp);
                    int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVarU1.J3()).b.d();
                    k kVar2 = cVarU1.f56658f;
                    if (kVar2 == null) {
                        Intrinsics.l("resourcesService");
                        throw null;
                    }
                    String strI = in.swiggy.android.commons.utils.contextservice.c.i(iD - kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_40dp), iN, 224, cVarJ3, null, str, false, true);
                    PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp2 = cVarU1.f56654a;
                    if (pocketHeroMenuHeaderPopUp2 == null || (offers = pocketHeroMenuHeaderPopUp2.getOffers()) == null) {
                        arrayList = null;
                    } else {
                        List<PocketHeroMenuText> list = offers;
                        ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
                        for (PocketHeroMenuText pocketHeroMenuText : list) {
                            String text = pocketHeroMenuText.getText();
                            in.swiggy.android.commons.utils.contextservice.c cVarJ4 = cVarU1.J3();
                            String image = pocketHeroMenuText.getImage();
                            String str2 = image == null ? "" : image;
                            k kVar3 = cVarU1.f56658f;
                            if (kVar3 == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            int iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                            k kVar4 = cVarU1.f56658f;
                            if (kVar4 == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            arrayList2.add(new in.swiggy.android.composer.feature.pockethero.b(text, in.swiggy.android.commons.utils.contextservice.c.i(kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_40dp), iN2, 224, cVarJ4, null, str2, false, false)));
                        }
                        arrayList = arrayList2;
                    }
                    PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp3 = cVarU1.f56654a;
                    String str3 = (pocketHeroMenuHeaderPopUp3 == null || (bottomText = pocketHeroMenuHeaderPopUp3.getBottomText()) == null) ? "" : bottomText;
                    PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp4 = cVarU1.f56654a;
                    in.swiggy.android.composer.feature.pockethero.a aVar = new in.swiggy.android.composer.feature.pockethero.a(strI, arrayList, str3, (pocketHeroMenuHeaderPopUp4 == null || (ctaText = pocketHeroMenuHeaderPopUp4.getCtaText()) == null) ? "" : ctaText, ((float) ((in.swiggy.android.commons.utils.contextservice.b) cVarU1.J3()).b.d()) / ((in.swiggy.android.commons.utils.contextservice.b) cVarU1.J3()).t() > 470.0f);
                    i0Var2.j0(-944515606);
                    boolean zI = i0Var2.i(pocketHeroOfferPopUpFragment);
                    Object objU = i0Var2.U();
                    if (zI || objU == l.f6605a) {
                        objU = new d(pocketHeroOfferPopUpFragment, 20);
                        i0Var2.t0(objU);
                    }
                    in.swiggy.android.feature.egregiouscart.d.c(aVar, (Function0) objU, i0Var2, 8);
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
        }
    }
}
