package in.swiggy.android.widget.stacked.widget.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78533a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.stacked.widget.compose.kit.g f78534c;

    public /* synthetic */ o(Function1 function1, in.swiggy.android.widget.stacked.widget.compose.kit.g gVar, int i2) {
        this.f78533a = i2;
        this.b = function1;
        this.f78534c = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f78533a;
        in.swiggy.android.widget.stacked.widget.compose.kit.g gVar = this.f78534c;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(gVar.f78464a);
                break;
            case 1:
                function1.invoke(gVar.f78464a);
                break;
            default:
                function1.invoke(gVar.f78464a);
                break;
        }
        return Unit.f87273a;
    }
}
