package kotlinx.serialization.json.internal;

import com.bumptech.glide.load.engine.g0;
import com.newrelic.agent.android.util.SafeJsonPrimitive;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.serialization.json.b f88654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f88655d;

    public h(t tVar, kotlinx.serialization.json.b bVar) {
        super(tVar);
        this.f88654c = bVar;
    }

    @Override // com.bumptech.glide.load.engine.g0
    public final void a() {
        this.f15233a = true;
        this.f88655d++;
    }

    @Override // com.bumptech.glide.load.engine.g0
    public final void b() {
        this.f15233a = false;
        ((t) this.b).g("\n");
        int i2 = this.f88655d;
        for (int i3 = 0; i3 < i2; i3++) {
            h(this.f88654c.f88605a.f88626e);
        }
    }

    @Override // com.bumptech.glide.load.engine.g0
    public final void c() {
        if (this.f15233a) {
            this.f15233a = false;
        } else {
            b();
        }
    }

    @Override // com.bumptech.glide.load.engine.g0
    public final void l() {
        e(SafeJsonPrimitive.NULL_CHAR);
    }

    @Override // com.bumptech.glide.load.engine.g0
    public final void m() {
        this.f88655d--;
    }
}
