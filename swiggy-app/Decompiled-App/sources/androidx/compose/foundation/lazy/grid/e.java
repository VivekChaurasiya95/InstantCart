package androidx.compose.foundation.lazy.grid;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3794a;
    public final /* synthetic */ Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3795c;

    public /* synthetic */ e(int i2, int i3, Function2 function2) {
        this.f3794a = i3;
        this.b = function2;
        this.f3795c = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f3794a;
        int i3 = this.f3795c;
        Function2 function2 = this.b;
        switch (i2) {
            case 0:
                s sVar = (s) obj;
                int size = sVar.f3868a.size();
                int iD = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < size; i4++) {
                    iD = kotlin.comparisons.b.d(((Number) sVar.f3868a.get(i4)).intValue(), new int[0]);
                }
                if (iD != Integer.MIN_VALUE) {
                    function2.invoke(Integer.valueOf(i3), Integer.valueOf(iD));
                }
                break;
            default:
                ((coil.compose.f) obj).getClass();
                function2.invoke(Integer.valueOf(i3), null);
                break;
        }
        return Unit.f87273a;
    }
}
