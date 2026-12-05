package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f2537a;
    public final AnimationEndReason b;

    public g(j jVar, AnimationEndReason animationEndReason) {
        this.f2537a = jVar;
        this.b = animationEndReason;
    }

    public final String toString() {
        return "AnimationResult(endReason=" + this.b + ", endState=" + this.f2537a + ')';
    }
}
