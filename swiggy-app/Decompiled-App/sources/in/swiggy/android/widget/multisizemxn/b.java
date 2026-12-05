package in.swiggy.android.widget.multisizemxn;

import in.swiggy.android.listingkit.interfaces.f;
import in.swiggy.android.tejas.feature.home.model.pageconfig.m;
import in.swiggy.android.widget.multisizemxn.item.g;
import in.swiggy.android.widget.multisizemxn.item.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75877a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f75877a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f75877a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                for (in.swiggy.android.widget.multisizemxn.view.b bVar : dVar.F0().f76002a) {
                    if (bVar instanceof f) {
                        ((f) bVar).a(zBooleanValue);
                    }
                }
                break;
            case 1:
                m mVar = (m) obj;
                mVar.getClass();
                dVar.K0(mVar);
                break;
            default:
                ((in.swiggy.android.listingkit.widgets.b) obj).getClass();
                if (!dVar.s.f57131c) {
                    for (in.swiggy.android.widget.multisizemxn.view.b bVar2 : dVar.F0().f76002a) {
                        if (bVar2 instanceof o) {
                            g gVar = (g) ((o) bVar2).Z.getF87262a();
                            gVar.f75933e.f57131c = true;
                            gVar.f75940l.removeCallbacksAndMessages(null);
                        }
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
