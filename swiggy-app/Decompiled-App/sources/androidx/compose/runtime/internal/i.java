package androidx.compose.runtime.internal;

import androidx.compose.runtime.f2;
import androidx.compose.runtime.n0;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f6576a;
    public final androidx.compose.runtime.collection.c b = new androidx.compose.runtime.collection.c(new n0[16]);

    public i(Set set) {
        this.f6576a = set;
    }

    public final androidx.compose.runtime.collection.c a() {
        return this.b;
    }

    @Override // androidx.compose.runtime.f2
    public final void b() {
        androidx.compose.runtime.collection.c cVar = this.b;
        Object[] objArr = cVar.f6310a;
        int i2 = cVar.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f2 f2Var = ((n0) objArr[i3]).f6617a;
            this.f6576a.remove(f2Var);
            f2Var.b();
        }
    }

    @Override // androidx.compose.runtime.f2
    public final void f() {
    }

    @Override // androidx.compose.runtime.f2
    public final void g() {
    }
}
