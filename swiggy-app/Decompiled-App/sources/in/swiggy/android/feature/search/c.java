package in.swiggy.android.feature.search;

import in.swiggy.android.discovery.usecases.u1;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50182a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f50182a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50182a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                final f fVar = (f) obj;
                return new u1(new kotlin.jvm.functions.d() { // from class: in.swiggy.android.feature.search.b
                    @Override // kotlin.jvm.functions.d
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        HashMap map = (HashMap) obj2;
                        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.e) obj4;
                        map.getClass();
                        ((in.swiggy.android.tejas.feature.home.model.primaryfilter.a) obj3).getClass();
                        eVar.getClass();
                        f fVar2 = fVar;
                        in.swiggy.android.widget.primaryfilters.b bVar = (in.swiggy.android.widget.primaryfilters.b) fVar2.f50254i.b;
                        if (bVar == null) {
                            return Unit.f87273a;
                        }
                        fVar2.f50250e.invoke(Boolean.valueOf(!map.isEmpty()), eVar, bVar);
                        return Unit.f87273a;
                    }
                });
            default:
                return new l((m) obj);
        }
    }
}
