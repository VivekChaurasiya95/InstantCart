package androidx.compose.ui.text.font;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f8448a;

    public s(r... rVarArr) {
        if (rVarArr.length <= 0) {
            this.f8448a = kotlin.collections.x.S(rVarArr);
        } else {
            r rVar = rVarArr[0];
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return Intrinsics.e(this.f8448a, ((s) obj).f8448a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8448a.hashCode();
    }
}
