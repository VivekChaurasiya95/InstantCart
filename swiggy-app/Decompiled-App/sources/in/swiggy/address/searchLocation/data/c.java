package in.swiggy.address.searchLocation.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28488a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28489c;

    public /* synthetic */ c(int i2, String str, String str2, boolean z) {
        this.f28488a = (i2 & 1) == 0 ? true : z;
        this.b = (i2 & 2) == 0 ? "https://swiggy.onelink.me/888564224/dcbusu4j" : str;
        if ((i2 & 4) == 0) {
            this.f28489c = "Hey, I am placing an order for you🤩\nPlease share your delivery address to ensure a smooth delivery by clicking on this link\n";
        } else {
            this.f28489c = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f28488a == cVar.f28488a && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f28489c, cVar.f28489c);
    }

    public final int hashCode() {
        return this.f28489c.hashCode() + w.b(Boolean.hashCode(this.f28488a) * 31, 31, this.b);
    }

    public final String toString() {
        return l.v(com.google.android.gms.internal.mlkit_genai_prompt.a.h("RequestAddressConfig(isEnabled=", ", requestAddressLink=", this.b, this.f28488a, ", message="), this.f28489c, ")");
    }

    public c() {
        this.f28488a = true;
        this.b = "https://swiggy.onelink.me/888564224/dcbusu4j";
        this.f28489c = "Hey, I am placing an order for you🤩\nPlease share your delivery address to ensure a smooth delivery by clicking on this link\n";
    }
}
