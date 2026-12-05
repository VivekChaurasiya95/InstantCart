package in.swiggy.android.widget.menu.filter.badge.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75190a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ a(int i2, Function1 function1) {
        this.f75190a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f75190a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(Boolean.FALSE);
                break;
            default:
                function1.invoke(in.swiggy.android.widget.entity.masthead.compose.kit.d.f71309a);
                break;
        }
        return Unit.f87273a;
    }
}
