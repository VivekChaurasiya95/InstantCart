package androidx.compose.animation.core;

import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class h2 implements a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2562a;

    public h2(int i2) {
        this.f2562a = i2;
    }

    @Override // androidx.compose.animation.core.a2
    public final int c() {
        return this.f2562a;
    }

    @Override // androidx.compose.animation.core.a2
    public final int e() {
        return 0;
    }

    @Override // androidx.compose.animation.core.y1
    public final o f(long j2, o oVar, o oVar2, o oVar3) {
        return oVar3;
    }

    @Override // androidx.compose.animation.core.y1
    public final o g(long j2, o oVar, o oVar2, o oVar3) {
        return j2 < ((long) this.f2562a) * Constants.Network.MAX_PAYLOAD_SIZE ? oVar : oVar2;
    }
}
