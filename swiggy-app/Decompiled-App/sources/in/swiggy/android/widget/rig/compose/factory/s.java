package in.swiggy.android.widget.rig.compose.factory;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class s implements kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77576a;
    public final /* synthetic */ in.swiggy.android.listingkit.handlers.a b;

    public /* synthetic */ s(in.swiggy.android.listingkit.handlers.a aVar, int i2) {
        this.f77576a = i2;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        switch (this.f77576a) {
            case 0:
                if ((obj instanceof s) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof s) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        switch (this.f77576a) {
            case 0:
                break;
        }
        return new FunctionReferenceImpl(1, this.b, in.swiggy.android.listingkit.handlers.a.class, "onAction", "onAction(Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;)V", 0);
    }

    public final int hashCode() {
        switch (this.f77576a) {
            case 0:
                break;
        }
        return getFunctionDelegate().hashCode();
    }
}
