package com.moengage.core.internal.notifier.appstate;

import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24477a;
    public final Set b;

    public a(t tVar) {
        tVar.getClass();
        this.f24477a = tVar;
        this.b = Collections.synchronizedSet(new LinkedHashSet());
    }

    public final void a(com.moengage.core.internal.notifier.action.a aVar) {
        g.a(this.f24477a.a(), 0, null, null, new com.moengage.campaigns.core.internal.observers.b(this, aVar, 1), 7);
        try {
            Set set = this.b;
            set.getClass();
            synchronized (set) {
                Set set2 = this.b;
                set2.getClass();
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    try {
                        ((b) it.next()).b(aVar);
                    } catch (Throwable th) {
                        g.a(this.f24477a.a(), 1, th, null, new com.moengage.core.internal.notifier.action.b(this, 3), 4);
                    }
                }
            }
        } catch (Throwable th2) {
            g.a(this.f24477a.a(), 1, th2, null, new com.moengage.core.internal.notifier.action.b(this, 4), 4);
        }
    }
}
