package in.swiggy.dls.componentkit.tabs;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends k {
    public final o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f82142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f82143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f82144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f82145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f82146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f82147h;

    public i(o oVar, l lVar, boolean z, Function0 function0, Function0 function1, Integer num, int i2) {
        num = (i2 & 32) != 0 ? null : num;
        boolean z2 = (i2 & 64) == 0;
        this.b = oVar;
        this.f82142c = lVar;
        this.f82143d = z;
        this.f82144e = function0;
        this.f82145f = function1;
        this.f82146g = num;
        this.f82147h = z2;
    }

    @Override // in.swiggy.dls.componentkit.tabs.k
    public final Function0 a() {
        return this.f82145f;
    }

    @Override // in.swiggy.dls.componentkit.tabs.k
    public final Function0 b() {
        return this.f82144e;
    }

    @Override // in.swiggy.dls.componentkit.tabs.k
    public final l c() {
        return this.f82142c;
    }

    @Override // in.swiggy.dls.componentkit.tabs.k
    public final boolean d() {
        return this.f82143d;
    }
}
