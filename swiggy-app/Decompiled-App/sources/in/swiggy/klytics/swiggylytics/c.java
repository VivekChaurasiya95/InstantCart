package in.swiggy.klytics.swiggylytics;

import com.google.android.play.core.splitinstall.o;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84656a;
    public final String b;

    public /* synthetic */ c(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.f84655a.getDescriptor());
            throw null;
        }
        this.f84656a = str;
        this.b = str2;
    }

    public final String a() {
        return this.f84656a + ',' + this.b;
    }

    public final boolean b(in.swiggy.klytics.model.common.f fVar) {
        return this.f84656a.length() > 0 && this.b.length() > 0 && a().equals(o.A(fVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f84656a, cVar.f84656a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84656a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BasicEvent(eventType=");
        sb.append(this.f84656a);
        sb.append(", objectName=");
        return androidx.camera.camera2.internal.l.t(sb, this.b, ')');
    }
}
