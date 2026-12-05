package in.swiggy.android.commonsui.bindingadapters;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.discovery.pmm.FoodPmmOrchestrator$PmmType;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.dls.componentkit.vegmode.VegModeToggleState;
import in.swiggy.dls.componentkit.vegmode.VegModeView;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32182a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i2) {
        this.f32182a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VegModeToggleState vegModeToggleStateF;
        Function1 function1;
        int i2 = this.f32182a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Function0 function0 = (Function0) obj;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            case 1:
                in.swiggy.android.discovery.category.h hVar = (in.swiggy.android.discovery.category.h) obj;
                if (!hVar.c1) {
                    view.setEnabled(false);
                    hVar.c1 = true;
                    hVar.A0 = true;
                    hVar.K.invoke();
                    dagger.a aVar = hVar.f41663e;
                    in.swiggy.android.discovery.category.p pVar = hVar.U;
                    String strK = defpackage.w.k("", pVar != null ? pVar.getCtaText() : null);
                    in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) aVar.get();
                    String str = (String) hVar.M.invoke();
                    in.swiggy.android.discovery.category.p pVar2 = hVar.U;
                    String greetingText = pVar2 != null ? pVar2.getGreetingText() : null;
                    in.swiggy.android.discovery.category.p pVar3 = hVar.U;
                    String strO = androidx.camera.camera2.internal.l.o(greetingText, pVar3 != null ? pVar3.getFtueText() : null);
                    HashMap map = new HashMap();
                    if (((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) hVar.f41664f.get())).D()) {
                        map.put("ui_version", "v2");
                    }
                    in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(str, "click-ftue-popup", strO, 0, strK, map);
                    cVarS.getClass();
                    ((in.swiggy.android.analytics.interfaces.a) aVar.get()).d(cVarS);
                    MutableLiveData mutableLiveData = hVar.e1;
                    Boolean bool = Boolean.FALSE;
                    mutableLiveData.setValue(bool);
                    hVar.T.f(false);
                    in.swiggy.android.discovery.pageviewmodels.n.b = true;
                    in.swiggy.android.discovery.pmm.a.f42307a.c(FoodPmmOrchestrator$PmmType.BL_FTUE);
                    hVar.z.f(null);
                    in.swiggy.android.deeplink.interfaces.b bVar = hVar.J;
                    String str2 = ((in.swiggy.android.discovery.dynamicbottombar.b) hVar.Q).b;
                    boolean zA = com.bumptech.glide.e.A(((in.swiggy.android.deeplinks.a) bVar).e(str2 != null ? str2 : ""));
                    in.swiggy.android.mvvm.home.viewmodel.j jVar = hVar.P;
                    if (zA) {
                        Boolean bool2 = Boolean.TRUE;
                        jVar.invoke(bool2, bool2);
                    } else {
                        jVar.invoke(bool, bool);
                    }
                    hVar.O.invoke(Float.valueOf(1.0f));
                    break;
                }
                break;
            default:
                VegModeView vegModeView = (VegModeView) obj;
                int i3 = VegModeView.f82245i;
                in.swiggy.android.widget.grid.meals.view.di.a.C(vegModeView, Haptic.Neutral);
                in.swiggy.dls.componentkit.vegmode.a aVar3 = vegModeView.b;
                if (aVar3 != null && (vegModeToggleStateF = aVar3.f()) != null && (function1 = vegModeView.f82249e) != null) {
                    function1.invoke(vegModeToggleStateF);
                    break;
                }
                break;
        }
    }
}
