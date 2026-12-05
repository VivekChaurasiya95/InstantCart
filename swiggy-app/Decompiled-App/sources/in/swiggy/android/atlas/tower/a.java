package in.swiggy.android.atlas.tower;

import android.graphics.Bitmap;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f30488a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bitmap f30489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f30490d;

    public a(ArrayList arrayList, String str, Bitmap bitmap, Bitmap bitmap2) {
        bitmap.getClass();
        bitmap2.getClass();
        this.f30488a = arrayList;
        this.b = str;
        this.f30489c = bitmap;
        this.f30490d = bitmap2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f30488a.equals(aVar.f30488a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f30489c, aVar.f30489c) && Intrinsics.e(this.f30490d, aVar.f30490d);
    }

    public final int hashCode() {
        int iHashCode = this.f30488a.hashCode() * 31;
        String str = this.b;
        return this.f30490d.hashCode() + ((this.f30489c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "TowerConfig(towers=" + this.f30488a + ", selectedTowerId=" + this.b + ", selectedBitmap=" + this.f30489c + ", unselectedBitmap=" + this.f30490d + ")";
    }
}
