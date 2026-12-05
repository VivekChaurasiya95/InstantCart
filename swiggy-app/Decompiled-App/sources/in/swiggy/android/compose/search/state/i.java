package in.swiggy.android.compose.search.state;

import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.f1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37512a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f37513c;

    public /* synthetic */ i(l lVar, Function0 function0, int i2) {
        this.f37512a = i2;
        this.b = lVar;
        this.f37513c = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f37512a;
        Function0 function0 = this.f37513c;
        l lVar = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(!lVar.x && ((Boolean) function0.invoke()).booleanValue());
            default:
                if (Intrinsics.e(((f1) lVar.Z.getValue()).b, c1.f36085a)) {
                    function0.invoke();
                }
                return Unit.f87273a;
        }
    }
}
