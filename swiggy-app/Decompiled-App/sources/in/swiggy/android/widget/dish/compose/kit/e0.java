package in.swiggy.android.widget.dish.compose.kit;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70885a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f70886c;

    public e0(String str, float f2, float f3) {
        this.f70885a = str;
        this.b = f2;
        this.f70886c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f70885a.equals(e0Var.f70885a) && Float.compare(this.b, e0Var.b) == 0 && Float.compare(this.f70886c, e0Var.f70886c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f70886c) + a1.c(this.b, this.f70885a.hashCode() * 31, 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f70886c, ")", com.google.android.gms.internal.ads.a.j("MenuCategoryHeaderImageCreativeUiData(url=", this.f70885a, ", widthDp=", this.b, ", heightDp="));
    }
}
