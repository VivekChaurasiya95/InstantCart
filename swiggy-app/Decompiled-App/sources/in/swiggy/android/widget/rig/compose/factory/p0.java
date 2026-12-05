package in.swiggy.android.widget.rig.compose.factory;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class p0 implements kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.listingkit.handlers.a f77558a;

    public p0(in.swiggy.android.listingkit.handlers.a aVar) {
        this.f77558a = aVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p0) {
            return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.f77558a, in.swiggy.android.listingkit.handlers.a.class, "onAction", "onAction(Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
