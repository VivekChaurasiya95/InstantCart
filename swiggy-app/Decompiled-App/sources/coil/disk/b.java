package coil.disk;

import java.io.Closeable;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f13154a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f13155c;

    public b(d dVar, a aVar) {
        this.f13155c = dVar;
        this.f13154a = aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        d dVar = this.f13155c;
        synchronized (dVar) {
            a aVar = this.f13154a;
            int i2 = aVar.f13152h - 1;
            aVar.f13152h = i2;
            if (i2 == 0 && aVar.f13150f) {
                Regex regex = d.q;
                dVar.v(aVar);
            }
        }
    }
}
