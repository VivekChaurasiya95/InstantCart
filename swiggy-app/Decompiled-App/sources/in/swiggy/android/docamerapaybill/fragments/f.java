package in.swiggy.android.docamerapaybill.fragments;

import android.view.View;
import androidx.activity.i0;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.lazy.staggeredgrid.j;
import androidx.fragment.app.FragmentActivity;
import androidx.work.impl.model.p;
import in.swiggy.android.docamerapaybill.analytics.BillGenerationAnalyticsHelper$ClickAction;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingButton;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingButtonMeta;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingProgressButtonData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetState;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetStateConfig;
import in.swiggy.dls.common_component_kit.model.l;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45388a;
    public final /* synthetic */ PayBillDineoutFragment b;

    public /* synthetic */ f(PayBillDineoutFragment payBillDineoutFragment, int i2) {
        this.f45388a = i2;
        this.b = payBillDineoutFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GenerateBillWidgetData data;
        GenerateBillWidgetData data2;
        Map<GenerateBillWidgetState, GenerateBillWidgetStateConfig> states;
        GenerateBillWidgetStateConfig generateBillWidgetStateConfig;
        GenerateBillFloatingProgressButtonData floatingProgressButton;
        GenerateBillFloatingButton button;
        GenerateBillFloatingButtonMeta meta;
        i0 onBackPressedDispatcher;
        int i2 = this.f45388a;
        Float dismissDelay = null;
        PayBillDineoutFragment payBillDineoutFragment = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
                int i3 = PayBillDineoutFragment.C0;
                bVar.getClass();
                in.swiggy.android.widget.paybill.generation.compose.a aVar = in.swiggy.android.widget.paybill.generation.compose.a.f76091a;
                if (bVar.equals(aVar)) {
                    ((in.swiggy.android.docamerapaybill.viewmodels.e) payBillDineoutFragment.u1()).n4();
                    payBillDineoutFragment.B1(false);
                    FragmentActivity activity = payBillDineoutFragment.getActivity();
                    if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                        onBackPressedDispatcher.c();
                    }
                } else if (bVar instanceof in.swiggy.android.widget.paybill.generation.compose.g) {
                    in.swiggy.android.docamerapaybill.viewmodels.e eVar = (in.swiggy.android.docamerapaybill.viewmodels.e) payBillDineoutFragment.u1();
                    in.swiggy.android.widget.paybill.generation.compose.g gVar = (in.swiggy.android.widget.paybill.generation.compose.g) bVar;
                    eVar.getClass();
                    if (gVar.equals(in.swiggy.android.widget.paybill.generation.compose.d.f76094a)) {
                        eVar.o4(BillGenerationAnalyticsHelper$ClickAction.Generate);
                        eVar.V3();
                        eVar.y1 = false;
                        in.swiggy.android.docamerapaybill.viewmodels.f fVarE4 = eVar.e4();
                        GenerateBillWidgetState generateBillWidgetState = GenerateBillWidgetState.Pending;
                        fVarE4.X3(generateBillWidgetState, Boolean.FALSE);
                        eVar.r4();
                        GenerateBillWidgetEntity generateBillWidgetEntity = eVar.e4().A0;
                        if (generateBillWidgetEntity != null && (data2 = generateBillWidgetEntity.getData()) != null && (states = data2.getStates()) != null && (generateBillWidgetStateConfig = states.get(generateBillWidgetState)) != null && (floatingProgressButton = generateBillWidgetStateConfig.getFloatingProgressButton()) != null && (button = floatingProgressButton.getButton()) != null && (meta = button.getMeta()) != null) {
                            dismissDelay = meta.getDismissDelay();
                        }
                        if (dismissDelay == null || dismissDelay.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            eVar.m4(false);
                        }
                    } else if (gVar.equals(in.swiggy.android.widget.paybill.generation.compose.f.f76096a)) {
                        eVar.o4(BillGenerationAnalyticsHelper$ClickAction.Retry);
                        eVar.V3();
                        eVar.e4().X3(GenerateBillWidgetState.Pending, Boolean.TRUE);
                        eVar.r4();
                        eVar.m4(!eVar.y1);
                    } else if (gVar.equals(in.swiggy.android.widget.paybill.generation.compose.b.f76092a)) {
                        eVar.o4(BillGenerationAnalyticsHelper$ClickAction.Cancel);
                        eVar.V3();
                        eVar.y1 = false;
                        eVar.e4().X3(GenerateBillWidgetState.Generate, Boolean.FALSE);
                    } else if (gVar.equals(in.swiggy.android.widget.paybill.generation.compose.c.f76093a)) {
                        GenerateBillWidgetEntity generateBillWidgetEntity2 = eVar.e4().A0;
                        if (generateBillWidgetEntity2 == null || (data = generateBillWidgetEntity2.getData()) == null || !data.getHideCancelButton()) {
                            eVar.m4(false);
                        }
                    } else if (!gVar.equals(in.swiggy.android.widget.paybill.generation.compose.e.f76095a)) {
                        if (!gVar.equals(aVar)) {
                            p.j();
                            return null;
                        }
                        eVar.n4();
                    }
                }
                return Unit.f87273a;
            case 1:
                String str = (String) obj;
                int i4 = PayBillDineoutFragment.C0;
                View view = payBillDineoutFragment.getView();
                str.getClass();
                new j(view, new l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P(str);
                return Unit.f87273a;
            case 2:
                ((Integer) obj).getClass();
                int i5 = PayBillDineoutFragment.C0;
                in.swiggy.android.docamerapaybill.viewmodels.e eVar2 = (in.swiggy.android.docamerapaybill.viewmodels.e) payBillDineoutFragment.u1();
                eVar2.getClass();
                in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
                in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g("-", eVar2.f45446d));
                eVar2.R.f(false);
                eVar2.W3();
                return Unit.f87273a;
            case 3:
                int i6 = PayBillDineoutFragment.C0;
                if (((Boolean) obj).booleanValue()) {
                    FragmentActivity activity2 = payBillDineoutFragment.getActivity();
                    AppCompatActivity appCompatActivity = activity2 instanceof AppCompatActivity ? (AppCompatActivity) activity2 : null;
                    if (appCompatActivity != null) {
                        in.swiggy.android.navigation.a aVar2 = payBillDineoutFragment.A0;
                        if (aVar2 == null) {
                            Intrinsics.l("iNavigation");
                            throw null;
                        }
                        String str2 = ((in.swiggy.android.docamerapaybill.viewmodels.e) payBillDineoutFragment.u1()).e4().T;
                        if (str2 == null) {
                            str2 = "";
                        }
                        aVar2.e(str2, appCompatActivity, false);
                    }
                }
                return Unit.f87273a;
            default:
                String str3 = (String) obj;
                int i7 = PayBillDineoutFragment.C0;
                str3.getClass();
                if (StringsKt.T(str3)) {
                    return Unit.f87273a;
                }
                FragmentActivity activity3 = payBillDineoutFragment.getActivity();
                AppCompatActivity appCompatActivity2 = activity3 instanceof AppCompatActivity ? (AppCompatActivity) activity3 : null;
                if (appCompatActivity2 != null) {
                    in.swiggy.android.navigation.a aVar3 = payBillDineoutFragment.A0;
                    if (aVar3 == null) {
                        Intrinsics.l("iNavigation");
                        throw null;
                    }
                    aVar3.e(str3, appCompatActivity2, true);
                }
                return Unit.f87273a;
        }
    }
}
