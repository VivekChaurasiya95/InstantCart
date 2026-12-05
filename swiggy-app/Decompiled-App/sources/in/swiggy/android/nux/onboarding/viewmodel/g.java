package in.swiggy.android.nux.onboarding.viewmodel;

import in.swiggy.android.commons.utils.l;
import in.swiggy.android.nux.onboarding.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60983a;
    public final /* synthetic */ j b;

    public /* synthetic */ g(j jVar, int i2) {
        this.f60983a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f60983a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    jVar.k4();
                } else if ((num != null && num.intValue() == -1) || ((num != null && num.intValue() == 2) || (num != null && num.intValue() == 3))) {
                    jVar.Z.postValue(new l(s.f60892a));
                }
                return Unit.f87273a;
            case 1:
                List list = (List) obj;
                list.getClass();
                if (!list.isEmpty()) {
                    HashMap map = new HashMap();
                    map.put("suspicious_libs", list.toString());
                    in.swiggy.android.analytics.newrelic.b bVar = jVar.s;
                    if (bVar == null) {
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    }
                    bVar.a("found_suspicious_libs_event", map);
                }
                return Unit.f87273a;
            case 2:
                String str = (String) obj;
                if (((in.swiggy.android.repositories.saveablecontexts.f) jVar.b4()).T() || !jVar.O.b(str)) {
                    jVar.J4(jVar.d4().getString(in.swiggy.android.nux_kit.c.something_went_wrong_try_again));
                } else {
                    str.getClass();
                    jVar.A4(str);
                    jVar.t4("Whatsapp");
                }
                return Unit.f87273a;
            default:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                ((in.swiggy.android.repositories.saveablecontexts.f) jVar.b4()).b0(arrayList);
                return Unit.f87273a;
        }
    }
}
