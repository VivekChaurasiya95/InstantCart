package androidx.fragment.app;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class w extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.arch.core.util.a f10805a;
    public final /* synthetic */ AtomicReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.activity.result.contract.a f10806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.activity.result.a f10807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Fragment f10808e;

    public w(Fragment fragment, androidx.arch.core.util.a aVar, AtomicReference atomicReference, androidx.activity.result.contract.a aVar2, androidx.activity.result.a aVar3) {
        this.f10808e = fragment;
        this.f10805a = aVar;
        this.b = atomicReference;
        this.f10806c = aVar2;
        this.f10807d = aVar3;
    }

    @Override // androidx.fragment.app.y
    public final void a() {
        Fragment fragment = this.f10808e;
        this.b.set(((androidx.activity.result.g) this.f10805a.mo2apply(null)).d(fragment.generateActivityResultKey(), fragment, this.f10806c, this.f10807d));
    }
}
