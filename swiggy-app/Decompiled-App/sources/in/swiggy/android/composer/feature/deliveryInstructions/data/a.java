package in.swiggy.android.composer.feature.deliveryInstructions.data;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37857a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f37858c;

    public a(String str, String str2, Function0 function0) {
        str.getClass();
        str2.getClass();
        this.f37857a = str;
        this.b = str2;
        this.f37858c = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f37857a, aVar.f37857a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f37858c, aVar.f37858c);
    }

    public final int hashCode() {
        return this.f37858c.hashCode() + w.b(this.f37857a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return x0.o(w.w("DeliveryInstructionErrorState(errorMessage=", this.f37857a, ", actionMessage=", this.b, ", onAction="), this.f37858c, ")");
    }

    public /* synthetic */ a(String str, Function0 function0) {
        this(str, "RETRY", function0);
    }
}
