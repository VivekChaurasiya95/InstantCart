package in.swiggy.android.searchpagecommons.searchbar;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63874a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f63875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f63876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f63877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f63878f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f63879g;

    public /* synthetic */ f(int i2, String str, String str2, c cVar, c cVar2, c cVar3, int i3, boolean z) {
        if (127 != (i2 & 127)) {
            a2.b(i2, 127, d.f63873a.getDescriptor());
            throw null;
        }
        this.f63874a = str;
        this.b = str2;
        this.f63875c = cVar;
        this.f63876d = cVar2;
        this.f63877e = cVar3;
        this.f63878f = i3;
        this.f63879g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f63874a, fVar.f63874a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f63875c, fVar.f63875c) && Intrinsics.e(this.f63876d, fVar.f63876d) && Intrinsics.e(this.f63877e, fVar.f63877e) && this.f63878f == fVar.f63878f && this.f63879g == fVar.f63879g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f63879g) + l.b(this.f63878f, (this.f63877e.hashCode() + ((this.f63876d.hashCode() + ((this.f63875c.hashCode() + w.b(this.f63874a.hashCode() * 31, 31, this.b)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("EquitableSearchConfig(selectedCategoryText=", this.f63874a, ", unselectedCategoryText=", this.b, ", foodBlConfig=");
        sbW.append(this.f63875c);
        sbW.append(", instamartBlConfig=");
        sbW.append(this.f63876d);
        sbW.append(", dineoutBlConfig=");
        sbW.append(this.f63877e);
        sbW.append(", maxShimmerFrequency=");
        sbW.append(this.f63878f);
        sbW.append(", isEquitableSearchEnabled=");
        return w.q(sbW, this.f63879g, ")");
    }

    public f(c cVar, c cVar2, c cVar3) {
        this.f63874a = "Search in";
        this.b = "Select a category to search";
        this.f63875c = cVar;
        this.f63876d = cVar2;
        this.f63877e = cVar3;
        this.f63878f = 3;
        this.f63879g = true;
    }
}
