package in.swiggy.android.commonsui.exoplayerpool;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.google.android.exoplayer2.r;
import java.util.Stack;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32254a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f32255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Stack f32257e;

    public e(Context context, int i2, a aVar) {
        context.getClass();
        this.f32254a = i2;
        this.b = aVar;
        Context applicationContext = context.getApplicationContext();
        this.f32255c = applicationContext;
        applicationContext.registerComponentCallbacks(this);
        this.f32257e = new Stack();
    }

    public final void a() {
        while (true) {
            Stack stack = this.f32257e;
            if (stack.isEmpty()) {
                this.f32256d = 0;
                return;
            }
            ((r) stack.pop()).release();
        }
    }

    public final synchronized r b() {
        if (!this.f32257e.isEmpty()) {
            return (r) this.f32257e.pop();
        }
        int i2 = this.f32256d;
        if (i2 == this.f32254a) {
            return null;
        }
        this.f32256d = i2 + 1;
        a aVar = this.b;
        Context context = this.f32255c;
        context.getClass();
        f fVar = new f(aVar.a(context));
        fVar.b0();
        return fVar;
    }

    public final synchronized void c(r rVar) {
        rVar.getClass();
        if (this.f32257e.size() >= this.f32254a) {
            rVar.release();
            return;
        }
        if (!(rVar instanceof f)) {
            rVar.release();
            return;
        }
        if (((f) rVar).b) {
            return;
        }
        r rVar2 = ((f) rVar).f32258a;
        rVar2.stop();
        rVar2.g();
        rVar2.seekTo(0L);
        this.f32257e.push(rVar);
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        a();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        a();
    }
}
