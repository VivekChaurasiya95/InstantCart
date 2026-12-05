package in.swiggy.android.pnrscan_kit;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class o {

    @NotNull
    public static final n Companion = new n();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f62244e = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l(0)), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f62245a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f62246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f62247d;

    public o(int i2, h hVar, e eVar, List list, int i3) {
        this.f62245a = (i2 & 1) == 0 ? new h() : hVar;
        if ((i2 & 2) == 0) {
            this.b = new e();
        } else {
            this.b = eVar;
        }
        if ((i2 & 4) == 0) {
            this.f62246c = EmptyList.f87280a;
        } else {
            this.f62246c = list;
        }
        if ((i2 & 8) == 0) {
            this.f62247d = 60;
        } else {
            this.f62247d = i3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f62245a, oVar.f62245a) && Intrinsics.e(this.b, oVar.b) && Intrinsics.e(this.f62246c, oVar.f62246c) && this.f62247d == oVar.f62247d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f62247d) + androidx.camera.camera2.internal.l.d((this.b.hashCode() + (this.f62245a.hashCode() * 31)) * 31, 31, this.f62246c);
    }

    public final String toString() {
        return "PnrScanConfig(ocr=" + this.f62245a + ", llm=" + this.b + ", regex=" + this.f62246c + ", quality=" + this.f62247d + ")";
    }

    public o() {
        h hVar = new h();
        e eVar = new e();
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        this.f62245a = hVar;
        this.b = eVar;
        this.f62246c = emptyList;
        this.f62247d = 60;
    }
}
