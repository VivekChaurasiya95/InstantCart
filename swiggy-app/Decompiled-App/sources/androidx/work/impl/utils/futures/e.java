package androidx.work.impl.utils.futures;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends com.facebook.appevents.c {
    @Override // com.facebook.appevents.c
    public final void N(f fVar, f fVar2) {
        fVar.b = fVar2;
    }

    @Override // com.facebook.appevents.c
    public final void O(f fVar, Thread thread) {
        fVar.f12748a = thread;
    }

    @Override // com.facebook.appevents.c
    public final boolean g(g gVar, c cVar, c cVar2) {
        synchronized (gVar) {
            try {
                if (gVar.b != cVar) {
                    return false;
                }
                gVar.b = cVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.facebook.appevents.c
    public final boolean h(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f12753a != obj) {
                    return false;
                }
                gVar.f12753a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.facebook.appevents.c
    public final boolean i(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f12754c != fVar) {
                    return false;
                }
                gVar.f12754c = fVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
