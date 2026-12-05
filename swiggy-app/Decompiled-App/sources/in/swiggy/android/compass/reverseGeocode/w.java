package in.swiggy.android.compass.reverseGeocode;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class w {

    @NotNull
    public static final v Companion = new v();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy[] f33105g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f33106a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f33108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f33109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33110f;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f33105g = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.commonsui.view.illustration.g(14)), null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.commonsui.view.illustration.g(15)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.commonsui.view.illustration.g(16)), null};
    }

    public w(int i2, List list, String str, String str2, List list2, List list3, boolean z) {
        if (14 != (i2 & 14)) {
            a2.b(i2, 14, u.f33104a.getDescriptor());
            throw null;
        }
        this.f33106a = (i2 & 1) == 0 ? EmptyList.f87280a : list;
        this.b = str;
        this.f33107c = str2;
        this.f33108d = list2;
        if ((i2 & 16) == 0) {
            this.f33109e = null;
        } else {
            this.f33109e = list3;
        }
        if ((i2 & 32) == 0) {
            this.f33110f = true;
        } else {
            this.f33110f = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.e(this.f33106a, wVar.f33106a) && Intrinsics.e(this.b, wVar.b) && Intrinsics.e(this.f33107c, wVar.f33107c) && Intrinsics.e(this.f33108d, wVar.f33108d) && Intrinsics.e(this.f33109e, wVar.f33109e) && this.f33110f == wVar.f33110f;
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(this.f33106a.hashCode() * 31, 31, this.b), 31, this.f33107c), 31, this.f33108d);
        List list = this.f33109e;
        return Boolean.hashCode(this.f33110f) + ((iD + (list == null ? 0 : list.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("RgComponents(bounds=", ", longName=", this.b, this.f33106a, ", shortName=");
        androidx.activity.a.A(sbK, this.f33107c, ", types=", this.f33108d, ", towers=");
        sbK.append(this.f33109e);
        sbK.append(", selectFromMapEnabled=");
        sbK.append(this.f33110f);
        sbK.append(")");
        return sbK.toString();
    }
}
