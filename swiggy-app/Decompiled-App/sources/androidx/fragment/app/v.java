package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class v implements androidx.arch.core.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f10803a;

    public v(Fragment fragment) {
        this.f10803a = fragment;
    }

    @Override // androidx.arch.core.util.a
    /* JADX INFO: renamed from: apply */
    public final Object mo2apply(Object obj) {
        Fragment fragment = this.f10803a;
        Object obj2 = fragment.mHost;
        return obj2 instanceof androidx.activity.result.h ? ((androidx.activity.result.h) obj2).getActivityResultRegistry() : fragment.requireActivity().getActivityResultRegistry();
    }
}
