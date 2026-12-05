package kotlinx.serialization.json.internal;

import com.bumptech.glide.load.engine.g0;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f88652c;

    public f(t tVar, boolean z) {
        super(tVar);
        this.f88652c = z;
    }

    @Override // com.bumptech.glide.load.engine.g0
    public final void j(String str) {
        str.getClass();
        if (this.f88652c) {
            super.j(str);
        } else {
            ((t) this.b).g(str);
        }
    }
}
