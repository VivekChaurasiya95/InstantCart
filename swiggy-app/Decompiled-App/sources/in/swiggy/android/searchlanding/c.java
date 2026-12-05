package in.swiggy.android.searchlanding;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.base.a f63666a;

    public c(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        this.f63666a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f63666a, ((c) obj).f63666a);
    }

    public final int hashCode() {
        return this.f63666a.hashCode();
    }

    public final String toString() {
        return "Content(viewModel=" + this.f63666a + ")";
    }
}
