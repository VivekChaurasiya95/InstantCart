package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class u implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46502a;
    public final /* synthetic */ e0 b;

    public /* synthetic */ u(e0 e0Var, int i2) {
        this.f46502a = i2;
        this.b = e0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f46502a;
        boolean z = false;
        e0 e0Var = this.b;
        switch (i2) {
            case 0:
                u1 u1Var = e0Var.b3;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                e0Var.b3 = null;
                e0Var.Q2.postValue(in.swiggy.android.dodigitalmenu.model.k.f45982a);
                return Unit.f87273a;
            case 1:
                e0Var.X1 = false;
                e0Var.m2.f(false);
                e0Var.n4().p.f(false);
                e0Var.C4(e0Var.n2, e0Var.o2);
                return Unit.f87273a;
            case 2:
                if (((in.swiggy.android.repositories.saveablecontexts.f) e0Var.u4()).T()) {
                    z = true;
                } else {
                    e0Var.K4();
                }
                return Boolean.valueOf(z);
            case 3:
                return Boolean.valueOf(e0Var.A4());
            case 4:
                e0Var.J4();
                return Unit.f87273a;
            case 5:
                return new b0(e0Var);
            case 6:
                ObservableArrayList observableArrayList = e0Var.J;
                IFeatureFlags iFeatureFlags = e0Var.z;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                in.swiggy.android.repositories.interfaces.b bVar = e0Var.B;
                if (bVar == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                in.swiggy.android.commons.utils.contextservice.c cVar = e0Var.w;
                if (cVar == null) {
                    Intrinsics.l("mContextService");
                    throw null;
                }
                int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = e0Var.w;
                if (cVar2 == null) {
                    Intrinsics.l("mContextService");
                    throw null;
                }
                int iC = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.c();
                return new in.swiggy.android.listingkit.f((List) observableArrayList, bVar, iFeatureFlags, Integer.valueOf(iD), Integer.valueOf(iC), BusinessLine.DigitalMenu, (in.swiggy.android.commonsui.lifecycle.a) null, false, 384);
            case 7:
                return ((in.swiggy.android.listingkit.f) e0Var.k2.getF87262a()).f();
            default:
                HashMap map = ((in.swiggy.android.listingkit.widgets.c) e0Var.f46400j.get()).f55492d;
                dagger.a aVar = e0Var.f3;
                if (aVar == null) {
                    Intrinsics.l("searchViewProvider");
                    throw null;
                }
                map.putAll(((in.swiggy.android.feature.search.j0) aVar.get()).b());
                map.putAll((HashMap) in.swiggy.android.dodigitalmenu.mapper.f.f45957a.getF87262a());
                return map;
        }
    }
}
