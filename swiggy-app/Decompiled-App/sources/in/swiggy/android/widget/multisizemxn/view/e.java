package in.swiggy.android.widget.multisizemxn.view;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f76007a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f76008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f76009d;

    public e(float f2, float f3, float f4, float f5) {
        this.f76007a = f2;
        this.b = f3;
        this.f76008c = f4;
        this.f76009d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f76007a, eVar.f76007a) == 0 && Float.compare(this.b, eVar.b) == 0 && Float.compare(this.f76008c, eVar.f76008c) == 0 && Float.compare(this.f76009d, eVar.f76009d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f76009d) + a1.c(this.f76008c, a1.c(this.b, Float.hashCode(this.f76007a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("StaggeredGridDataModel(width=", this.f76007a, ", height=", this.b, ", itemSpacing="), this.f76008c, ", lineSpacing=", this.f76009d, ")");
    }
}
