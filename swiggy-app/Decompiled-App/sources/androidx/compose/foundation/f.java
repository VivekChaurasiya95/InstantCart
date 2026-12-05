package androidx.compose.foundation;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3032a;
    public final androidx.compose.ui.unit.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.foundation.layout.a2 f3034d;

    public f(Context context, androidx.compose.ui.unit.d dVar, long j2, androidx.compose.foundation.layout.a2 a2Var) {
        this.f3032a = context;
        this.b = dVar;
        this.f3033c = j2;
        this.f3034d = a2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!f.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        f fVar = (f) obj;
        return Intrinsics.e(this.f3032a, fVar.f3032a) && Intrinsics.e(this.b, fVar.b) && androidx.compose.ui.graphics.a0.d(this.f3033c, fVar.f3033c) && Intrinsics.e(this.f3034d, fVar.f3034d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f3032a.hashCode() * 31)) * 31;
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return this.f3034d.hashCode() + androidx.camera.camera2.internal.l.c(iHashCode, 31, this.f3033c);
    }
}
