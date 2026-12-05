package in.swiggy.dls.do_component_kit.utils.compose;

import android.graphics.Shader;
import androidx.appcompat.widget.a1;
import androidx.compose.ui.geometry.b;
import androidx.compose.ui.graphics.x0;
import com.bumptech.glide.e;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f83265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f83266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f83267e;

    public a(List list, float f2) {
        list.getClass();
        this.f83265c = list;
        float f3 = ((f2 % 360.0f) + 360.0f) % 360.0f;
        this.f83266d = f3;
        this.f83267e = (float) Math.toRadians(f3);
    }

    @Override // androidx.compose.ui.graphics.x0
    public final Shader b(long j2) {
        int i2 = (int) (j2 >> 32);
        float fSqrt = (float) Math.sqrt(((float) Math.pow(Float.intBitsToFloat(i2), 2.0d)) + ((float) Math.pow(Float.intBitsToFloat((int) (j2 & 4294967295L)), 2.0d)));
        float fAcos = (float) Math.acos(Float.intBitsToFloat(i2) / fSqrt);
        float f2 = this.f83266d;
        float f3 = this.f83267e;
        float fAbs = Math.abs(((float) Math.cos(((f2 <= 90.0f || f2 >= 180.0f) && (f2 <= 270.0f || f2 >= 360.0f)) ? f3 - fAcos : (3.1415927f - f3) - fAcos)) * fSqrt) / 2.0f;
        double d2 = f3;
        float fCos = ((float) Math.cos(d2)) * fAbs;
        float fSin = fAbs * ((float) Math.sin(d2));
        return in.swiggy.android.widget.list.expandable.cta.di.a.e(b.g(e.l(j2), (((long) Float.floatToRawIntBits(-fCos)) << 32) | (((long) Float.floatToRawIntBits(fSin)) & 4294967295L)), b.g(e.l(j2), (((long) Float.floatToRawIntBits(fCos)) << 32) | (((long) Float.floatToRawIntBits(-fSin)) & 4294967295L)), this.f83265c, null, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f83265c, aVar.f83265c) && this.f83266d == aVar.f83266d;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + a1.c(this.f83266d, this.f83265c.hashCode() * 961, 31);
    }
}
