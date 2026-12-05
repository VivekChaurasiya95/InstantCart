package in.swiggy.klytics.model.output;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.klytics.model.common.f f84635a;
    public final in.swiggy.klytics.model.common.c b;

    public /* synthetic */ c(int i2, in.swiggy.klytics.model.common.f fVar, in.swiggy.klytics.model.common.c cVar) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.f84634a.getDescriptor());
            throw null;
        }
        this.f84635a = fVar;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f84635a, cVar.f84635a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84635a.hashCode() * 31);
    }

    public final String toString() {
        return "FinalGtmMapOutput(analyticsObject=" + this.f84635a + ", additionalFields=" + this.b + ')';
    }

    public c(in.swiggy.klytics.model.common.f fVar, in.swiggy.klytics.model.common.c cVar) {
        this.f84635a = fVar;
        this.b = cVar;
    }
}
