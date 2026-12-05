package androidx.room.driver;

import java.io.IOException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class b implements androidx.room.coroutines.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f11785a;

    public b(c cVar) {
        this.f11785a = cVar;
    }

    @Override // androidx.room.coroutines.b
    public final Object N0(boolean z, Function2 function2, ContinuationImpl continuationImpl) {
        androidx.sqlite.db.d dVar = (androidx.sqlite.db.d) this.f11785a.f11786a;
        dVar.getClass();
        return function2.invoke(new f(new a(dVar.I0())), continuationImpl);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        ((androidx.sqlite.db.d) this.f11785a.f11786a).close();
    }
}
