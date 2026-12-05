package in.swiggy.android.widget.menu.cross.sell.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75098a;
    public final Integer b;

    public a(String str, Integer num) {
        this.f75098a = str;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f75098a, aVar.f75098a) && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        String str = this.f75098a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        return Boolean.hashCode(false) + w.c((iHashCode + (num == null ? 0 : num.hashCode())) * 961, 31, true);
    }

    public final String toString() {
        return "MenuCrossSellAddButtonUiData(text=" + this.f75098a + ", icon=" + this.b + ", helperText=null, shouldAnimate=true, shouldDropShadow=false)";
    }
}
