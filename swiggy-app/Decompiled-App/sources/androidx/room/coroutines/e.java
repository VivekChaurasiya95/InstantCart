package androidx.room.coroutines;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements androidx.sqlite.a, kotlinx.coroutines.sync.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.sqlite.a f11756a;
    public final kotlinx.coroutines.sync.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CoroutineContext f11757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f11758d;

    public e(androidx.sqlite.a aVar) {
        kotlinx.coroutines.sync.c cVarA = kotlinx.coroutines.sync.d.a();
        aVar.getClass();
        this.f11756a = aVar;
        this.b = cVarA;
    }

    @Override // kotlinx.coroutines.sync.a
    public final Object a(kotlin.coroutines.d dVar) {
        return this.b.a(dVar);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        this.f11756a.close();
    }

    @Override // kotlinx.coroutines.sync.a
    public final boolean d() {
        return this.b.d();
    }

    @Override // kotlinx.coroutines.sync.a
    public final void e(Object obj) {
        this.b.e(null);
    }

    public final void k(StringBuilder sb) {
        Iterable iterableC;
        if (this.f11757c == null && this.f11758d == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
            return;
        }
        sb.append("\t\tStatus: Acquired connection");
        sb.append('\n');
        CoroutineContext coroutineContext = this.f11757c;
        if (coroutineContext != null) {
            sb.append("\t\tCoroutine: " + coroutineContext);
            sb.append('\n');
        }
        Throwable th = this.f11758d;
        if (th != null) {
            sb.append("\t\tAcquired:");
            sb.append('\n');
            String strB = kotlin.e.b(th);
            strB.getClass();
            kotlin.text.k kVar = new kotlin.text.k(strB);
            if (kVar.hasNext()) {
                Object next = kVar.next();
                if (kVar.hasNext()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(next);
                    while (kVar.hasNext()) {
                        arrayList.add(kVar.next());
                    }
                    iterableC = arrayList;
                } else {
                    iterableC = z.c(next);
                }
            } else {
                iterableC = EmptyList.f87280a;
            }
            Iterator it = CollectionsKt.P(iterableC, 1).iterator();
            while (it.hasNext()) {
                sb.append("\t\t" + ((String) it.next()));
                sb.append('\n');
            }
        }
    }

    public final String toString() {
        return this.f11756a.toString();
    }

    @Override // androidx.sqlite.a
    public final androidx.sqlite.c u1(String str) {
        str.getClass();
        return this.f11756a.u1(str);
    }
}
