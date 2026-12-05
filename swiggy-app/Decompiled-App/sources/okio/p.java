package okio;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class p extends o {

    @NotNull
    private final o delegate;

    public p(o oVar) {
        oVar.getClass();
        this.delegate = oVar;
    }

    @Override // okio.o
    @NotNull
    public n0 appendingSink(@NotNull e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        return this.delegate.appendingSink(onPathParameter(e0Var, "appendingSink", "file"), z);
    }

    @Override // okio.o
    public void atomicMove(@NotNull e0 e0Var, @NotNull e0 e0Var2) throws IOException {
        e0Var.getClass();
        e0Var2.getClass();
        this.delegate.atomicMove(onPathParameter(e0Var, "atomicMove", "source"), onPathParameter(e0Var2, "atomicMove", "target"));
    }

    @Override // okio.o, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @Override // okio.o
    public void createDirectory(@NotNull e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        this.delegate.createDirectory(onPathParameter(e0Var, "createDirectory", "dir"), z);
    }

    @Override // okio.o
    public void delete(@NotNull e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        this.delegate.delete(onPathParameter(e0Var, "delete", "path"), z);
    }

    @Override // okio.o
    @NotNull
    public List<e0> list(@NotNull e0 e0Var) throws IOException {
        e0Var.getClass();
        List list = this.delegate.list(onPathParameter(e0Var, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(onPathResult((e0) it.next(), "list"));
        }
        kotlin.collections.e0.s(arrayList);
        return arrayList;
    }

    @Override // okio.o
    public l metadataOrNull(@NotNull e0 e0Var) throws IOException {
        e0Var.getClass();
        l lVarMetadataOrNull = this.delegate.metadataOrNull(onPathParameter(e0Var, "metadataOrNull", "path"));
        if (lVarMetadataOrNull == null) {
            return null;
        }
        e0 e0Var2 = lVarMetadataOrNull.f88884c;
        if (e0Var2 == null) {
            return lVarMetadataOrNull;
        }
        e0 e0VarOnPathResult = onPathResult(e0Var2, "metadataOrNull");
        boolean z = lVarMetadataOrNull.f88883a;
        boolean z2 = lVarMetadataOrNull.b;
        Long l2 = lVarMetadataOrNull.f88885d;
        Long l3 = lVarMetadataOrNull.f88886e;
        Long l4 = lVarMetadataOrNull.f88887f;
        Long l5 = lVarMetadataOrNull.f88888g;
        Map map = lVarMetadataOrNull.f88889h;
        map.getClass();
        return new l(z, z2, e0VarOnPathResult, l2, l3, l4, l5, map);
    }

    @NotNull
    public e0 onPathParameter(@NotNull e0 e0Var, @NotNull String str, @NotNull String str2) {
        e0Var.getClass();
        str.getClass();
        str2.getClass();
        return e0Var;
    }

    @NotNull
    public e0 onPathResult(@NotNull e0 e0Var, @NotNull String str) {
        e0Var.getClass();
        str.getClass();
        return e0Var;
    }

    @Override // okio.o
    @NotNull
    public k openReadOnly(@NotNull e0 e0Var) throws IOException {
        e0Var.getClass();
        return this.delegate.openReadOnly(onPathParameter(e0Var, "openReadOnly", "file"));
    }

    @Override // okio.o
    @NotNull
    public k openReadWrite(@NotNull e0 e0Var, boolean z, boolean z2) throws IOException {
        e0Var.getClass();
        return this.delegate.openReadWrite(onPathParameter(e0Var, "openReadWrite", "file"), z, z2);
    }

    @Override // okio.o
    public n0 sink(e0 e0Var, boolean z) {
        e0Var.getClass();
        return this.delegate.sink(onPathParameter(e0Var, "sink", "file"), z);
    }

    @Override // okio.o
    @NotNull
    public p0 source(@NotNull e0 e0Var) throws IOException {
        e0Var.getClass();
        return this.delegate.source(onPathParameter(e0Var, "source", "file"));
    }

    @NotNull
    public String toString() {
        return kotlin.jvm.internal.q.a(getClass()).f() + '(' + this.delegate + ')';
    }
}
