package in.swiggy.android.dls.cardcontainer;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f44041a;
    public final com.bumptech.glide.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f44042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CardThemeColor f44043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f44044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f44045f;

    public a(p pVar, com.bumptech.glide.d dVar, j jVar, CardThemeColor cardThemeColor, float f2, boolean z, int i2) {
        cardThemeColor = (i2 & 8) != 0 ? CardThemeColor.COLOR_BACKGROUND_PRIMARY : cardThemeColor;
        f2 = (i2 & 16) != 0 ? 1.0f : f2;
        z = (i2 & 32) != 0 ? false : z;
        pVar.getClass();
        cardThemeColor.getClass();
        this.f44041a = pVar;
        this.b = dVar;
        this.f44042c = jVar;
        this.f44043d = cardThemeColor;
        this.f44044e = f2;
        this.f44045f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f44041a, aVar.f44041a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f44042c, aVar.f44042c) && this.f44043d == aVar.f44043d && Float.compare(this.f44044e, aVar.f44044e) == 0 && this.f44045f == aVar.f44045f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f44045f) + a1.c(this.f44044e, (this.f44043d.hashCode() + ((this.f44042c.hashCode() + ((this.b.hashCode() + (this.f44041a.hashCode() * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "CardContainerDataModel(strokeConfig=" + this.f44041a + ", cornerRadiusConfig=" + this.b + ", elevationConfig=" + this.f44042c + ", backgroundColor=" + this.f44043d + ", backgroundOpacity=" + this.f44044e + ", dropShadowEnabled=" + this.f44045f + ")";
    }
}
