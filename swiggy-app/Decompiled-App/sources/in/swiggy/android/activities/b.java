package in.swiggy.android.activities;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.lifecycle.ViewModelKt;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.viewmodels.settings.GTMEventsType;
import in.swiggy.android.mvvm.viewmodels.settings.SettingsActivityViewModel$onDeleteAccountDialogClicked$$inlined$ioScope$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29830a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29831c;

    public /* synthetic */ b(h1 h1Var, SettingsActivity settingsActivity) {
        this.f29830a = 3;
        this.f29831c = h1Var;
        this.b = settingsActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ThemeType themeType;
        int i2 = this.f29830a;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        Object obj3 = this.b;
        Object obj4 = this.f29831c;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final int i3 = 1;
        switch (i2) {
            case 0:
                AddressActivityV5 addressActivityV5 = (AddressActivityV5) obj3;
                y2 y2Var = (y2) obj4;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i4 = AddressActivityV5.y;
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    h1 h1VarD = androidx.compose.runtime.t.d(addressActivityV5.C0().f28990j, i0Var, 0);
                    in.swiggy.address.v5.actionHandler.a aVar = (in.swiggy.address.v5.actionHandler.a) addressActivityV5.s.getF87262a();
                    in.swiggy.address.v5.actionHandler.b bVar = (in.swiggy.address.v5.actionHandler.b) addressActivityV5.t.getF87262a();
                    in.swiggy.address.ui.addAddress.b bVar2 = (in.swiggy.address.ui.addAddress.b) y2Var.getValue();
                    h1 h1VarD2 = androidx.compose.runtime.t.d(addressActivityV5.C0().n, i0Var, 0);
                    h1 h1VarD3 = androidx.compose.runtime.t.d(addressActivityV5.C0().o, i0Var, 0);
                    h1 h1VarD4 = androidx.compose.runtime.t.d(addressActivityV5.C0().y, i0Var, 0);
                    boolean zI = i0Var.i(addressActivityV5);
                    Object objU = i0Var.U();
                    if (zI || objU == w0Var) {
                        objU = new a(addressActivityV5, 1);
                        i0Var.t0(objU);
                    }
                    in.swiggy.address.v5.ui.e.a(h1VarD, aVar, bVar, bVar2, h1VarD2, h1VarD3, h1VarD4, (Function1) objU, i0Var, 576);
                    in.swiggy.address.v5.ui.errorDialog.data.k kVar = (in.swiggy.address.v5.ui.errorDialog.data.k) androidx.compose.runtime.t.d(addressActivityV5.C0().w, i0Var, 0).getValue();
                    in.swiggy.address.v5.e eVarC0 = addressActivityV5.C0();
                    boolean zI2 = i0Var.i(eVarC0);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        AddressActivityV5$onCreate$2$1$1$2$1 addressActivityV5$onCreate$2$1$1$2$1 = new AddressActivityV5$onCreate$2$1$1$2$1(1, eVarC0, in.swiggy.address.v5.e.class, "errorDialogCtaHandler", "errorDialogCtaHandler(Lin/swiggy/address/v5/ui/errorDialog/data/AddressErrorCTAAction;)V", 0);
                        i0Var.t0(addressActivityV5$onCreate$2$1$1$2$1);
                        objU2 = addressActivityV5$onCreate$2$1$1$2$1;
                    }
                    in.swiggy.android.utils.toolargetool.d.b(kVar, (Function1) ((kotlin.reflect.f) objU2), i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                AddressActivityV5 addressActivityV6 = (AddressActivityV5) obj3;
                ThemeType themeType2 = (ThemeType) obj4;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i5 = AddressActivityV5.y;
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.runtime.j.a(in.swiggy.android.composer.common.s.f37745a.a(themeType2), androidx.compose.runtime.internal.g.d(888204724, new b(objArr == true ? 1 : 0, addressActivityV6, androidx.compose.runtime.t.d(addressActivityV6.C0().f28993m, i0Var2, 0)), i0Var2), i0Var2, 56);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                ThemeType themeType3 = (ThemeType) obj3;
                SearchLocationActivityV3 searchLocationActivityV3 = (SearchLocationActivityV3) obj4;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i6 = SearchLocationActivityV3.B;
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    androidx.compose.runtime.j.a(in.swiggy.android.composer.common.s.f37745a.a(themeType3), androidx.compose.runtime.internal.g.d(-921553830, new r0(searchLocationActivityV3), i0Var3), i0Var3, 56);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            default:
                y2 y2Var2 = (y2) obj4;
                final SettingsActivity settingsActivity = (SettingsActivity) obj3;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int i7 = SettingsActivity.G;
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    if (y2Var2 != null) {
                        i0Var4.j0(-1663229788);
                        in.swiggy.android.composer.feature.settings.ui.state.e eVar = (in.swiggy.android.composer.feature.settings.ui.state.e) y2Var2.getValue();
                        in.swiggy.android.commons.utils.a aVar2 = settingsActivity.D;
                        if (aVar2 == null) {
                            Intrinsics.l("appBuildDetails");
                            throw null;
                        }
                        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar2).a();
                        appTypeA.getClass();
                        int i8 = in.swiggy.android.apputils.b.f30287a[appTypeA.ordinal()];
                        if (i8 != 1) {
                            themeType = i8 != 2 ? ThemeType.DEFAULT : ThemeType.TOING;
                        } else {
                            themeType = ThemeType.INSTAMART_LIGHT;
                        }
                        ThemeType themeType4 = themeType;
                        in.swiggy.android.commons.utils.a aVar3 = settingsActivity.D;
                        if (aVar3 == null) {
                            Intrinsics.l("appBuildDetails");
                            throw null;
                        }
                        boolean zG0 = com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) aVar3).a());
                        boolean zI3 = i0Var4.i(settingsActivity);
                        Object objU3 = i0Var4.U();
                        if (zI3 || objU3 == w0Var) {
                            objU3 = new u0(settingsActivity, i3);
                            i0Var4.t0(objU3);
                        }
                        Function2 function2 = (Function2) objU3;
                        boolean zI4 = i0Var4.i(settingsActivity);
                        Object objU4 = i0Var4.U();
                        if (zI4 || objU4 == w0Var) {
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            objU4 = new Function1() { // from class: in.swiggy.android.activities.v0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    int i9 = objArr3;
                                    SettingsActivity settingsActivity2 = settingsActivity;
                                    switch (i9) {
                                        case 0:
                                            String str = (String) obj5;
                                            int i10 = SettingsActivity.G;
                                            str.getClass();
                                            in.swiggy.android.mvvm.viewmodels.settings.d dVar = settingsActivity2.A;
                                            if (dVar != null) {
                                                dVar.u4(str, false);
                                            }
                                            in.swiggy.android.mvvm.viewmodels.settings.d dVar2 = settingsActivity2.A;
                                            if (dVar2 != null) {
                                                dVar2.p4();
                                            }
                                            break;
                                        default:
                                            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                            in.swiggy.android.mvvm.viewmodels.settings.d dVar3 = settingsActivity2.A;
                                            if (dVar3 != null) {
                                                dVar3.x4(null, false, false);
                                                if (zBooleanValue) {
                                                    dVar3.w4("", GTMEventsType.DELETE_ACCOUNT_PROCEED__BUTTON_CLICKED);
                                                    try {
                                                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(dVar3), in.swiggy.android.commons.utils.f.c().plus(in.swiggy.android.commons.utils.f.b().R0()), null, new SettingsActivityViewModel$onDeleteAccountDialogClicked$$inlined$ioScope$1(dVar3, null), 2);
                                                    } catch (Throwable th) {
                                                        dVar3.x4("Something went wrong, Please try again", true, false);
                                                        in.swiggy.android.commons.utils.w.l(PayUAnalyticsConstant.PA_CT_DATA_PARAM, th);
                                                    }
                                                } else {
                                                    dVar3.w4("", GTMEventsType.DELETE_ACCOUNT_CANCELLED_BUTTON_CLICKED);
                                                }
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var4.t0(objU4);
                        }
                        Function1 function1 = (Function1) objU4;
                        boolean zI5 = i0Var4.i(settingsActivity);
                        Object objU5 = i0Var4.U();
                        if (zI5 || objU5 == w0Var) {
                            objU5 = new t0(settingsActivity, 5);
                            i0Var4.t0(objU5);
                        }
                        Function0 function0 = (Function0) objU5;
                        boolean zI6 = i0Var4.i(settingsActivity);
                        Object objU6 = i0Var4.U();
                        if (zI6 || objU6 == w0Var) {
                            objU6 = new t0(settingsActivity, 6);
                            i0Var4.t0(objU6);
                        }
                        Function0 function3 = (Function0) objU6;
                        boolean zI7 = i0Var4.i(settingsActivity);
                        Object objU7 = i0Var4.U();
                        if (zI7 || objU7 == w0Var) {
                            objU7 = new t0(settingsActivity, 7);
                            i0Var4.t0(objU7);
                        }
                        Function0 function4 = (Function0) objU7;
                        boolean zI8 = i0Var4.i(settingsActivity);
                        Object objU8 = i0Var4.U();
                        if (zI8 || objU8 == w0Var) {
                            objU8 = new Function1() { // from class: in.swiggy.android.activities.v0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    int i9 = i3;
                                    SettingsActivity settingsActivity2 = settingsActivity;
                                    switch (i9) {
                                        case 0:
                                            String str = (String) obj5;
                                            int i10 = SettingsActivity.G;
                                            str.getClass();
                                            in.swiggy.android.mvvm.viewmodels.settings.d dVar = settingsActivity2.A;
                                            if (dVar != null) {
                                                dVar.u4(str, false);
                                            }
                                            in.swiggy.android.mvvm.viewmodels.settings.d dVar2 = settingsActivity2.A;
                                            if (dVar2 != null) {
                                                dVar2.p4();
                                            }
                                            break;
                                        default:
                                            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                                            in.swiggy.android.mvvm.viewmodels.settings.d dVar3 = settingsActivity2.A;
                                            if (dVar3 != null) {
                                                dVar3.x4(null, false, false);
                                                if (zBooleanValue) {
                                                    dVar3.w4("", GTMEventsType.DELETE_ACCOUNT_PROCEED__BUTTON_CLICKED);
                                                    try {
                                                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(dVar3), in.swiggy.android.commons.utils.f.c().plus(in.swiggy.android.commons.utils.f.b().R0()), null, new SettingsActivityViewModel$onDeleteAccountDialogClicked$$inlined$ioScope$1(dVar3, null), 2);
                                                    } catch (Throwable th) {
                                                        dVar3.x4("Something went wrong, Please try again", true, false);
                                                        in.swiggy.android.commons.utils.w.l(PayUAnalyticsConstant.PA_CT_DATA_PARAM, th);
                                                    }
                                                } else {
                                                    dVar3.w4("", GTMEventsType.DELETE_ACCOUNT_CANCELLED_BUTTON_CLICKED);
                                                }
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var4.t0(objU8);
                        }
                        Function1 function5 = (Function1) objU8;
                        boolean zI9 = i0Var4.i(settingsActivity);
                        Object objU9 = i0Var4.U();
                        if (zI9 || objU9 == w0Var) {
                            objU9 = new t0(settingsActivity, 1);
                            i0Var4.t0(objU9);
                        }
                        Function0 function6 = (Function0) objU9;
                        boolean zI10 = i0Var4.i(settingsActivity);
                        Object objU10 = i0Var4.U();
                        if (zI10 || objU10 == w0Var) {
                            objU10 = new t0(settingsActivity, 2);
                            i0Var4.t0(objU10);
                        }
                        Function0 function7 = (Function0) objU10;
                        boolean zI11 = i0Var4.i(settingsActivity);
                        Object objU11 = i0Var4.U();
                        if (zI11 || objU11 == w0Var) {
                            objU11 = new t0(settingsActivity, 3);
                            i0Var4.t0(objU11);
                        }
                        Function0 function8 = (Function0) objU11;
                        boolean zI12 = i0Var4.i(settingsActivity);
                        Object objU12 = i0Var4.U();
                        if (zI12 || objU12 == w0Var) {
                            objU12 = new t0(settingsActivity, 4);
                            i0Var4.t0(objU12);
                        }
                        in.swiggy.android.composer.feature.settings.ui.f.k(eVar, function2, function1, function0, function3, function4, function5, function6, function7, function8, (Function0) objU12, zG0, themeType4, i0Var4, 8);
                    } else {
                        i0Var4.j0(-1667857344);
                    }
                    i0Var4.s(false);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f29830a = i2;
        this.b = obj;
        this.f29831c = obj2;
    }
}
