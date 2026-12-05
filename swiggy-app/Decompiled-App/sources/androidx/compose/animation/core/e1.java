package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2513a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ e1(int i2, Function2 function2) {
        this.f2513a = i2;
        this.b = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f2513a;
        Function2 function2 = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) obj;
                function2.invoke(((w2) hVar.f2547e).getValue(), c.f2488i.b.invoke(hVar.f2548f));
                break;
            case 1:
                androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) obj;
                function2.invoke(qVar, Float.valueOf(Float.intBitsToFloat((int) (androidx.compose.ui.input.pointer.y.l(qVar, false) >> 32))));
                qVar.a();
                break;
            case 2:
                androidx.compose.foundation.lazy.w wVar = (androidx.compose.foundation.lazy.w) obj;
                function2.invoke(Integer.valueOf(wVar.f4285a), Integer.valueOf(wVar.b));
                break;
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                function2.invoke(bool, Boolean.TRUE);
                break;
            default:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                function2.invoke(bool2, Boolean.TRUE);
                break;
        }
        return Unit.f87273a;
    }
}
