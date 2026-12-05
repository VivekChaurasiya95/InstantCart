package in.swiggy.android.widget.restaurant.collection.header.compose.kit;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77172a;
    public final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f77173c;

    public b(String str, in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar, int i2) {
        str.getClass();
        this.f77172a = str;
        this.b = aVar;
        this.f77173c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (Intrinsics.e(this.f77172a, bVar.f77172a) && this.b == bVar.b && this.f77173c == bVar.f77173c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f77173c) + ((this.b.hashCode() + (this.f77172a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestaurantCollectionHeaderImageUiModel(builtUrl=");
        sb.append(this.f77172a);
        sb.append(", imageLoader=");
        sb.append(this.b);
        sb.append(", placeholderResourceId=");
        return l.r(sb, this.f77173c, ")");
    }
}
