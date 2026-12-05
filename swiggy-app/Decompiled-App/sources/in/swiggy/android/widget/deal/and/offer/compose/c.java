package in.swiggy.android.widget.deal.and.offer.compose;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.deal.and.offer.compose.kit.t;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70041a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f70042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f70043d;

    public /* synthetic */ c(y yVar, List list, g1 g1Var, int i2) {
        this.f70041a = i2;
        this.b = yVar;
        this.f70042c = list;
        this.f70043d = g1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f70041a;
        g1 g1Var = this.f70043d;
        List list = this.f70042c;
        y yVar = this.b;
        int iIntValue = ((Integer) obj).intValue();
        switch (i2) {
            case 0:
                ((s2) g1Var).j(iIntValue);
                yVar.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.k(((t) list.get(iIntValue)).f70155a));
                break;
            default:
                ((s2) g1Var).j(iIntValue);
                yVar.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.k(((t) list.get(iIntValue)).f70155a));
                break;
        }
        return Unit.f87273a;
    }
}
