package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DigitalMenuPinSyncPayLoad;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46393a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    public /* synthetic */ d0(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f46393a = i2;
        this.b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        u1 u1Var;
        String str;
        Object objCollect;
        int i2 = this.f46393a;
        String str2 = "";
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.dodigitalmenu.usecase.g gVar = (in.swiggy.android.dodigitalmenu.usecase.g) obj;
                e0 e0Var = (e0) aVar;
                Object obj2 = gVar.f46254a;
                Object obj3 = gVar.b;
                kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(e0Var);
                kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.internal.m.f88127a, null, new DoDigitalMenuViewModel$handleCombinedResults$1(e0Var, obj2, obj3, null), 2);
                return Unit.f87273a;
            case 1:
                e0 e0Var2 = (e0) aVar;
                if (Intrinsics.e(e0Var2.S2.getValue(), Boolean.TRUE) && ((u1Var = e0Var2.d2) == null || !u1Var.a())) {
                    e0Var2.c2 = true;
                    in.swiggy.android.docart.cart.c cVar = e0Var2.m4().f46450g;
                    if (cVar != null) {
                        cVar.invoke();
                    }
                    e0Var2.e2 = null;
                    e0Var2.d2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(e0Var2), null, null, new DoDigitalMenuViewModel$prefetchMenuForRefresh$1(e0Var2, null), 3);
                }
                return Unit.f87273a;
            case 2:
                Object objD = kotlinx.coroutines.n.D(in.swiggy.android.commons.utils.f.b().w2(), new DoDigitalMenuViewModel$observePinDataSignals$1$1$1((e0) aVar, (DigitalMenuPinSyncPayLoad) obj, null), dVar);
                return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
            case 3:
                Object obj4 = ((Result) obj).f87264a;
                e0 e0Var3 = (e0) aVar;
                Throwable thA = Result.a(obj4);
                if (thA == null) {
                    MutableLiveData mutableLiveData = e0Var3.D2;
                    MutableLiveData mutableLiveData2 = e0Var3.z2;
                    MutableLiveData mutableLiveData3 = e0Var3.K2;
                    MutableLiveData mutableLiveData4 = e0Var3.M2;
                    in.swiggy.android.dodigitalmenu.model.response.d dVar2 = ((in.swiggy.android.dodigitalmenu.usecase.i) obj4).b;
                    if (dVar2 != null && (str = dVar2.f46026g) != null) {
                        str2 = str;
                    }
                    e0Var3.p2 = str2;
                    e0Var3.a5(e0Var3.n2, e0Var3.o2, str2);
                    m mVarM4 = e0Var3.m4();
                    String str3 = e0Var3.n2;
                    String str4 = e0Var3.o2;
                    String str5 = e0Var3.p2;
                    androidx.compose.ui.unit.a.u(str3, str4, str5);
                    mVarM4.f46445a = str3;
                    mVarM4.b = str4;
                    mVarM4.f46446c = str5;
                    in.swiggy.android.widget_item_textbanner.d dVar3 = (in.swiggy.android.widget_item_textbanner.d) mutableLiveData4.getValue();
                    if (dVar3 != null) {
                        dVar3.f79412k = e0Var3.p2;
                    }
                    in.swiggy.android.widget_item_textbanner.d dVar4 = (in.swiggy.android.widget_item_textbanner.d) mutableLiveData4.getValue();
                    if (dVar4 != null) {
                        dVar4.f79413l = dVar2 != null ? dVar2.b : null;
                    }
                    in.swiggy.android.widget_item_textbanner.d dVar5 = (in.swiggy.android.widget_item_textbanner.d) mutableLiveData4.getValue();
                    if (dVar5 != null) {
                        dVar5.f79414m = dVar2 != null ? dVar2.f46022c : null;
                    }
                    in.swiggy.android.dodineoutwidgets.viewmodels.offers.d dVar6 = (in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) mutableLiveData3.getValue();
                    if (dVar6 != null) {
                        e0Var3.b5(dVar6);
                    }
                    in.swiggy.android.dodineoutwidgets.viewmodels.offers.d dVar7 = (in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) mutableLiveData3.getValue();
                    if (dVar7 != null) {
                        dVar7.n();
                    }
                    c cVar2 = (c) mutableLiveData2.getValue();
                    if (cVar2 != null) {
                        cVar2.R3(e0Var3.p2, e0Var3.x4());
                    }
                    c cVar3 = (c) mutableLiveData2.getValue();
                    if (cVar3 != null) {
                        cVar3.f46385j = dVar2 != null ? dVar2.f46022c : null;
                    }
                    if (dVar2 != null) {
                        String str6 = dVar2.f46025f;
                        String str7 = dVar2.b;
                        e0Var3.c3.postValue(dVar2);
                        h0 h0Var = (h0) e0Var3.B2.getValue();
                        if (h0Var != null) {
                            String str8 = e0Var3.o2;
                            h0Var.f46412i = dVar2;
                            h0Var.f46413j = str8;
                        }
                        p0 p0Var = (p0) mutableLiveData.getValue();
                        if (p0Var != null) {
                            p0Var.p = e0Var3.o2;
                        }
                        p0 p0Var2 = (p0) mutableLiveData.getValue();
                        if (p0Var2 != null) {
                            String str9 = dVar2.f46022c;
                            String str10 = dVar2.f46026g;
                            p0Var2.q = str9;
                            p0Var2.r = str7;
                            p0Var2.s = str10;
                        }
                        switch (a0.f46377a[dVar2.f46021a.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                                e0Var3.W = true;
                                e0Var3.X = true;
                                e0Var3.l5(str7);
                                break;
                            case 4:
                                if (!e0Var3.x4()) {
                                    e0Var3.Y = true;
                                } else {
                                    e0Var3.W = true;
                                }
                                break;
                            case 5:
                                if (!e0Var3.x4()) {
                                    e0Var3.W = false;
                                    e0Var3.Y4(str6, false);
                                } else {
                                    e0Var3.W = true;
                                }
                                break;
                            case 6:
                                e0Var3.W = true;
                                e0Var3.X = true;
                                break;
                            default:
                                e0Var3.W = false;
                                e0Var3.Y4(str6, false);
                                break;
                        }
                    } else {
                        e0Var3.W = false;
                    }
                } else {
                    e0.Companion.getClass();
                    in.swiggy.android.commons.utils.w.l("e0", thA);
                }
                Object objV4 = e0Var3.V4(dVar);
                return objV4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objV4 : Unit.f87273a;
            case 4:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                if (fVar instanceof in.swiggy.android.tejas.h) {
                    ((e0) aVar).e2 = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c();
                }
                return Unit.f87273a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                in.swiggy.android.dodigitalmenu.lda.d dVar8 = ((l) aVar).f46438f;
                in.swiggy.android.repositories.saveablecontexts.f fVar2 = (in.swiggy.android.repositories.saveablecontexts.f) dVar8.f45919c;
                if (!fVar2.T() || dVar8.u.length() == 0) {
                    objCollect = Unit.f87273a;
                } else {
                    in.swiggy.android.dodigitalmenu.usecase.l lVar = dVar8.b;
                    String str11 = dVar8.u;
                    String strT = fVar2.t();
                    objCollect = kotlinx.coroutines.flow.i.n(lVar.b(str11, strT != null ? strT : "", zBooleanValue), in.swiggy.android.commons.utils.f.b().R0()).collect(in.swiggy.android.dodigitalmenu.lda.c.f45917a, dVar);
                    if (objCollect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        objCollect = Unit.f87273a;
                    }
                }
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
        }
    }
}
