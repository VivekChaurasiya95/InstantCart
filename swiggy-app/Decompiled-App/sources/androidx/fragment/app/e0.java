package androidx.fragment.app;

import android.animation.Animator;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Animation f10701a;
    public final Animator b;

    public e0(Animation animation) {
        this.f10701a = animation;
        this.b = null;
    }

    public e0(Animator animator) {
        this.f10701a = null;
        this.b = animator;
    }
}
