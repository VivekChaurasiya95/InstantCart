package io.ktor.util.collections;

import in.swiggy.dls.componentkit.view.recycler.c;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.collections.p0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    private volatile /* synthetic */ Object current = p0.c();

    static {
        AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "current");
    }

    public final Object a(c cVar) {
        cVar.getClass();
        return ((Map) this.current).get(cVar);
    }
}
