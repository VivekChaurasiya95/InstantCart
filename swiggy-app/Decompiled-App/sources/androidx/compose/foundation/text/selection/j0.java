package androidx.compose.foundation.text.selection;

import android.view.textclassifier.TextClassification;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f5168a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextClassification f5169c;

    public j0(CharSequence charSequence, long j2, TextClassification textClassification) {
        this.f5168a = charSequence;
        this.b = j2;
        this.f5169c = textClassification;
    }

    public final long a() {
        return this.b;
    }

    public final CharSequence b() {
        return this.f5168a;
    }

    public final TextClassification c() {
        return this.f5169c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.e(this.f5168a, j0Var.f5168a) && androidx.compose.ui.text.a1.b(this.b, j0Var.b) && Intrinsics.e(this.f5169c, j0Var.f5169c);
    }

    public final int hashCode() {
        int iHashCode = this.f5168a.hashCode() * 31;
        int i2 = androidx.compose.ui.text.a1.f8308c;
        return this.f5169c.hashCode() + androidx.camera.camera2.internal.l.c(iHashCode, 31, this.b);
    }

    public final String toString() {
        return "TextClassificationResult(text=" + ((Object) this.f5168a) + ", selection=" + ((Object) androidx.compose.ui.text.a1.h(this.b)) + ", textClassification=" + this.f5169c + ')';
    }
}
