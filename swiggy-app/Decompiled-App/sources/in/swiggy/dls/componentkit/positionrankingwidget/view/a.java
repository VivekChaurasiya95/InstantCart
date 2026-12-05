package in.swiggy.dls.componentkit.positionrankingwidget.view;

import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81520a;
    public final float b;

    public a(String str, float f2) {
        str.getClass();
        this.f81520a = str;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f81520a, aVar.f81520a) && Float.compare(this.b, aVar.b) == 0 && Float.compare(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO) == 0 && Float.compare(1.0f, 1.0f) == 0 && Float.compare(1.0f, 1.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + a1.c(1.0f, a1.c(b.DEFAULT_ASPECT_RATIO, a1.c(this.b, this.f81520a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "OverlappingChar(char=" + this.f81520a + ", offsetX=" + this.b + ", offsetY=0.0, scaleX=1.0, scaleY=1.0)";
    }
}
