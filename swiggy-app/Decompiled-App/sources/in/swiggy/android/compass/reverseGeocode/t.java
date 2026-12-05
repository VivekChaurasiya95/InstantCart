package in.swiggy.android.compass.reverseGeocode;

import androidx.appcompat.widget.a1;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class t {

    @NotNull
    public static final s Companion = new s();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f33101d = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.commonsui.view.illustration.g(13))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33102a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f33103c;

    public /* synthetic */ t(int i2, String str, String str2, List list) {
        if (5 != (i2 & 5)) {
            a2.b(i2, 5, r.f33100a.getDescriptor());
            throw null;
        }
        this.f33102a = str;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        this.f33103c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.e(this.f33102a, tVar.f33102a) && Intrinsics.e(this.b, tVar.b) && Intrinsics.e(this.f33103c, tVar.f33103c);
    }

    public final int hashCode() {
        int iHashCode = this.f33102a.hashCode() * 31;
        String str = this.b;
        return this.f33103c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return a1.m(defpackage.w.w("RgApiResponse(status=", this.f33102a, ", error=", this.b, ", data="), this.f33103c, ")");
    }
}
