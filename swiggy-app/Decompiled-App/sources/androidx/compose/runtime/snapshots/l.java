package androidx.compose.runtime.snapshots;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6747a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ l(int i2, Function1 function1) {
        this.f6747a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f6747a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) function1.invoke((j) obj);
                synchronized (m.f6749c) {
                    m.f6750d = m.f6750d.f(fVar.g());
                }
                return fVar;
            case 1:
                androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) obj;
                yVar.getClass();
                function1.invoke(yVar);
                return Unit.f87273a;
            default:
                androidx.compose.ui.text.input.y yVar2 = (androidx.compose.ui.text.input.y) obj;
                yVar2.getClass();
                function1.invoke(yVar2);
                return Unit.f87273a;
        }
    }
}
