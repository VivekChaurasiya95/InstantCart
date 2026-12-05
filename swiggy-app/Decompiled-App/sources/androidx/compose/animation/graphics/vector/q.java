package androidx.compose.animation.graphics.vector;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2773a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f2774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.animation.core.w f2775d;

    public q(String str, String str2, List list, androidx.compose.animation.core.w wVar) {
        this.f2773a = str;
        this.b = str2;
        this.f2774c = list;
        this.f2775d = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f2773a.equals(qVar.f2773a) && this.b.equals(qVar.b) && Intrinsics.e(this.f2774c, qVar.f2774c) && Intrinsics.e(this.f2775d, qVar.f2775d);
    }

    public final int hashCode() {
        return this.f2775d.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(this.f2773a.hashCode() * 31, 31, this.b), 31, this.f2774c);
    }

    public final String toString() {
        return "PropertyValuesHolder2D(xPropertyName=" + this.f2773a + ", yPropertyName=" + this.b + ", pathData=" + this.f2774c + ", interpolator=" + this.f2775d + ')';
    }
}
