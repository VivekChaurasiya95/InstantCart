package in.swiggy.android.dosplitbill.presentation.ui.components;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.widget.restaurant.card.compose.y0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47322a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f47323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f47324d;

    public /* synthetic */ d(List list, Function1 function1, q qVar, int i2, int i3) {
        this.f47322a = i3;
        this.b = list;
        this.f47323c = function1;
        this.f47324d = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f47322a;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                c.d(this.b, this.f47323c, this.f47324d, mVar, j.t(1));
                break;
            default:
                y0.g(this.b, this.f47323c, this.f47324d, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
