package in.swiggy.android.widget.grid.compose.factory;

import in.swiggy.android.widget.compose.kit.q0;
import in.swiggy.android.widget.grid.compose.a1;
import in.swiggy.android.widget.grid.compose.i1;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.o0;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f71595a;

    public d(dagger.a aVar) {
        aVar.getClass();
        this.f71595a = aVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.q0
    public final Map b() {
        return o0.b(new Pair(i1.class, new a1(new GridRowRendererFactory$create$1(0, this.f71595a, dagger.a.class, "get", "get()Ljava/lang/Object;", 0))));
    }
}
