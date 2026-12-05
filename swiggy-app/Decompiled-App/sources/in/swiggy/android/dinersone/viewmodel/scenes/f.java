package in.swiggy.android.dinersone.viewmodel.scenes;

import android.text.TextUtils;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.UxVersion;
import in.swiggy.koordinates.compass.core.dataModels.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41616a;
    public final /* synthetic */ i b;

    public /* synthetic */ f(i iVar, int i2) {
        this.f41616a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        int i2 = this.f41616a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.koordinates.core.e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) iVar.f41623h).f85010f.getValue()).f84864a;
                if (eVar != null) {
                    in.swiggy.android.food.helpers.a aVar = iVar.L;
                    if (aVar == null) {
                        Intrinsics.l("pageSkeletonApiHelper");
                        throw null;
                    }
                    u1 u1Var = aVar.f50836a;
                    if (u1Var != null) {
                        p.c(u1Var);
                    }
                    in.swiggy.android.food.helpers.a aVar2 = iVar.L;
                    if (aVar2 == null) {
                        Intrinsics.l("pageSkeletonApiHelper");
                        throw null;
                    }
                    aVar2.a(((Number) iVar.a3.getF87262a()).intValue(), true, eVar, ViewModelKt.getViewModelScope(iVar));
                }
                iVar.p = true;
                return Unit.f87273a;
            case 1:
                in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) obj;
                eVar2.getClass();
                double d2 = eVar2.b;
                double d3 = eVar2.f85061a;
                if (d3 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    in.swiggy.koordinates.core.e eVar3 = iVar.k3;
                    if (eVar3 == null) {
                        iVar.k3 = eVar2;
                    } else {
                        double d4 = eVar3.f85061a;
                        double d5 = eVar3.b;
                        try {
                            double radians = Math.toRadians(d3 - d4);
                            double d6 = radians / 2.0d;
                            double radians2 = Math.toRadians(d2 - d5) / 2.0d;
                            double dCos = (Math.cos(Math.toRadians(d4)) * Math.cos(Math.toRadians(d3)) * Math.sin(radians2) * Math.sin(radians2)) + (Math.sin(d6) * Math.sin(d6));
                            z = (2.0d * Math.atan2(Math.sqrt(dCos), Math.sqrt(1.0d - dCos))) * 6371000.0d < 5.0d;
                        } catch (Exception e2) {
                            w.l("i", e2);
                        }
                        if (!iVar.q && !z) {
                            iVar.k3 = eVar2;
                            iVar.w.setValue(new l(eVar2));
                        }
                    }
                    iVar.C4();
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.discovery.pageskeleton.datamanager.e eVar4 = (in.swiggy.android.discovery.pageskeleton.datamanager.e) obj;
                if (eVar4 instanceof in.swiggy.android.discovery.pageskeleton.datamanager.c) {
                    iVar.k4();
                    UxVersion uxVersion = UxVersion.UX_VERSION_INVALID;
                    if (iVar.o) {
                        iVar.A4();
                    } else {
                        iVar.p = true;
                    }
                }
                iVar.t4(eVar4);
                return Unit.f87273a;
            default:
                in.swiggy.koordinates.core.c cVar = (in.swiggy.koordinates.core.c) obj;
                cVar.getClass();
                String str = cVar.f85048c;
                String str2 = cVar.f85049d;
                String str3 = cVar.f85052g;
                ObservableField observableField = iVar.J2;
                if (!TextUtils.isEmpty(str2)) {
                    observableField.f(in.swiggy.android.dodineoutwidgets.di.a.k(str2));
                } else if (!TextUtils.isEmpty(str3)) {
                    observableField.f(in.swiggy.android.dodineoutwidgets.di.a.k(str3));
                } else if (!TextUtils.isEmpty(str)) {
                    observableField.f(in.swiggy.android.dodineoutwidgets.di.a.k(str));
                }
                if (!iVar.q3) {
                    iVar.p = true;
                }
                return Unit.f87273a;
        }
    }
}
