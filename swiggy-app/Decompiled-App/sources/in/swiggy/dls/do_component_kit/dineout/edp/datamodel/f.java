package in.swiggy.dls.do_component_kit.dineout.edp.datamodel;

import defpackage.w;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82717a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DoTextInfoV2 f82719d;

    public f(DoTextInfoV2 doTextInfoV2, String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f82717a = str;
        this.b = str2;
        this.f82718c = str3;
        this.f82719d = doTextInfoV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f82717a, fVar.f82717a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f82718c, fVar.f82718c) && this.f82719d.equals(fVar.f82719d);
    }

    public final int hashCode() {
        return this.f82719d.hashCode() + w.b(w.b(this.f82717a.hashCode() * 31, 31, this.b), 31, this.f82718c);
    }

    public final String toString() {
        StringBuilder sbW = w.w("Tags(category=", this.f82717a, ", title=", this.b, ", imgUrl=");
        sbW.append(this.f82718c);
        sbW.append(", text=");
        sbW.append(this.f82719d);
        sbW.append(")");
        return sbW.toString();
    }
}
