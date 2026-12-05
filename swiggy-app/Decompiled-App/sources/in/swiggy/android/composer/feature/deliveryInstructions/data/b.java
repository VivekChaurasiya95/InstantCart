package in.swiggy.android.composer.feature.deliveryInstructions.data;

import com.appsflyer.internal.k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37859a;
    public final String b;

    public b(boolean z, String str) {
        str.getClass();
        this.f37859a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f37859a == bVar.f37859a && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f37859a) * 31);
    }

    public final String toString() {
        return k.h("DeliveryInstructionsLoadingState(isLoading=", ", loaderText=", this.b, this.f37859a, ")");
    }
}
