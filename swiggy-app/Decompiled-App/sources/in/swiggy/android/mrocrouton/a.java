package in.swiggy.android.mrocrouton;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57477a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f57480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f57481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f57482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f57483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final double f57484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final double f57485j;

    public a(String str, String str2, String str3, int i2, double d2, boolean z, String str4, long j2, double d3, double d4) {
        str.getClass();
        this.f57477a = str;
        this.b = str2;
        this.f57478c = str3;
        this.f57479d = i2;
        this.f57480e = d2;
        this.f57481f = z;
        this.f57482g = str4;
        this.f57483h = j2;
        this.f57484i = d3;
        this.f57485j = d4;
    }

    public final double a() {
        return this.f57485j;
    }

    public final String b() {
        return this.f57477a;
    }

    public final double c() {
        return this.f57484i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f57477a, aVar.f57477a) && this.b.equals(aVar.b) && this.f57478c.equals(aVar.f57478c) && this.f57479d == aVar.f57479d && Double.compare(this.f57480e, aVar.f57480e) == 0 && this.f57481f == aVar.f57481f && this.f57482g.equals(aVar.f57482g) && this.f57483h == aVar.f57483h && Double.compare(this.f57484i, aVar.f57484i) == 0 && Double.compare(this.f57485j, aVar.f57485j) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f57485j) + a1.b(this.f57484i, l.c(w.b(w.c(a1.b(this.f57480e, l.b(this.f57479d, w.b(w.b(this.f57477a.hashCode() * 31, 31, this.b), 31, this.f57478c), 31), 31), 31, this.f57481f), 31, this.f57482g), 31, this.f57483h), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MroCartBucket(restaurantId=", this.f57477a, ", restaurantName=", this.b, ", iconUrl=");
        androidx.compose.ui.unit.a.y(sbW, this.f57478c, ", totalItemCount=", this.f57479d, ", totalPrice=");
        sbW.append(this.f57480e);
        sbW.append(", isSld=");
        sbW.append(this.f57481f);
        a1.B(sbW, ", itemsAndPriceText=", this.f57482g, ", insertedAtMs=");
        sbW.append(this.f57483h);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbW, ", toPay=", this.f57484i, ", itemTotal=");
        return com.airbnb.lottie.compose.a.p(sbW, this.f57485j, ")");
    }
}
