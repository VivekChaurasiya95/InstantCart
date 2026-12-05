package org.jose4j.lang;

import androidx.work.impl.model.p;
import java.util.Iterator;
import kotlin.collections.builders.ListBuilder;
import kotlinx.datetime.internal.format.c;
import kotlinx.datetime.internal.format.f;
import kotlinx.datetime.internal.format.h;
import kotlinx.datetime.internal.format.k;
import kotlinx.datetime.internal.format.m;
import kotlinx.datetime.internal.format.o;
import kotlinx.datetime.internal.format.r;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {
    public static final void a(ListBuilder listBuilder, k kVar) {
        if (kVar instanceof c) {
            listBuilder.add(((c) kVar).f88360a);
            return;
        }
        if (kVar instanceof f) {
            Iterator it = ((f) kVar).f88363a.iterator();
            while (it.hasNext()) {
                a(listBuilder, (m) it.next());
            }
            return;
        }
        if (kVar instanceof h) {
            return;
        }
        if (kVar instanceof r) {
            a(listBuilder, ((r) kVar).f88398a);
            return;
        }
        if (!(kVar instanceof kotlinx.datetime.internal.format.b)) {
            if (kVar instanceof o) {
                a(listBuilder, ((o) kVar).b);
                return;
            } else {
                p.j();
                return;
            }
        }
        kotlinx.datetime.internal.format.b bVar = (kotlinx.datetime.internal.format.b) kVar;
        a(listBuilder, bVar.f88359a);
        Iterator it2 = bVar.b.iterator();
        while (it2.hasNext()) {
            a(listBuilder, (k) it2.next());
        }
    }

    public static String b(Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(th);
        while (th.getCause() != null) {
            th = th.getCause();
            sb.append("; caused by: ");
            sb.append(th);
        }
        return sb.toString();
    }
}
