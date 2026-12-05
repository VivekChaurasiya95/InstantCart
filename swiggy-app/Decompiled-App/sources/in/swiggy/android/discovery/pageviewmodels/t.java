package in.swiggy.android.discovery.pageviewmodels;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.mndutils.navigation.b1;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.UxVersion;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42277a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, int i2) {
        this.f42277a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x016b  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.koordinates.core.e eVar;
        int i2 = this.f42277a;
        boolean z = false;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                c0 c0Var = (c0) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (c0Var.M3 && !zBooleanValue && c0Var.d4) {
                    c0Var.k5();
                }
                return Unit.f87273a;
            case 1:
                ((c0) obj2).x3.f(((Integer) obj).intValue());
                return Unit.f87273a;
            case 2:
                c0 c0Var2 = (c0) obj2;
                if (c0Var2.k4) {
                    c0Var2.a5(ApiSource.Others);
                    in.swiggy.android.overlay.handler.b bVarU4 = c0Var2.u4();
                    String str = in.swiggy.android.overlay.handler.b.f61314k;
                    bVarU4.a(in.swiggy.android.overlay.data.f.f61264a, false);
                }
                in.swiggy.android.analytics.interfaces.a aVarP4 = c0Var2.p4();
                aVarP4.a(aVarP4.t(c0Var2.t, "timer-refresh", String.valueOf(c0Var2.k4), 9999));
                return Unit.f87273a;
            case 3:
                c0 c0Var3 = (c0) obj2;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                if (!bool.booleanValue()) {
                    c0Var3.A4().b(true);
                    c0Var3.r4().d(true);
                }
                return Unit.f87273a;
            case 4:
                c0 c0Var4 = (c0) obj2;
                in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) obj;
                eVar2.getClass();
                MutableLiveData mutableLiveData = c0Var4.y;
                if (c0Var4.d3 == null) {
                    c0Var4.S3();
                    in.swiggy.android.discovery.datamanager.c cVar = (in.swiggy.android.discovery.datamanager.c) c0Var4.v4();
                    if (!c0Var4.k4().b() && ((eVar = cVar.x) == null || cVar.f41794k.c(eVar2, eVar) > ((Number) cVar.H.getF87262a()).intValue())) {
                        z = true;
                    }
                    if (z) {
                        c0Var4.d3 = eVar2;
                        mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(eVar2));
                    } else {
                        c0Var4.T4(eVar2);
                    }
                } else if (c0Var4.k4().b()) {
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVarV4 = c0Var4.v4();
                    in.swiggy.koordinates.core.e eVar3 = c0Var4.d3;
                    in.swiggy.android.discovery.datamanager.c cVar2 = (in.swiggy.android.discovery.datamanager.c) bVarV4;
                    Boolean boolValueOf = eVar3 != null ? Boolean.valueOf(cVar2.f41794k.c(eVar2, eVar3) < ((double) ((Number) cVar2.H.getF87262a()).intValue())) : null;
                    if (boolValueOf != null ? boolValueOf.booleanValue() : false) {
                        c0Var4.S3();
                        c0Var4.e4().l(false);
                    } else {
                        c0Var4.d3 = eVar2;
                        c0Var4.V2.f(true);
                        mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(eVar2));
                        c0Var4.P3.f(true);
                    }
                } else {
                    c0Var4.d3 = eVar2;
                    c0Var4.V2.f(true);
                    mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(eVar2));
                    c0Var4.P3.f(true);
                }
                return Unit.f87273a;
            case 5:
                c0 c0Var5 = (c0) obj2;
                if (((in.swiggy.android.discovery.pageskeleton.datamanager.e) obj) instanceof in.swiggy.android.discovery.pageskeleton.datamanager.c) {
                    c0Var5.v4();
                    UxVersion uxVersion = UxVersion.UX_VERSION_INVALID;
                    in.swiggy.koordinates.core.e eVar4 = c0Var5.d3;
                    if (eVar4 != null) {
                        in.swiggy.android.discovery.datamanager.c cVar3 = (in.swiggy.android.discovery.datamanager.c) c0Var5.v4();
                        cVar3.u = !Intrinsics.e(cVar3.x, eVar4);
                        c0Var5.S3();
                        c0Var5.T4(eVar4);
                        c0Var5.D4();
                    }
                }
                return Unit.f87273a;
            case 6:
                c0 c0Var6 = (c0) obj2;
                int iIntValue = ((Integer) obj).intValue();
                c0Var6.u4();
                if (iIntValue == 0) {
                    in.swiggy.android.overlay.handler.b bVarU5 = c0Var6.u4();
                    c0Var6.u4();
                    bVarU5.a(new in.swiggy.android.overlay.data.e(0), true);
                }
                return Unit.f87273a;
            case 7:
                c0 c0Var7 = (c0) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    c0Var7.w.setValue(new in.swiggy.android.commons.utils.l(new r0(str2, null, null)));
                }
                return Unit.f87273a;
            case 8:
                ((c0) obj2).w4().f42293g = ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 9:
                ((in.swiggy.matchhours.utils.g) obj).getClass();
                IFeatureFlags iFeatureFlagsH4 = ((c0) obj2).h4();
                if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                    String value = iFeatureFlagsH4.getValue("android_ipl_2025_config");
                    try {
                        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                        if (value == null) {
                            value = "";
                        }
                        aVar.getClass();
                        in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar.b(value, in.swiggy.matchhours.utils.f.Companion.serializer());
                    } catch (Exception unused) {
                        in.swiggy.android.discovery.viewmodels.l.b = null;
                    }
                    break;
                }
                in.swiggy.matchhours.utils.f fVar = in.swiggy.android.discovery.viewmodels.l.b;
                return Boolean.valueOf(fVar != null ? fVar.f85311d : false);
            case 10:
                ((c0) obj2).w.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.g0(((Boolean) obj).booleanValue())));
                return Unit.f87273a;
            case 11:
                ((c0) obj2).Q2 = true;
                return Unit.f87273a;
            case 12:
                ((c0) obj2).w.setValue(new in.swiggy.android.commons.utils.l(new b1((in.swiggy.koordinates.addressDefaulting.models.i) obj)));
                return Unit.f87273a;
            case 13:
                ((c0) obj2).w.setValue(new in.swiggy.android.commons.utils.l(new b1((in.swiggy.koordinates.addressDefaulting.models.i) obj)));
                return Unit.f87273a;
            default:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                ((e) obj2).invoke(bool2);
                return Unit.f87273a;
        }
    }
}
