package in.swiggy.android.discovery.pageviewmodels;

import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42225a;
    public final /* synthetic */ k b;

    public /* synthetic */ i(k kVar, int i2) {
        this.f42225a = i2;
        this.b = kVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        String strB;
        switch (this.f42225a) {
            case 0:
                in.swiggy.android.tejas.feature.home.model.pageconfig.m mVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.m) obj;
                in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) this.b.M2.b;
                if (iVar != null) {
                    if (mVar == null || !mVar.b()) {
                        iVar.z(null);
                    } else {
                        in.swiggy.android.tejas.feature.home.model.pageconfig.l lVarA = mVar.a();
                        if (lVarA == null || (strB = lVarA.b()) == null) {
                            strB = "";
                        }
                        iVar.z(strB);
                        iVar.l(false);
                    }
                }
                break;
            case 1:
                k kVar = this.b;
                kVar.E4().d();
                kVar.i5();
                break;
            case 2:
                in.swiggy.koordinates.compass.core.dataModels.q qVar = (in.swiggy.koordinates.compass.core.dataModels.q) obj;
                qVar.getClass();
                boolean z = in.swiggy.android.mndutils.litemode.a.f57161h || (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) || (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.p);
                k kVar2 = this.b;
                if (z) {
                    kVar2.Z3();
                } else {
                    kVar2.i5();
                }
                break;
            case 3:
                if (!((Boolean) obj).booleanValue()) {
                    this.b.E4().d();
                    boolean zS = ((in.swiggy.android.discovery.datamanager.c) this.b.N4()).s("dineoutLiteEnabled");
                    k kVar3 = this.b;
                    if (!zS) {
                        in.swiggy.android.mndutils.litemode.a aVar = in.swiggy.android.mndutils.litemode.a.f57155a;
                        if (in.swiggy.android.mndutils.litemode.a.b || in.swiggy.android.mndutils.litemode.a.d() || in.swiggy.android.mndutils.litemode.a.f57156c) {
                            aVar.c();
                            kVar3.t4().g3.f(false);
                        }
                    } else {
                        kVar3.i5();
                    }
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                k kVar4 = this.b;
                in.swiggy.android.mndutils.litemode.a.f57161h = zBooleanValue;
                if (zBooleanValue) {
                    kVar4.Z3();
                } else {
                    kVar4.i5();
                }
                break;
        }
        return Unit.f87273a;
    }
}
