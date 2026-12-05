package in.swiggy.android.pagination;

import in.swiggy.android.mvvm.services.k;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61604a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f61604a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f61604a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                return new in.swiggy.android.pagination.viewmodels.g(new c(dVar, 2));
            case 1:
                k kVar = dVar.f61609f;
                if (kVar != null) {
                    return new in.swiggy.android.pagination.viewmodels.f(kVar, dVar.b);
                }
                Intrinsics.l("resourcesService");
                throw null;
            default:
                Function0 function0 = dVar.f61608e;
                ArrayList arrayList = dVar.f61605a;
                if (function0 != null && !((Boolean) function0.invoke()).booleanValue()) {
                    return Unit.f87273a;
                }
                arrayList.remove((in.swiggy.android.pagination.viewmodels.g) dVar.p.getF87262a());
                arrayList.add((in.swiggy.android.pagination.viewmodels.f) dVar.q.getF87262a());
                dVar.f61607d.invoke();
                return Unit.f87273a;
        }
    }
}
