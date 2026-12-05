package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.w;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes.dex */
public final class c implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8647a;

    public c(long j2) {
        this.f8647a = j2;
        if (j2 != 16) {
            return;
        }
        androidx.compose.ui.text.internal.a.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // androidx.compose.ui.text.style.n
    public final float a() {
        return a0.e(this.f8647a);
    }

    @Override // androidx.compose.ui.text.style.n
    public final long b() {
        return this.f8647a;
    }

    @Override // androidx.compose.ui.text.style.n
    public final w c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && a0.d(this.f8647a, ((c) obj).f8647a);
    }

    public final int hashCode() {
        int i2 = a0.f7016l;
        u uVar = v.b;
        return Long.hashCode(this.f8647a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) a0.j(this.f8647a)) + ')';
    }
}
