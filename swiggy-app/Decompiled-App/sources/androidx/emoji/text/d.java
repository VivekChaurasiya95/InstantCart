package androidx.emoji.text;

import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.v;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f10527g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile d f10528h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f10529a;
    public final androidx.collection.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f10531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f10532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f10533f;

    public d(j jVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f10529a = reentrantReadWriteLock;
        this.f10530c = 3;
        this.f10533f = jVar.b;
        i iVar = jVar.f10553a;
        this.f10531d = new Handler(Looper.getMainLooper());
        androidx.collection.h hVar = new androidx.collection.h(0);
        this.b = hVar;
        androidx.collection.h hVar2 = jVar.f10554c;
        if (hVar2 != null && !hVar2.isEmpty()) {
            hVar.addAll(jVar.f10554c);
        }
        a aVar = new a(this);
        this.f10532e = aVar;
        reentrantReadWriteLock.writeLock().lock();
        try {
            this.f10530c = 0;
            reentrantReadWriteLock.writeLock().unlock();
            if (b() == 0) {
                try {
                    iVar.b(new v(aVar, 9));
                } catch (Throwable th) {
                    c(th);
                }
            }
        } catch (Throwable th2) {
            reentrantReadWriteLock.writeLock().unlock();
            throw th2;
        }
    }

    public static d a() {
        d dVar;
        synchronized (f10527g) {
            in.swiggy.android.feature.logout.a.o(f10528h != null, "EmojiCompat is not initialized. Please call EmojiCompat.init() first");
            dVar = f10528h;
        }
        return dVar;
    }

    public final int b() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f10529a;
        reentrantReadWriteLock.readLock().lock();
        try {
            return this.f10530c;
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    public final void c(Throwable th) {
        androidx.collection.h hVar = this.b;
        ArrayList arrayList = new ArrayList();
        ReentrantReadWriteLock reentrantReadWriteLock = this.f10529a;
        reentrantReadWriteLock.writeLock().lock();
        try {
            this.f10530c = 2;
            arrayList.addAll(hVar);
            hVar.clear();
            reentrantReadWriteLock.writeLock().unlock();
            this.f10531d.post(new c(arrayList, this.f10530c, th));
        } catch (Throwable th2) {
            reentrantReadWriteLock.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0158 A[Catch: all -> 0x00b9, TryCatch #0 {all -> 0x00b9, blocks: (B:50:0x00af, B:52:0x00b5, B:55:0x00bc, B:59:0x00cf, B:62:0x00d7, B:67:0x00ef, B:75:0x00fe, B:78:0x010a, B:79:0x010f, B:80:0x0125, B:82:0x012c, B:83:0x0131, B:85:0x013c, B:87:0x0142, B:91:0x014c, B:94:0x0158, B:95:0x015e), top: B:113:0x00af }] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:65:0x00eb
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final java.lang.CharSequence d(int r17, java.lang.CharSequence r18) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji.text.d.d(int, java.lang.CharSequence):java.lang.CharSequence");
    }
}
