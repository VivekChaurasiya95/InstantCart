package in.swiggy.android.commonapp.search.compose.result.veg;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.accounts.fragmentservices.impl.e;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.VegModePopupInfo;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchVegModeBridge$useCase$1 extends FunctionReferenceImpl implements Function1<h, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VegModePopupInfo vegModePopupInfoB;
        VegPopupSelectionFragment vegPopupSelectionFragmentD;
        Dialog dialog;
        h hVar = (h) obj;
        hVar.getClass();
        b bVar = (b) this.receiver;
        e eVar = bVar.f31703c;
        if (eVar == null || !bVar.e(eVar)) {
            eVar = null;
        }
        if (eVar != null) {
            d dVar = (d) ((in.swiggy.android.compose.search.result.veg.e) eVar.b);
            dVar.getClass();
            c cVar = dVar.f31717e;
            if (cVar != null && (vegModePopupInfoB = hVar.b()) != null && dVar.a()) {
                FragmentManager supportFragmentManager = dVar.f31714a.getSupportFragmentManager();
                supportFragmentManager.getClass();
                if (!supportFragmentManager.isStateSaved() && ((vegPopupSelectionFragmentD = dVar.d()) != null || supportFragmentManager.findFragmentByTag("VegPopupSelectionFragment") == null)) {
                    if (vegPopupSelectionFragmentD == null || !vegPopupSelectionFragmentD.isAdded() || vegPopupSelectionFragmentD.isRemoving() || (dialog = vegPopupSelectionFragmentD.getDialog()) == null || !dialog.isShowing()) {
                        if (vegPopupSelectionFragmentD != null && vegPopupSelectionFragmentD.isAdded()) {
                            vegPopupSelectionFragmentD.dismissAllowingStateLoss();
                        }
                        dVar.f31718f = null;
                        if (supportFragmentManager.findFragmentByTag("VegPopupSelectionFragment") == null) {
                            String str = dVar.b;
                            str.getClass();
                            VegPopupSelectionFragment vegPopupSelectionFragment = new VegPopupSelectionFragment();
                            Bundle bundle = new Bundle();
                            bundle.putParcelable("popup_data", vegModePopupInfoB);
                            bundle.putBoolean("is_gourmet_dark", false);
                            bundle.putString("veg_selection_result_key", str);
                            vegPopupSelectionFragment.setArguments(bundle);
                            dVar.f31718f = vegPopupSelectionFragment;
                            in.swiggy.android.dodineoutwidgets.di.a.M(vegPopupSelectionFragment, supportFragmentManager, "VegPopupSelectionFragment", true);
                            cVar.a();
                        }
                    } else {
                        cVar.a();
                    }
                }
            }
        }
        return Unit.f87273a;
    }
}
