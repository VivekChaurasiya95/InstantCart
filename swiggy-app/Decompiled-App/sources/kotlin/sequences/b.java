package kotlin.sequences;

import androidx.compose.foundation.text.v0;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends kotlin.collections.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterator f87506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f87507d;

    public b(Iterator it, v0 v0Var) {
        it.getClass();
        this.f87506c = it;
        this.f87507d = new HashSet();
    }

    @Override // kotlin.collections.b
    public final void a() {
        Object next;
        do {
            Iterator it = this.f87506c;
            if (!it.hasNext()) {
                this.f87294a = 2;
                return;
            }
            next = it.next();
        } while (!this.f87507d.add(next));
        this.b = next;
        this.f87294a = 1;
    }
}
