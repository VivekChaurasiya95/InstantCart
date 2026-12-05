package coil3.compose.internal;

import androidx.compose.ui.text.input.y;
import androidx.work.impl.model.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13501a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f13502c;

    public /* synthetic */ g(Function1 function1, Function1 function2, int i2) {
        this.f13501a = i2;
        this.b = function1;
        this.f13502c = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f13501a;
        Function1 function1 = this.f13502c;
        Function1 function2 = this.b;
        switch (i2) {
            case 0:
                coil3.compose.h hVar = (coil3.compose.h) obj;
                if (!(hVar instanceof coil3.compose.f)) {
                    if (hVar instanceof coil3.compose.g) {
                        if (function2 != null) {
                            function2.invoke(hVar);
                        }
                    } else if (hVar instanceof coil3.compose.e) {
                        if (function1 != null) {
                            function1.invoke(hVar);
                        }
                    } else if (!(hVar instanceof coil3.compose.d)) {
                        p.j();
                        return null;
                    }
                }
                return Unit.f87273a;
            case 1:
                y yVar = (y) obj;
                yVar.getClass();
                if (((Boolean) function2.invoke(yVar.f8540a.b)).booleanValue()) {
                    function1.invoke(yVar);
                }
                return Unit.f87273a;
            default:
                obj.getClass();
                if (function2 != null) {
                    function2.invoke(obj);
                }
                function1.invoke(obj);
                return Unit.f87273a;
        }
    }
}
