package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class h implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23041a = 0;
    public final Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f23042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f23043d;

    public h(q qVar) {
        this.f23043d = qVar;
        Collection collection = qVar.b;
        this.f23042c = collection;
        this.b = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        q qVar = (q) this.f23043d;
        qVar.b();
        if (qVar.b == ((Collection) this.f23042c)) {
            return;
        }
        defpackage.e.h();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f23041a) {
            case 0:
                break;
            case 1:
                break;
            default:
                a();
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f23041a;
        Iterator it = this.b;
        switch (i2) {
            case 0:
                Map.Entry entry = (Map.Entry) it.next();
                this.f23042c = (Collection) entry.getValue();
                return ((i) this.f23043d).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) it.next();
                this.f23042c = entry2;
                return entry2.getKey();
            default:
                a();
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i2 = this.f23041a;
        Object obj = this.f23043d;
        Iterator it = this.b;
        switch (i2) {
            case 0:
                com.google.android.gms.dynamite.f.R(((Collection) this.f23042c) != null, "no calls to next() since the last call to remove()");
                it.remove();
                ((i) obj).f23049d.f22928e -= ((Collection) this.f23042c).size();
                ((Collection) this.f23042c).clear();
                this.f23042c = null;
                break;
            case 1:
                com.google.android.gms.dynamite.f.R(((Map.Entry) this.f23042c) != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) ((Map.Entry) this.f23042c).getValue();
                it.remove();
                ((j) obj).b.f22928e -= collection.size();
                collection.clear();
                this.f23042c = null;
                break;
            default:
                it.remove();
                q qVar = (q) obj;
                qVar.f23076e.f22928e--;
                qVar.c();
                break;
        }
    }

    public h(q qVar, ListIterator listIterator) {
        this.f23043d = qVar;
        this.f23042c = qVar.b;
        this.b = listIterator;
    }

    public h(j jVar, Iterator it) {
        this.f23043d = jVar;
        this.b = it;
    }

    public h(i iVar) {
        this.f23043d = iVar;
        this.b = iVar.f23048c.entrySet().iterator();
    }
}
