package androidx.compose.ui.input.key;

import androidx.compose.ui.node.y0;
import androidx.compose.ui.p;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/key/c;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/input/key/f;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class c extends y0 {
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f7477c;

    public c(Function1 function1, Function1 function2) {
        this.b = function1;
        this.f7477c = function2;
    }

    @Override // androidx.compose.ui.node.y0
    public final p a() {
        f fVar = new f();
        fVar.o = this.b;
        fVar.p = this.f7477c;
        return fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.b == cVar.b && this.f7477c == cVar.f7477c;
    }

    public final int hashCode() {
        Function1 function1 = this.b;
        int iHashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1 function2 = this.f7477c;
        return iHashCode + (function2 != null ? function2.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(p pVar) {
        f fVar = (f) pVar;
        fVar.o = this.b;
        fVar.p = this.f7477c;
    }
}
