package okio;

import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class o implements Closeable {

    @NotNull
    public static final n Companion = new n();

    @NotNull
    public static final o RESOURCES;

    @NotNull
    public static final o SYSTEM;

    @NotNull
    public static final e0 SYSTEM_TEMPORARY_DIRECTORY;

    static {
        o zVar;
        try {
            Class.forName("java.nio.file.Files");
            zVar = new a0();
        } catch (ClassNotFoundException unused) {
            zVar = new z();
        }
        SYSTEM = zVar;
        String str = e0.b;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        SYSTEM_TEMPORARY_DIRECTORY = in.swiggy.dls.componentkit.view.recycler.c.f(property, false);
        ClassLoader classLoader = okio.internal.g.class.getClassLoader();
        classLoader.getClass();
        RESOURCES = new okio.internal.g(classLoader);
    }

    public static /* synthetic */ void createDirectory$default(o oVar, e0 e0Var, boolean z, int i2, Object obj) throws IOException {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: createDirectory");
            return;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        oVar.createDirectory(e0Var, z);
    }

    @NotNull
    public final n0 appendingSink(@NotNull e0 e0Var) throws IOException {
        e0Var.getClass();
        return appendingSink(e0Var, false);
    }

    public abstract n0 appendingSink(e0 e0Var, boolean z);

    public abstract void atomicMove(e0 e0Var, e0 e0Var2);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final void createDirectories(@NotNull e0 e0Var, boolean z) throws IOException {
        e0Var.getClass();
        e0Var.getClass();
        kotlin.collections.r rVar = new kotlin.collections.r();
        for (e0 e0VarC = e0Var; e0VarC != null && !exists(e0VarC); e0VarC = e0VarC.c()) {
            rVar.addFirst(e0VarC);
        }
        if (z && rVar.isEmpty()) {
            m.v(e0Var, " already exists.");
            return;
        }
        Iterator<E> it = rVar.iterator();
        while (it.hasNext()) {
            createDirectory$default(this, (e0) it.next(), false, 2, null);
        }
    }

    public abstract void createDirectory(e0 e0Var, boolean z);

    public final void delete(@NotNull e0 e0Var) throws IOException {
        e0Var.getClass();
        delete(e0Var, false);
    }

    public abstract void delete(e0 e0Var, boolean z);

    public final boolean exists(@NotNull e0 e0Var) throws IOException {
        e0Var.getClass();
        e0Var.getClass();
        return metadataOrNull(e0Var) != null;
    }

    public abstract List list(e0 e0Var);

    @NotNull
    public final l metadata(@NotNull e0 e0Var) throws IOException {
        e0Var.getClass();
        e0Var.getClass();
        l lVarMetadataOrNull = metadataOrNull(e0Var);
        if (lVarMetadataOrNull != null) {
            return lVarMetadataOrNull;
        }
        m.w(e0Var, "no such file: ");
        return null;
    }

    public abstract l metadataOrNull(e0 e0Var);

    public abstract k openReadOnly(e0 e0Var);

    @NotNull
    public final k openReadWrite(@NotNull e0 e0Var) throws IOException {
        e0Var.getClass();
        return openReadWrite(e0Var, false, false);
    }

    public abstract k openReadWrite(e0 e0Var, boolean z, boolean z2);

    @NotNull
    public final n0 sink(@NotNull e0 e0Var) throws IOException {
        e0Var.getClass();
        return sink(e0Var, false);
    }

    public abstract n0 sink(e0 e0Var, boolean z);

    public abstract p0 source(e0 e0Var);

    public final void createDirectories(@NotNull e0 e0Var) throws IOException {
        e0Var.getClass();
        createDirectories(e0Var, false);
    }
}
