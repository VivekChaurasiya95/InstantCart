package androidx.compose.foundation.text.modifiers;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4978a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4979c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f4980d = null;

    public l(String str, String str2) {
        this.f4978a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f4978a, lVar.f4978a) && Intrinsics.e(this.b, lVar.b) && this.f4979c == lVar.f4979c && Intrinsics.e(this.f4980d, lVar.f4980d);
    }

    public final int hashCode() {
        int iC = w.c(w.b(this.f4978a.hashCode() * 31, 31, this.b), 31, this.f4979c);
        e eVar = this.f4980d;
        return iC + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextSubstitution(layoutCache=");
        sb.append(this.f4980d);
        sb.append(", isShowingSubstitution=");
        return androidx.camera.camera2.internal.l.x(sb, this.f4979c, ')');
    }
}
