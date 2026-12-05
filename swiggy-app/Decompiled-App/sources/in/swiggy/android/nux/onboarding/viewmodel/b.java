package in.swiggy.android.nux.onboarding.viewmodel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60969a;
    public final /* synthetic */ f b;

    public /* synthetic */ b(f fVar, int i2) {
        this.f60969a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f60969a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                List list = (List) obj;
                list.getClass();
                if (!list.isEmpty()) {
                    HashMap map = new HashMap();
                    map.put("suspicious_libs", list.toString());
                    dagger.a aVar = fVar.p;
                    if (aVar == null) {
                        Intrinsics.l("newRelicPerformanceUtils");
                        throw null;
                    }
                    ((in.swiggy.android.analytics.newrelic.b) aVar.get()).a("found_suspicious_libs_event", map);
                }
                return Unit.f87273a;
            default:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                in.swiggy.android.repositories.interfaces.a aVar2 = fVar.f60981l;
                if (aVar2 != null) {
                    ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).b0(arrayList);
                    return Unit.f87273a;
                }
                Intrinsics.l("mUser");
                throw null;
        }
    }
}
