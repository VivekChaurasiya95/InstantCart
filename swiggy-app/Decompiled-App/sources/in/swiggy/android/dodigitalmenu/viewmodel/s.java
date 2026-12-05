package in.swiggy.android.dodigitalmenu.viewmodel;

import android.os.Build;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dodigitalmenu.manager.DigitalMenuAction$TablePinAction$PinState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46489a;
    public final /* synthetic */ e0 b;

    public /* synthetic */ s(e0 e0Var, int i2) {
        this.f46489a = i2;
        this.b = e0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f46489a;
        e0 e0Var = this.b;
        switch (i2) {
            case 0:
                if (((in.swiggy.android.repositories.saveablecontexts.f) e0Var.u4()).T()) {
                    e0Var.k4(e0Var.n2, e0Var.o2);
                    e0Var.j4();
                    if (Build.VERSION.SDK_INT >= 26) {
                        in.swiggy.android.dodigitalmenu.curation.i iVar = in.swiggy.android.dodigitalmenu.curation.j.Companion;
                        IFeatureFlags iFeatureFlags = e0Var.z;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        iVar.getClass();
                        if (in.swiggy.android.dodigitalmenu.curation.i.a(iFeatureFlags)) {
                            in.swiggy.android.dodigitalmenu.curation.r rVarS4 = e0Var.s4();
                            rVarS4.f45894i = null;
                            u1 u1Var = rVarS4.f45892g;
                            if (u1Var != null) {
                                u1Var.e(null);
                            }
                            rVarS4.f45892g = null;
                            rVarS4.f45893h = null;
                            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(e0Var), null, null, new DoDigitalMenuViewModel$retryCurationAfterLogin$1(e0Var, null), 3);
                            if (!e0Var.o4().f45943a.isEmpty()) {
                                e0Var.O = null;
                                e0Var.R4();
                            }
                        }
                    }
                } else {
                    e0Var.b2 = false;
                }
                return Unit.f87273a;
            case 1:
                e0Var.d5(((Integer) obj).intValue());
                return Unit.f87273a;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                MutableLiveData mutableLiveData = e0Var.Q2;
                in.swiggy.android.dodigitalmenu.model.l lVar = (in.swiggy.android.dodigitalmenu.model.l) mutableLiveData.getValue();
                if (lVar instanceof in.swiggy.android.dodigitalmenu.model.i) {
                    in.swiggy.android.dodigitalmenu.model.i iVar2 = (in.swiggy.android.dodigitalmenu.model.i) lVar;
                    mutableLiveData.postValue(new in.swiggy.android.dodigitalmenu.model.i(iVar2.f45979a, iVar2.b, fFloatValue));
                }
                return Unit.f87273a;
            case 3:
                ((String) obj).getClass();
                in.swiggy.android.dodigitalmenu.model.response.d dVar = (in.swiggy.android.dodigitalmenu.model.response.d) e0Var.c3.getValue();
                if (dVar != null) {
                    String str = dVar.b;
                    DigitalMenuAction$TablePinAction$PinState digitalMenuAction$TablePinAction$PinState = DigitalMenuAction$TablePinAction$PinState.SHOW_PIN;
                    in.swiggy.android.dodigitalmenu.manager.i iVar3 = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
                    in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.h(str, "", digitalMenuAction$TablePinAction$PinState));
                }
                return Unit.f87273a;
            default:
                int iIntValue = ((Integer) obj).intValue();
                if (e0Var.f2) {
                    return Unit.f87273a;
                }
                e0Var.H.f(iIntValue);
                if (e0Var.c1) {
                    in.swiggy.android.menu.category.b bVar = (in.swiggy.android.menu.category.b) e0Var.f46401k.f45956j.b;
                    if (bVar != null) {
                        bVar.f55667f = iIntValue;
                        ArrayList arrayListB = bVar.b();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : arrayListB) {
                            if (obj2 instanceof in.swiggy.android.listingkit.interfaces.p) {
                                arrayList.add(obj2);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((in.swiggy.android.listingkit.interfaces.p) it.next()).f3(0);
                        }
                        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iIntValue, arrayListB);
                        if (aVar instanceof in.swiggy.android.listingkit.interfaces.p) {
                            ((in.swiggy.android.listingkit.interfaces.p) aVar).f3(100);
                        }
                    }
                    in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iIntValue, e0Var.I);
                    if (aVar2 != null && (aVar2 instanceof in.swiggy.android.dish.dishviewmodels.d)) {
                        ((in.swiggy.android.dish.dishviewmodels.d) aVar2).n();
                    }
                }
                return Unit.f87273a;
        }
    }
}
