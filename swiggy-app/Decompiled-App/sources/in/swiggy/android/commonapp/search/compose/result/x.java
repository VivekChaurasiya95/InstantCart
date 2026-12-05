package in.swiggy.android.commonapp.search.compose.result;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31721a;
    public final /* synthetic */ Ref$BooleanRef b;

    public /* synthetic */ x(Ref$BooleanRef ref$BooleanRef, int i2) {
        this.f31721a = i2;
        this.b = ref$BooleanRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f31721a;
        Ref$BooleanRef ref$BooleanRef = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(ref$BooleanRef.f87424a);
            case 1:
                ref$BooleanRef.f87424a = true;
                return Unit.f87273a;
            default:
                ref$BooleanRef.f87424a = true;
                return Unit.f87273a;
        }
    }
}
