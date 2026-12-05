package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f1 implements in.swiggy.android.commons.utils.e0, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1 f34891a;

    public f1(j1 j1Var) {
        this.f34891a = j1Var;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof in.swiggy.android.commons.utils.e0) && (obj instanceof kotlin.jvm.internal.j)) {
            return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        return new FunctionReferenceImpl(0, this.f34891a, j1.class, "retryAfterError", "retryAfterError()V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // in.swiggy.android.commons.utils.e0
    public final void run() {
        this.f34891a.Z3();
    }
}
