package in.swiggy.android.widget.primary.filters.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76347a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.primary.filters.compose.kit.b f76348c;

    public /* synthetic */ j(Function1 function1, in.swiggy.android.widget.primary.filters.compose.kit.b bVar, int i2) {
        this.f76347a = i2;
        this.b = function1;
        this.f76348c = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f76347a;
        in.swiggy.android.widget.primary.filters.compose.kit.b bVar = this.f76348c;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(bVar.f76356a);
                break;
            default:
                function1.invoke(bVar.f76356a);
                break;
        }
        return Unit.f87273a;
    }
}
