package androidx.fragment.app;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10760a;
    public Fragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10761c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Lifecycle.State f10766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Lifecycle.State f10767i;

    public p1(Fragment fragment, int i2) {
        this.f10760a = i2;
        this.b = fragment;
        Lifecycle.State state = Lifecycle.State.RESUMED;
        this.f10766h = state;
        this.f10767i = state;
    }

    public p1(int i2, Fragment fragment, int i3) {
        this.f10760a = i2;
        this.b = fragment;
        Lifecycle.State state = Lifecycle.State.RESUMED;
        this.f10766h = state;
        this.f10767i = state;
    }
}
