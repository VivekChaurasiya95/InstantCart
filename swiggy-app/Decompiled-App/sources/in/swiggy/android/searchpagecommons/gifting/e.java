package in.swiggy.android.searchpagecommons.gifting;

import in.swiggy.android.pnrscan_kit.l;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class e {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f63843c = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l(25))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63844a;
    public final List b;

    public /* synthetic */ e(String str, int i2, List list) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, c.f63842a.getDescriptor());
            throw null;
        }
        this.f63844a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f63844a, eVar.f63844a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f63844a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("PlaceHolder(initialPlaceHolder=", this.f63844a, ", tokens=", this.b, ")");
    }
}
