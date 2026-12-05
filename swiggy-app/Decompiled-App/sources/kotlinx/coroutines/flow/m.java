package kotlinx.coroutines.flow;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class m {
    public static final o a(g gVar, g gVar2, g gVar3, kotlin.jvm.functions.d dVar) {
        return new o(1, new g[]{gVar, gVar2, gVar3}, dVar);
    }

    public static final o b(g gVar, g gVar2, g gVar3, g gVar4, g gVar5, kotlin.jvm.functions.f fVar) {
        return new o(3, new g[]{gVar, gVar2, gVar3, gVar4, gVar5}, fVar);
    }

    public static final z c(g gVar, g gVar2, kotlin.jvm.functions.c cVar) {
        return new z(gVar, gVar2, cVar);
    }

    public static final g d(g gVar, long j2) {
        if (j2 >= 0) {
            return j2 == 0 ? gVar : new kotlinx.coroutines.flow.internal.o(new FlowKt__DelayKt$debounceInternal$1(new in.swiggy.android.widget.grid.open.item.v4.compose.o(j2, 15), gVar, null));
        }
        com.google.gson.internal.c.t("Debounce timeout should not be negative");
        return null;
    }
}
