package in.swiggy.android.mvvm.utils;

import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f57953a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GradientDrawable.Orientation f57954c;

    public e(d dVar, d dVar2) {
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        orientation.getClass();
        this.f57953a = dVar;
        this.b = dVar2;
        this.f57954c = orientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f57953a, eVar.f57953a) && Intrinsics.e(this.b, eVar.b) && this.f57954c == eVar.f57954c;
    }

    public final int hashCode() {
        return this.f57954c.hashCode() + ((this.b.hashCode() + (this.f57953a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "GradientDataModel(startColor=" + this.f57953a + ", endColor=" + this.b + ", orientation=" + this.f57954c + ")";
    }
}
