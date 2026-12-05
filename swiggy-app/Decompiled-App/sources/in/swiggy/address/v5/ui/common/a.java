package in.swiggy.address.v5.ui.common;

import android.graphics.Shader;
import androidx.appcompat.widget.a1;
import androidx.compose.ui.graphics.x0;
import com.bumptech.glide.e;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f29020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f29021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f29022e = 285.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f29023f = (float) Math.toRadians(285.0d);

    public a(ArrayList arrayList, ArrayList arrayList2) {
        this.f29020c = arrayList;
        this.f29021d = arrayList2;
    }

    @Override // androidx.compose.ui.graphics.x0
    public final Shader b(long j2) {
        int i2 = (int) (j2 >> 32);
        float fSqrt = (float) Math.sqrt(((float) Math.pow(Float.intBitsToFloat(i2), 2.0d)) + ((float) Math.pow(Float.intBitsToFloat((int) (j2 & 4294967295L)), 2.0d)));
        float fAcos = (float) Math.acos(Float.intBitsToFloat(i2) / fSqrt);
        float f2 = this.f29022e;
        float f3 = this.f29023f;
        float fAbs = Math.abs(((float) Math.cos(((f2 <= 90.0f || f2 >= 180.0f) && (f2 <= 270.0f || f2 >= 360.0f)) ? f3 - fAcos : (3.1415927f - f3) - fAcos)) * fSqrt) / 2.0f;
        double d2 = f3;
        float fCos = ((float) Math.cos(d2)) * fAbs;
        float fSin = fAbs * ((float) Math.sin(d2));
        return in.swiggy.android.widget.list.expandable.cta.di.a.e(androidx.compose.ui.geometry.b.g(e.l(j2), (((long) Float.floatToRawIntBits(-fCos)) << 32) | (((long) Float.floatToRawIntBits(fSin)) & 4294967295L)), androidx.compose.ui.geometry.b.g(e.l(j2), (((long) Float.floatToRawIntBits(fCos)) << 32) | (((long) Float.floatToRawIntBits(-fSin)) & 4294967295L)), this.f29020c, this.f29021d, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f29020c.equals(aVar.f29020c) && this.f29021d.equals(aVar.f29021d) && this.f29022e == aVar.f29022e;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + a1.c(this.f29022e, androidx.activity.a.c(this.f29021d, this.f29020c.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "AngledGradient(colors=" + this.f29020c + ", stops=" + this.f29021d + ", angle=" + this.f29022e + ", tileMode=" + in.swiggy.android.dodineoutwidgets.di.a.T(0) + ")";
    }
}
