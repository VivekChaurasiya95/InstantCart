package com.moengage.core.internal.notifier.action;

import com.moengage.core.internal.data.reports.l;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24476a;
    public final Set b;

    public c(t tVar) {
        tVar.getClass();
        this.f24476a = tVar;
        this.b = Collections.synchronizedSet(new LinkedHashSet());
    }

    public final void a(a aVar) {
        try {
            g.a(this.f24476a.a(), 0, null, null, new l(8, this, aVar), 7);
            Set set = this.b;
            set.getClass();
            synchronized (set) {
                try {
                    Set set2 = this.b;
                    set2.getClass();
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        try {
                            throw null;
                        } catch (Throwable th) {
                            g.a(this.f24476a.a(), 1, th, null, new b(this, 1), 4);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            g.a(this.f24476a.a(), 1, th3, null, new b(this, 1), 4);
        }
    }
}
