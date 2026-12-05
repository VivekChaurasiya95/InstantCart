package coil3.memory;

import androidx.camera.core.streamsharing.h;
import androidx.compose.animation.core.d2;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f13685a;
    public final coil.memory.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13686c = new Object();

    public d(h hVar, coil.memory.f fVar) {
        this.f13685a = hVar;
        this.b = fVar;
    }

    public final void a(long j2) {
        synchronized (this.f13686c) {
            d2 d2Var = (d2) this.f13685a.f1918c;
            d2Var.f2505a = j2;
            d2Var.m(j2);
        }
    }
}
