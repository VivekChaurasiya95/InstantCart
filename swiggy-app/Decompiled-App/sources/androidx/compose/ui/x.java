package androidx.compose.ui;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.node.y0;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/x;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/y;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class x extends y0 {
    public final float b;

    public x(float f2) {
        this.b = f2;
    }

    @Override // androidx.compose.ui.node.y0
    public final p a() {
        y yVar = new y();
        yVar.o = this.b;
        return yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && Float.compare(this.b, ((x) obj).b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(p pVar) {
        ((y) pVar).o = this.b;
    }

    public final String toString() {
        return a1.k(new StringBuilder("ZIndexElement(zIndex="), this.b, ')');
    }
}
