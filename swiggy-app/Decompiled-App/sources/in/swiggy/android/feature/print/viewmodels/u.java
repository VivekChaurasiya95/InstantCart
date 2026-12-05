package in.swiggy.android.feature.print.viewmodels;

import androidx.databinding.ObservableBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class u implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49842a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    public /* synthetic */ u(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f49842a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f49842a;
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i2) {
            case 0:
                v vVar = (v) aVar;
                int iIntValue = ((Integer) obj).intValue();
                r rVar = vVar.f49844e;
                rVar.f49835i = iIntValue;
                in.swiggy.android.feature.print.model.k kVar = rVar.f49831e.f49717d;
                if (kVar != null) {
                    rVar.V3((in.swiggy.android.feature.print.model.b) kVar.f49742a.get(iIntValue));
                }
                int i3 = 0;
                for (Object obj2 : vVar.f49846g) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    h hVar = (h) obj2;
                    boolean z = i3 == iIntValue;
                    ObservableBoolean observableBoolean = hVar.q;
                    if (observableBoolean.b != z) {
                        observableBoolean.f(z);
                    }
                    i3 = i4;
                }
                vVar.f49848i = iIntValue;
                return Unit.f87273a;
            default:
                z zVar = (z) aVar;
                if (((Boolean) obj).booleanValue()) {
                    zVar.Y3();
                }
                return Unit.f87273a;
        }
    }
}
