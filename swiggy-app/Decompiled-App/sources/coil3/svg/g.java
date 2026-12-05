package coil3.svg;

import android.graphics.Canvas;
import coil3.j;
import com.caverock.androidsvg.q;
import com.caverock.androidsvg.q1;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q1 f13866a;
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13868d;

    public g(q1 q1Var, q qVar, int i2, int i3) {
        this.f13866a = q1Var;
        this.b = qVar;
        this.f13867c = i2;
        this.f13868d = i3;
    }

    @Override // coil3.j
    public final long a() {
        return 2048L;
    }

    @Override // coil3.j
    public final boolean b() {
        return true;
    }

    @Override // coil3.j
    public final void c(Canvas canvas) {
        this.f13866a.f(canvas, this.b);
    }

    @Override // coil3.j
    public final int getHeight() {
        return this.f13868d;
    }

    @Override // coil3.j
    public final int getWidth() {
        return this.f13867c;
    }
}
