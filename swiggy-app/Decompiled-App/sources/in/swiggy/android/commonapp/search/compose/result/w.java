package in.swiggy.android.commonapp.search.compose.result;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31719a;
    public final /* synthetic */ Ref$BooleanRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.h0 f31720c;

    public /* synthetic */ w(Ref$BooleanRef ref$BooleanRef, in.swiggy.android.widget.compose.kit.h0 h0Var, int i2) {
        this.f31719a = i2;
        this.b = ref$BooleanRef;
        this.f31720c = h0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f31719a;
        in.swiggy.android.widget.compose.kit.h0 h0Var = this.f31720c;
        Ref$BooleanRef ref$BooleanRef = this.b;
        switch (i2) {
            case 0:
                ref$BooleanRef.f87424a = true;
                h0Var.v.invoke();
                break;
            default:
                ref$BooleanRef.f87424a = true;
                h0Var.v.invoke();
                break;
        }
        return Unit.f87273a;
    }
}
