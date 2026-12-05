package in.swiggy.android.activities;

import androidx.compose.runtime.h1;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29875a;
    public final /* synthetic */ SettingsActivity b;

    public /* synthetic */ u0(SettingsActivity settingsActivity, int i2) {
        this.f29875a = i2;
        this.b = settingsActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        h1 h1VarD;
        ThemeType themeType;
        Object value;
        in.swiggy.android.composer.feature.settings.ui.state.e eVar;
        in.swiggy.android.composer.feature.settings.ui.state.d dVarA;
        int i2 = this.f29875a;
        SettingsActivity settingsActivity = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i3 = SettingsActivity.G;
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.mvvm.viewmodels.settings.d dVar = settingsActivity.A;
                    kotlinx.coroutines.flow.e0 e0Var = dVar != null ? dVar.M : null;
                    if (e0Var == null) {
                        i0Var.j0(171466746);
                        i0Var.s(false);
                        h1VarD = null;
                    } else {
                        i0Var.j0(1806646503);
                        h1VarD = androidx.compose.runtime.t.d(e0Var, i0Var, 0);
                        i0Var.s(false);
                    }
                    in.swiggy.android.commons.utils.a aVar = settingsActivity.D;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a();
                    in.swiggy.android.mvvm.viewmodels.settings.d dVar2 = settingsActivity.A;
                    if (dVar2 == null) {
                        themeType = null;
                    } else {
                        if (dVar2.F == null) {
                            Intrinsics.l("differentialAppExperienceProvider");
                            throw null;
                        }
                        themeType = ThemeType.DEFAULT;
                    }
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, appTypeA, themeType, 17), androidx.compose.runtime.internal.g.d(200917090, new b(h1VarD, settingsActivity), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                String str = (String) obj2;
                int i4 = SettingsActivity.G;
                str.getClass();
                in.swiggy.android.mvvm.viewmodels.settings.d dVar3 = settingsActivity.A;
                if (zBooleanValue) {
                    if (dVar3 != null) {
                        dVar3.u4(str, zBooleanValue);
                    }
                } else if (dVar3 != null) {
                    kotlinx.coroutines.flow.q0 q0Var = dVar3.L;
                    do {
                        value = q0Var.getValue();
                        eVar = (in.swiggy.android.composer.feature.settings.ui.state.e) value;
                        in.swiggy.android.composer.feature.settings.ui.state.d dVar4 = eVar.b;
                        if (dVar4 != null) {
                            List list = dVar4.f38896c;
                            ArrayList<in.swiggy.android.composer.feature.settings.ui.state.a> arrayList = new ArrayList();
                            for (Object obj3 : list) {
                                if (((Set) dVar3.P.getF87262a()).contains(((in.swiggy.android.composer.feature.settings.ui.state.a) obj3).f38887c)) {
                                    arrayList.add(obj3);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
                            for (in.swiggy.android.composer.feature.settings.ui.state.a aVarA : arrayList) {
                                if (aVarA.f38887c.equals(str)) {
                                    aVarA = in.swiggy.android.composer.feature.settings.ui.state.a.a(aVarA, false, true, 7);
                                }
                                arrayList2.add(aVarA);
                            }
                            dVarA = in.swiggy.android.composer.feature.settings.ui.state.d.a(dVar4, arrayList2, null, 11);
                        } else {
                            dVarA = null;
                        }
                    } while (!q0Var.j(value, in.swiggy.android.composer.feature.settings.ui.state.e.a(eVar, dVarA, null, 5)));
                }
                return Unit.f87273a;
        }
    }
}
