package androidx.compose.runtime.snapshots;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6740a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f6741c;

    public /* synthetic */ k(Function1 function1, Function1 function2, int i2) {
        this.f6740a = i2;
        this.b = function1;
        this.f6741c = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f6740a;
        Function1 function1 = this.f6741c;
        Function1 function2 = this.b;
        switch (i2) {
            case 0:
                function2.invoke(obj);
                function1.invoke(obj);
                break;
            case 1:
                function2.invoke(obj);
                function1.invoke(obj);
                break;
            default:
                androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) obj;
                yVar.getClass();
                if (((Boolean) function2.invoke(yVar.f8540a.b)).booleanValue()) {
                    function1.invoke(yVar);
                }
                break;
        }
        return Unit.f87273a;
    }
}
