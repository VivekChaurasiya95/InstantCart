package in.swiggy.android.feature.fraudDetection;

import in.swiggy.android.composer.feature.appBlocking.data.ClonedAppScreenState;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48841a;
    public final /* synthetic */ ClonedAppDetectFragment b;

    public /* synthetic */ b(ClonedAppDetectFragment clonedAppDetectFragment, int i2) {
        this.f48841a = i2;
        this.b = clonedAppDetectFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f48841a;
        ClonedAppDetectFragment clonedAppDetectFragment = this.b;
        switch (i2) {
            case 0:
                ClonedAppScreenState clonedAppScreenState = (ClonedAppScreenState) obj;
                clonedAppScreenState.getClass();
                e eVar = (e) clonedAppDetectFragment.S.getF87262a();
                eVar.getClass();
                eVar.f48847d.setValue(clonedAppScreenState);
                return Unit.f87273a;
            default:
                List list = (List) obj;
                list.getClass();
                if (!list.isEmpty()) {
                    HashMap map = new HashMap();
                    map.put("suspicious_libs", list.toString());
                    dagger.a aVar = clonedAppDetectFragment.Q;
                    if (aVar == null) {
                        Intrinsics.l("newRelicPerformanceUtils");
                        throw null;
                    }
                    ((in.swiggy.android.analytics.newrelic.b) aVar.get()).a("found_suspicious_libs_event", map);
                }
                return Unit.f87273a;
        }
    }
}
