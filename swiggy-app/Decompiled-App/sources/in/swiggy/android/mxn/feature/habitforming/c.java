package in.swiggy.android.mxn.feature.habitforming;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f58890a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f58891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f58892d;

    public c(Bitmap bitmap, b bVar, Float f2, String str) {
        this.f58890a = bitmap;
        this.b = bVar;
        this.f58891c = f2;
        this.f58892d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f58890a, cVar.f58890a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f58891c, cVar.f58891c) && Intrinsics.e(this.f58892d, cVar.f58892d);
    }

    public final int hashCode() {
        Bitmap bitmap = this.f58890a;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        b bVar = this.b;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        Float f2 = this.f58891c;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str = this.f58892d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "HabitFormationOnboardingData(bitmap=" + this.f58890a + ", vm=" + this.b + ", y=" + this.f58891c + ", lottieUrl=" + this.f58892d + ")";
    }
}
