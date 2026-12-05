package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73373a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f73374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f73375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f73376e;

    public /* synthetic */ d(h hVar, Function1 function1, q qVar, int i2, int i3) {
        this.f73373a = i3;
        this.b = hVar;
        this.f73374c = function1;
        this.f73375d = qVar;
        this.f73376e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f73373a;
        int i3 = this.f73376e;
        q qVar = this.f73375d;
        Function1 function1 = this.f73374c;
        h hVar = this.b;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                g.b(hVar, function1, qVar, mVar, j.t(i3 | 1));
                break;
            case 1:
                g.b(hVar, function1, qVar, mVar, j.t(i3 | 1));
                break;
            default:
                g.a(hVar, function1, qVar, mVar, j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
