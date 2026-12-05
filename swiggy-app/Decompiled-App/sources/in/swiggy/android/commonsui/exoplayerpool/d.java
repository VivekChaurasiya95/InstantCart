package in.swiggy.android.commonsui.exoplayerpool;

import com.google.android.exoplayer2.r;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f32251a;
    public final LinkedList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedList f32252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f32253d;

    public d(e eVar) {
        eVar.getClass();
        this.f32251a = eVar;
        this.b = new LinkedList();
        this.f32252c = new LinkedList();
        this.f32253d = new LinkedHashMap();
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.c
    public final synchronized void a() {
        while (!this.b.isEmpty()) {
            try {
                b bVar = (b) this.b.poll();
                if (bVar != null) {
                    bVar.releasePlayer();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        while (!this.f32252c.isEmpty()) {
            b bVar2 = (b) this.f32252c.poll();
            if (bVar2 != null) {
                bVar2.releasePlayer();
            }
        }
        Collection collectionValues = this.f32253d.values();
        e eVar = this.f32251a;
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            eVar.c((r) it.next());
        }
        this.f32253d.clear();
        this.f32251a.a();
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.c
    public final void b() {
        Iterator it = this.f32253d.values().iterator();
        while (it.hasNext()) {
            ((r) it.next()).pause();
        }
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.c
    public final synchronized void c(b bVar) {
        bVar.getClass();
        this.b.remove(bVar);
        this.f32252c.remove(bVar);
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.c
    public final void d() {
        Iterator it = this.f32253d.values().iterator();
        while (it.hasNext()) {
            ((r) it.next()).d0();
        }
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.c
    public final synchronized void e(b bVar) {
        r rVarB;
        try {
            bVar.getClass();
            this.b.remove(bVar);
            this.f32252c.remove(bVar);
            r rVar = (r) this.f32253d.get(bVar);
            if (rVar != null) {
                this.f32251a.c(rVar);
            }
            this.f32253d.remove(bVar);
            if (this.b.size() < this.f32251a.f32254a && !this.f32252c.isEmpty() && (rVarB = this.f32251a.b()) != null) {
                b bVar2 = (b) this.f32252c.poll();
                this.b.add(bVar2);
                if (bVar2 != null) {
                    this.f32253d.put(bVar2, rVarB);
                }
                if (bVar2 != null) {
                    bVar2.onPlayerAvailable(rVarB);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.c
    public final synchronized void f(b bVar, ExoPlayerProvider$Priority exoPlayerProvider$Priority) {
        b bVar2;
        try {
            bVar.getClass();
            exoPlayerProvider$Priority.getClass();
            if (this.b.contains(bVar)) {
                return;
            }
            ExoPlayerProvider$Priority exoPlayerProvider$Priority2 = ExoPlayerProvider$Priority.Immediate;
            LinkedList linkedList = this.f32252c;
            if (exoPlayerProvider$Priority != exoPlayerProvider$Priority2) {
                if (linkedList.contains(bVar)) {
                    return;
                }
                if (this.b.size() >= this.f32251a.f32254a) {
                    this.f32252c.add(bVar);
                } else {
                    g(bVar);
                }
                return;
            }
            linkedList.remove(bVar);
            this.f32252c.addFirst(bVar);
            if (this.b.size() >= this.f32251a.f32254a && (bVar2 = (b) this.b.poll()) != null) {
                bVar2.releasePlayer();
            }
            boolean zContains = this.b.contains(bVar);
            LinkedList linkedList2 = this.f32252c;
            if (zContains) {
                linkedList2.remove(bVar);
            } else {
                linkedList2.remove(bVar);
                g(bVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void g(b bVar) {
        r rVarB = this.f32251a.b();
        if (rVarB == null) {
            this.f32252c.add(bVar);
            return;
        }
        this.b.add(bVar);
        this.f32253d.put(bVar, rVarB);
        bVar.onPlayerAvailable(rVarB);
    }
}
