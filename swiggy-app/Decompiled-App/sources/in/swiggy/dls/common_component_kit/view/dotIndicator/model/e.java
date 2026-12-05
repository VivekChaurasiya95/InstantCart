package in.swiggy.dls.common_component_kit.view.dotIndicator.model;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f79867a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f79868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f79869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f79870e;

    public e(float f2, float f3, int i2, Integer num, float f4) {
        this.f79867a = f2;
        this.b = f3;
        this.f79868c = i2;
        this.f79869d = num;
        this.f79870e = f4;
        this.f79868c = ((i2 >> 24) & 255) >= 255 ? androidx.core.graphics.b.e(i2, (int) (f3 * 255.0f)) : i2;
        if (num != null) {
            this.f79869d = Integer.valueOf(androidx.core.graphics.b.e(num.intValue(), (int) (f4 * 255.0f)));
        }
    }

    public final e a(Context context) {
        Resources resources = context.getResources();
        return new e(TypedValue.applyDimension(1, this.f79867a, resources != null ? resources.getDisplayMetrics() : null), this.b, this.f79868c, this.f79869d, this.f79870e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f79867a, eVar.f79867a) == 0 && Float.compare(this.b, eVar.b) == 0 && this.f79868c == eVar.f79868c && Intrinsics.e(this.f79869d, eVar.f79869d) && Float.compare(this.f79870e, eVar.f79870e) == 0;
    }

    public final int hashCode() {
        int iB = l.b(this.f79868c, a1.c(this.b, Float.hashCode(this.f79867a) * 31, 31), 31);
        Integer num = this.f79869d;
        return a1.c(this.f79870e, (iB + (num == null ? 0 : num.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = w.t("DotDataModel(height=", this.f79867a, ", alpha=", this.b, ", color=");
        sbT.append(this.f79868c);
        sbT.append(", strokeColor=");
        sbT.append(this.f79869d);
        sbT.append(", strokeAlpha=");
        return androidx.activity.a.h(this.f79870e, ", shadowColor=null)", sbT);
    }

    public /* synthetic */ e(int i2, float f2, float f3, int i3) {
        this(f2, f3, i2, null, 1.0f);
    }
}
