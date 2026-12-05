package in.swiggy.android.widget.grid.open.item.v4.compose;

import android.view.View;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.widget.rig.compose.kit.l1;
import in.swiggy.android.widget.rig.compose.kit.v1;
import in.swiggy.android.widget.rig.compose.t0;
import in.swiggy.dls.do_component_kit.offerwidget.v1.AddonOfferItemV1;
import in.swiggy.dls.do_component_kit.offerwidget.v1.OfferItemV1;
import in.swiggy.dls.do_component_kit.offerwidget.v1.OfferPanelV1;
import in.swiggy.dls.do_component_kit.offerwidget.v1.OfferTabbedPageV1;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferPanelV2;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferTabbedPageV2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72442a;

    public /* synthetic */ a(int i2) {
        this.f72442a = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f72442a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    y.b("KYC", TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.COLOR_WARNING, null, 1, 0, null, null, i0Var, 25014, 232);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                y.v((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 2:
                ((IMProductWithAnalytics) obj).getClass();
                return Unit.f87273a;
            case 3:
                ((Boolean) obj2).booleanValue();
                ((IMProductWithAnalytics) obj).getClass();
                return Unit.f87273a;
            case 4:
                ((Boolean) obj2).booleanValue();
                ((IMProductWithAnalytics) obj).getClass();
                return Unit.f87273a;
            case 5:
                ((Boolean) obj2).booleanValue();
                ((IMProductWithAnalytics) obj).getClass();
                return Unit.f87273a;
            case 6:
                ((Integer) obj2).getClass();
                com.payu.crashlogger.e.b((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 7:
                ((Integer) obj2).getClass();
                com.payu.crashlogger.e.g((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 8:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.d((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 9:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.j((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 10:
                ((Integer) obj).getClass();
                in.swiggy.android.widget.presearchquery.compose.n nVar = (in.swiggy.android.widget.presearchquery.compose.n) obj2;
                nVar.getClass();
                return nVar.f76223a;
            case 11:
                ((Integer) obj).getClass();
                in.swiggy.android.widget.presearchquery.compose.n nVar2 = (in.swiggy.android.widget.presearchquery.compose.n) obj2;
                nVar2.getClass();
                return nVar2.f76223a;
            case 12:
                int iIntValue2 = ((Integer) obj).intValue();
                in.swiggy.android.widget.rdg.compose.kit.h hVar = (in.swiggy.android.widget.rdg.compose.kit.h) obj2;
                hVar.getClass();
                return androidx.compose.ui.unit.a.i(iIntValue2, hVar.k(), ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
            case 13:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.restaurant.license.compose.c.c((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 14:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    t0.f(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.dls.componentkit.l.view_more_text), TextStyleV2.BODY2_NEUTRAL_BOLD, i0Var2, 48);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 15:
                ((Integer) obj).getClass();
                in.swiggy.android.widget.rig.compose.kit.g gVar = (in.swiggy.android.widget.rig.compose.kit.g) obj2;
                gVar.getClass();
                return gVar.f77694a;
            case 16:
                ((Integer) obj).intValue();
                l1 l1Var = (l1) obj2;
                l1Var.getClass();
                return l1Var.f77747a;
            case 17:
                ((Integer) obj2).getClass();
                t0.p((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 18:
                ((Integer) obj2).getClass();
                t0.r((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj).intValue();
                l1 l1Var2 = (l1) obj2;
                l1Var2.getClass();
                return l1Var2.f77747a;
            case 20:
                ((Integer) obj).getClass();
                v1 v1Var = (v1) obj2;
                v1Var.getClass();
                return v1Var.f77827a;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.searchlanding.loading.compose.j.c((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.searchsuggestion.loading.compose.l.c((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 23:
                ((Integer) obj2).getClass();
                androidx.transition.o.k((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 24:
                ((Integer) obj).intValue();
                in.swiggy.android.widget.stacked.widget.compose.kit.g gVar2 = (in.swiggy.android.widget.stacked.widget.compose.kit.g) obj2;
                gVar2.getClass();
                return gVar2.f78464a;
            case 25:
                ((Integer) obj).getClass();
                List list = (List) obj2;
                list.getClass();
                return CollectionsKt.b0(list, "-", null, null, new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(8), 30);
            case 26:
                View view = (View) obj;
                in.swiggy.dls.do_component_kit.offerwidget.model.d dVar = (in.swiggy.dls.do_component_kit.offerwidget.model.d) obj2;
                int i2 = OfferPanelV1.n;
                view.getClass();
                dVar.getClass();
                AddonOfferItemV1 addonOfferItemV1 = view instanceof AddonOfferItemV1 ? (AddonOfferItemV1) view : null;
                if (addonOfferItemV1 != null) {
                    addonOfferItemV1.setDataModel(dVar);
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                View view2 = (View) obj;
                in.swiggy.dls.do_component_kit.offerwidget.model.j jVar = (in.swiggy.dls.do_component_kit.offerwidget.model.j) obj2;
                int i3 = OfferPanelV1.n;
                view2.getClass();
                jVar.getClass();
                OfferTabbedPageV1 offerTabbedPageV1 = view2 instanceof OfferTabbedPageV1 ? (OfferTabbedPageV1) view2 : null;
                if (offerTabbedPageV1 != null) {
                    offerTabbedPageV1.setDataModel(jVar);
                }
                return Unit.f87273a;
            case 28:
                View view3 = (View) obj;
                in.swiggy.dls.do_component_kit.offerwidget.model.d dVar2 = (in.swiggy.dls.do_component_kit.offerwidget.model.d) obj2;
                int i4 = OfferTabbedPageV1.f83061g;
                view3.getClass();
                dVar2.getClass();
                OfferItemV1 offerItemV1 = view3 instanceof OfferItemV1 ? (OfferItemV1) view3 : null;
                if (offerItemV1 != null) {
                    offerItemV1.setDataModel(dVar2);
                }
                return Unit.f87273a;
            default:
                View view4 = (View) obj;
                in.swiggy.dls.do_component_kit.offerwidget.model.j jVar2 = (in.swiggy.dls.do_component_kit.offerwidget.model.j) obj2;
                int i5 = OfferPanelV2.q;
                view4.getClass();
                jVar2.getClass();
                OfferTabbedPageV2 offerTabbedPageV2 = view4 instanceof OfferTabbedPageV2 ? (OfferTabbedPageV2) view4 : null;
                if (offerTabbedPageV2 != null) {
                    offerTabbedPageV2.setDataModel(jVar2);
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a(int i2, int i3) {
        this.f72442a = i3;
    }
}
