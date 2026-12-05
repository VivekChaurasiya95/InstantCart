package in.swiggy.android.discovery.offer.halfcard;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.transition.o;
import com.facebook.appevents.internal.e;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42014a;
    public final /* synthetic */ OfferHalfCardFragment b;

    public /* synthetic */ b(OfferHalfCardFragment offerHalfCardFragment, int i2) {
        this.f42014a = i2;
        this.b = offerHalfCardFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BusinessLine businessLine;
        int i2 = this.f42014a;
        OfferHalfCardFragment offerHalfCardFragment = this.b;
        int i3 = 2;
        int i4 = 1;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e.e(ThemeColorMode.Light, g.d(-205290604, new b(offerHalfCardFragment, i4), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    OfferHalfCardInfo offerHalfCardInfo = offerHalfCardFragment.N;
                    String title = offerHalfCardInfo != null ? offerHalfCardInfo.getTitle() : null;
                    OfferHalfCardInfo offerHalfCardInfo2 = offerHalfCardFragment.N;
                    String subtitle = offerHalfCardInfo2 != null ? offerHalfCardInfo2.getSubtitle() : null;
                    OfferHalfCardInfo offerHalfCardInfo3 = offerHalfCardFragment.N;
                    String couponCode = offerHalfCardInfo3 != null ? offerHalfCardInfo3.getCouponCode() : null;
                    OfferHalfCardInfo offerHalfCardInfo4 = offerHalfCardFragment.N;
                    String offerImageId = offerHalfCardInfo4 != null ? offerHalfCardInfo4.getOfferImageId() : null;
                    OfferHalfCardInfo offerHalfCardInfo5 = offerHalfCardFragment.N;
                    String tncTitle = offerHalfCardInfo5 != null ? offerHalfCardInfo5.getTncTitle() : null;
                    OfferHalfCardInfo offerHalfCardInfo6 = offerHalfCardFragment.N;
                    List tnc = offerHalfCardInfo6 != null ? offerHalfCardInfo6.getTnc() : null;
                    OfferHalfCardInfo offerHalfCardInfo7 = offerHalfCardFragment.N;
                    if (offerHalfCardInfo7 == null || (businessLine = offerHalfCardInfo7.getBusinessLine()) == null) {
                        businessLine = BusinessLine.Food;
                    }
                    d dVar = new d(title, subtitle, couponCode, offerImageId, tncTitle, tnc, businessLine, offerHalfCardFragment.O);
                    boolean zI = i0Var2.i(offerHalfCardFragment);
                    Object objU = i0Var2.U();
                    w0 w0Var = l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new c(offerHalfCardFragment, i4);
                        i0Var2.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    boolean zI2 = i0Var2.i(offerHalfCardFragment);
                    Object objU2 = i0Var2.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new c(offerHalfCardFragment, i3);
                        i0Var2.t0(objU2);
                    }
                    o.i(dVar, function0, (Function0) objU2, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
