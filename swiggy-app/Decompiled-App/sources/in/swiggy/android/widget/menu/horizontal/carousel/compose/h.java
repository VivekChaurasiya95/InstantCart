package in.swiggy.android.widget.menu.horizontal.carousel.compose;

import in.swiggy.android.referral.y;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.grid.dish.first.compose.factory.j;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f75683a;
    public final y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f75684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f75685d;

    public h(in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.c cVar, j jVar, y yVar) {
        this.f75683a = jVar;
        this.b = yVar;
        this.f75685d = i.d(i.a(cVar));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f75685d;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.a aVar = bVar instanceof in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.a ? (in.swiggy.android.widget.menu.horizontal.carousel.compose.kit.a) bVar : null;
        if (aVar != null) {
            this.f75683a.invoke(aVar);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        if (this.f75684c) {
            return;
        }
        this.f75684c = true;
        this.b.invoke();
    }
}
