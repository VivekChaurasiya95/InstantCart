package kotlin.collections;

import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends o {
    public final /* synthetic */ i b;

    public h(i iVar) {
        this.b = iVar;
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.b.containsKey(obj);
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.b.c();
    }

    @Override // kotlin.collections.o, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new androidx.compose.ui.graphics.vector.g0(this.b.a().iterator(), 1);
    }
}
