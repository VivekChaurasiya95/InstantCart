package in.swiggy.android.widget.menu.vertical.item.compose;

import in.swiggy.android.mxn.grid.viewmodels.itemcollection.d;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.menu.vertical.item.compose.kit.e;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f75846a;
    public final com.moengage.richnotification.internal.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f75847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f75848d;

    public c(e eVar, d dVar, com.moengage.richnotification.internal.b bVar) {
        this.f75846a = dVar;
        this.b = bVar;
        this.f75848d = i.d(i.a(eVar));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f75848d;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        bVar.getClass();
        in.swiggy.android.widget.menu.vertical.item.compose.kit.d dVar = bVar instanceof in.swiggy.android.widget.menu.vertical.item.compose.kit.d ? (in.swiggy.android.widget.menu.vertical.item.compose.kit.d) bVar : null;
        if (dVar != null) {
            this.f75846a.invoke(dVar);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        if (this.f75847c) {
            return;
        }
        this.f75847c = true;
        this.b.invoke();
    }
}
