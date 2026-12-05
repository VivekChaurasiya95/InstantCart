package in.swiggy.android.widget.menu.category.footer.compose;

import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.widget.compose.kit.b;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.menu.category.footer.compose.kit.c;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1 f74887a;
    public final e0 b;

    public a(c cVar, g1 g1Var) {
        this.f74887a = g1Var;
        this.b = i.d(i.a(cVar));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(b bVar) throws Throwable {
        bVar.getClass();
        if (bVar.equals(in.swiggy.android.widget.menu.category.footer.compose.kit.b.f74898a)) {
            this.f74887a.invoke();
        }
    }
}
