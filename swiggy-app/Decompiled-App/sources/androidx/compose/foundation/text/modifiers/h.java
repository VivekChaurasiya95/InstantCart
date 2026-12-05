package androidx.compose.foundation.text.modifiers;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.h f4967a;
    public androidx.compose.ui.text.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4968c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f4969d = null;

    public h(androidx.compose.ui.text.h hVar, androidx.compose.ui.text.h hVar2) {
        this.f4967a = hVar;
        this.b = hVar2;
    }

    public final d a() {
        return this.f4969d;
    }

    public final androidx.compose.ui.text.h b() {
        return this.b;
    }

    public final boolean c() {
        return this.f4968c;
    }

    public final void d(d dVar) {
        this.f4969d = dVar;
    }

    public final void e(boolean z) {
        this.f4968c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f4967a, hVar.f4967a) && Intrinsics.e(this.b, hVar.b) && this.f4968c == hVar.f4968c && Intrinsics.e(this.f4969d, hVar.f4969d);
    }

    public final void f(androidx.compose.ui.text.h hVar) {
        this.b = hVar;
    }

    public final int hashCode() {
        int iC = w.c((this.b.hashCode() + (this.f4967a.hashCode() * 31)) * 31, 31, this.f4968c);
        d dVar = this.f4969d;
        return iC + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.f4967a) + ", substitution=" + ((Object) this.b) + ", isShowingSubstitution=" + this.f4968c + ", layoutCache=" + this.f4969d + ')';
    }
}
