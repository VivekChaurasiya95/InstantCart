package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class x0 extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i.c f7444a;
    public long b = 9205357640488583168L;

    @Override // androidx.compose.ui.graphics.w
    public final void a(float f2, long j2, j jVar) {
        Paint paint = jVar.f7118a;
        i.c cVar = this.f7444a;
        if (cVar == null || !androidx.compose.ui.geometry.e.a(this.b, j2)) {
            if (androidx.compose.ui.geometry.e.e(j2)) {
                this.f7444a = null;
                this.b = 9205357640488583168L;
                cVar = null;
            } else {
                cVar = this.f7444a;
                if (cVar == null) {
                    cVar = new i.c(12, false);
                    this.f7444a = cVar;
                }
                cVar.b = b(j2);
                this.f7444a = cVar;
                this.b = j2;
            }
        }
        long jB = i0.b(paint.getColor());
        long j3 = a0.b;
        if (!a0.d(jB, j3)) {
            jVar.e(j3);
        }
        if (!Intrinsics.e(jVar.f7119c, cVar != null ? (Shader) cVar.b : null)) {
            jVar.i(cVar != null ? (Shader) cVar.b : null);
        }
        if (paint.getAlpha() / 255.0f == f2) {
            return;
        }
        jVar.c(f2);
    }

    public abstract Shader b(long j2);
}
