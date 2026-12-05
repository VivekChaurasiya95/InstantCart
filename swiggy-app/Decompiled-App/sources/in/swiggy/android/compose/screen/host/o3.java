package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o3 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35322a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f35323c;

    public /* synthetic */ o3(Function1 function1, androidx.compose.runtime.h1 h1Var, int i2) {
        this.f35322a = i2;
        this.b = function1;
        this.f35323c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f35322a;
        androidx.compose.runtime.h1 h1Var = this.f35323c;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                List list = (List) obj;
                list.getClass();
                h1Var.setValue(list);
                if (list.isEmpty()) {
                    function1.invoke(0);
                }
                break;
            default:
                androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) obj;
                yVar.getClass();
                h1Var.setValue(yVar);
                function1.invoke(yVar.f8540a.b);
                break;
        }
        return Unit.f87273a;
    }
}
