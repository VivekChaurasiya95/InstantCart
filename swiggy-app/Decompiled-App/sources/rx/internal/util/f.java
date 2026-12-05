package rx.internal.util;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import rx.k;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f91064a;
    public volatile boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AbstractCollection f91065c;

    public f(k kVar) {
        this.f91064a = 0;
        LinkedList linkedList = new LinkedList();
        this.f91065c = linkedList;
        linkedList.add(kVar);
    }

    @Override // rx.k
    public final boolean a() {
        switch (this.f91064a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // rx.k
    public final void b() {
        ArrayList arrayList = null;
        switch (this.f91064a) {
            case 0:
                if (this.b) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (!this.b) {
                            this.b = true;
                            LinkedList linkedList = (LinkedList) this.f91065c;
                            this.f91065c = null;
                            if (linkedList != null) {
                                Iterator it = linkedList.iterator();
                                while (it.hasNext()) {
                                    try {
                                        ((k) it.next()).b();
                                    } catch (Throwable th) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(th);
                                    }
                                }
                                rx.exceptions.b.a(arrayList);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            default:
                if (this.b) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (!this.b) {
                            this.b = true;
                            HashSet hashSet = (HashSet) this.f91065c;
                            this.f91065c = null;
                            if (hashSet != null) {
                                Iterator it2 = hashSet.iterator();
                                while (it2.hasNext()) {
                                    try {
                                        ((k) it2.next()).b();
                                    } catch (Throwable th3) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(th3);
                                    }
                                }
                                rx.exceptions.b.a(arrayList);
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return;
        }
    }

    public final void c(k kVar) {
        switch (this.f91064a) {
            case 0:
                if (kVar.a()) {
                    return;
                }
                if (!this.b) {
                    synchronized (this) {
                        try {
                            if (!this.b) {
                                LinkedList linkedList = (LinkedList) this.f91065c;
                                if (linkedList == null) {
                                    linkedList = new LinkedList();
                                    this.f91065c = linkedList;
                                }
                                linkedList.add(kVar);
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                kVar.b();
                return;
            default:
                if (kVar.a()) {
                    return;
                }
                if (!this.b) {
                    synchronized (this) {
                        try {
                            if (!this.b) {
                                if (((HashSet) this.f91065c) == null) {
                                    this.f91065c = new HashSet(4);
                                }
                                ((HashSet) this.f91065c).add(kVar);
                                return;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                kVar.b();
                return;
        }
    }

    public void d(k kVar) {
        HashSet hashSet;
        if (this.b) {
            return;
        }
        synchronized (this) {
            if (!this.b && (hashSet = (HashSet) this.f91065c) != null) {
                boolean zRemove = hashSet.remove(kVar);
                if (zRemove) {
                    kVar.b();
                }
            }
        }
    }

    public /* synthetic */ f(int i2) {
        this.f91064a = i2;
    }
}
