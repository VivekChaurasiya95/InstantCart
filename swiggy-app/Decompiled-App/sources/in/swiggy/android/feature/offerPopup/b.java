package in.swiggy.android.feature.offerPopup;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.transition.o;
import com.facebook.appevents.internal.e;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.feature.menuv2.viewmodel.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.f;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49631a;
    public final /* synthetic */ OfferInfoPopupFragment b;

    public /* synthetic */ b(OfferInfoPopupFragment offerInfoPopupFragment, int i2) {
        this.f49631a = i2;
        this.b = offerInfoPopupFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String text;
        PopupInfo popupInfo;
        PopupInfo popupInfo2;
        String title = null;
        int i2 = 0;
        switch (this.f49631a) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    OfferInfoPopupFragment offerInfoPopupFragment = this.b;
                    g gVarV1 = offerInfoPopupFragment.v1();
                    k kVar = gVarV1.b;
                    OfferPopup offerPopup = gVarV1.f49595g;
                    String image = (offerPopup == null || (popupInfo2 = offerPopup.f49628a) == null) ? null : popupInfo2.getImage();
                    if (image == null) {
                        image = "";
                    }
                    OfferPopup offerPopup2 = gVarV1.f49595g;
                    String strA = StringsKt.T(image) ? "" : j.b(gVarV1.f49590a, false, null, null, false, false, 511).a(image, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_32dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_32dp), p0.e(new Pair("id", offerPopup2 != null ? offerPopup2.f49629c : null)));
                    OfferPopup offerPopup3 = gVarV1.f49595g;
                    if (offerPopup3 != null && (popupInfo = offerPopup3.f49628a) != null) {
                        title = popupInfo.getTitle();
                    }
                    String str = title != null ? title : "";
                    CTA ctaK3 = gVarV1.K3();
                    if (ctaK3 == null || (text = ctaK3.getText()) == null) {
                        text = (String) gVarV1.f49594f.getF87262a();
                    }
                    in.swiggy.android.composer.feature.bundlevalueoffercomms.data.a aVar = new in.swiggy.android.composer.feature.bundlevalueoffercomms.data.a(gVarV1.f49593e, strA, str, text);
                    boolean zI = i0Var.i(offerInfoPopupFragment);
                    Object objU = i0Var.U();
                    if (zI || objU == l.f6605a) {
                        OfferInfoPopupFragment$onCreateView$view$1$1$1$1$1 offerInfoPopupFragment$onCreateView$view$1$1$1$1$1 = new OfferInfoPopupFragment$onCreateView$view$1$1$1$1$1(0, offerInfoPopupFragment, OfferInfoPopupFragment.class, "handleCtaClick", "handleCtaClick()V", 0);
                        i0Var.t0(offerInfoPopupFragment$onCreateView$view$1$1$1$1$1);
                        objU = offerInfoPopupFragment$onCreateView$view$1$1$1$1$1;
                    }
                    o.h(aVar, (Function0) ((f) objU), i0Var, 0);
                    if (offerInfoPopupFragment.v1().f49595g != null) {
                        g gVarV2 = offerInfoPopupFragment.v1();
                        gVarV2.f49591c.a(gVarV2.J3("impression-half-card"));
                    }
                } else {
                    i0Var.c0();
                }
                break;
            default:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    OfferInfoPopupFragment offerInfoPopupFragment2 = this.b;
                    e.e(in.swiggy.android.apputils.c.h(null, ((in.swiggy.android.dependencyconfig.d) offerInfoPopupFragment2.v1().f49592d).a(), null, 29), androidx.compose.runtime.internal.g.d(1916526451, new b(offerInfoPopupFragment2, i2), i0Var2), i0Var2, 48);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
