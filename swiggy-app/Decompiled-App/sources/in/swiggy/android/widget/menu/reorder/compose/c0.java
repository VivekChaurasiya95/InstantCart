package in.swiggy.android.widget.menu.reorder.compose;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 extends in.swiggy.android.widget.compose.kit.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.menu.reorder.compose.factory.a f75730a;
    public final in.swiggy.android.widget.menu.reorder.compose.factory.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.c f75731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f75732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f75733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f75734f;

    public c0(a0 a0Var, in.swiggy.android.widget.menu.reorder.compose.factory.a aVar, in.swiggy.android.widget.menu.reorder.compose.factory.a aVar2) {
        in.swiggy.android.mediabucketizer.video.a aVar3 = new in.swiggy.android.mediabucketizer.video.a(4);
        this.f75730a = aVar;
        this.b = aVar2;
        this.f75731c = aVar3;
        this.f75732d = new LinkedHashSet();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(a0Var);
        this.f75733e = q0VarA;
        this.f75734f = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f75734f;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) throws JSONException {
        bVar.getClass();
        i iVar = bVar instanceof i ? (i) bVar : null;
        if (iVar == null) {
            return;
        }
        if (!(iVar instanceof g)) {
            this.f75730a.invoke(iVar);
            return;
        }
        String str = ((g) iVar).f75773a;
        if (this.f75732d.add(str)) {
            this.b.invoke(str);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        List list;
        j jVar;
        Object value = this.f75733e.getValue();
        a0 a0Var = value instanceof a0 ? (a0) value : null;
        if (a0Var == null || (list = a0Var.f75716f) == null || (jVar = (j) CollectionsKt.firstOrNull(list)) == null) {
            return;
        }
        String str = jVar.f75775a;
        if (this.f75732d.add(str)) {
            this.b.invoke(str);
        }
    }
}
