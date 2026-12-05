package in.swiggy.android.compass.reverseGeocode;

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
public final class p {

    @NotNull
    public static final o Companion = new o();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy[] f33094f = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.commonsui.view.illustration.g(12)), null, null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f33095a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f33096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33098e;

    public /* synthetic */ p(int i2, List list, String str, c cVar, String str2, String str3) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, n.f33093a.getDescriptor());
            throw null;
        }
        this.f33095a = list;
        this.b = str;
        this.f33096c = cVar;
        this.f33097d = str2;
        this.f33098e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f33095a, pVar.f33095a) && Intrinsics.e(this.b, pVar.b) && Intrinsics.e(this.f33096c, pVar.f33096c) && Intrinsics.e(this.f33097d, pVar.f33097d) && Intrinsics.e(this.f33098e, pVar.f33098e);
    }

    public final int hashCode() {
        return this.f33098e.hashCode() + defpackage.w.b((this.f33096c.hashCode() + defpackage.w.b(this.f33095a.hashCode() * 31, 31, this.b)) * 31, 31, this.f33097d);
    }

    public final String toString() {
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("ReverseGeocodeData(addressComponents=", ", address=", this.b, this.f33095a, ", geometry=");
        sbK.append(this.f33096c);
        sbK.append(", placeId=");
        sbK.append(this.f33097d);
        sbK.append(", placeType=");
        return androidx.camera.camera2.internal.l.v(sbK, this.f33098e, ")");
    }
}
