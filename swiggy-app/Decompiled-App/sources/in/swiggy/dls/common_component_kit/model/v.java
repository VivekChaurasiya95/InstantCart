package in.swiggy.dls.common_component_kit.model;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79719a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f79720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f79721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.dls.span.d f79722e;

    public v(String str, TextColor textColor, String str2, List list) {
        textColor.getClass();
        this.f79719a = str;
        this.b = textColor;
        this.f79720c = str2;
        this.f79721d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.e(this.f79719a, vVar.f79719a) && this.b == vVar.b && Intrinsics.e(this.f79720c, vVar.f79720c) && Intrinsics.e(this.f79721d, vVar.f79721d);
    }

    public final int hashCode() {
        String str = this.f79719a;
        int iC = x0.c(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.f79720c;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.f79721d;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return com.swiggy.gandalf.widgets.v2.h.q(com.swiggy.gandalf.widgets.v2.h.s("ViewMenuCTA(text=", this.f79719a, ", textColor=", this.b, ", ctaLink="), this.f79720c, ", menuImages=", this.f79721d, ")");
    }
}
