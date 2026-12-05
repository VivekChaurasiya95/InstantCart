package androidx.compose.ui.draw;

import androidx.appcompat.app.w;
import androidx.compose.ui.node.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class d implements androidx.compose.ui.unit.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f6924a = l.f6925a;
    public w b;

    public final w a(final Function1 function1) {
        return b(new Function1<h0, Unit>() { // from class: androidx.compose.ui.draw.CacheDrawScope$onDrawBehind$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                h0 h0Var = (h0) obj;
                function1.invoke(h0Var);
                h0Var.a();
                return Unit.f87273a;
            }
        });
    }

    public final w b(Function1 function1) {
        w wVar = new w();
        wVar.f330a = function1;
        this.b = wVar;
        return wVar;
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.f6924a.getDensity().l0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.f6924a.getDensity().s0();
    }
}
