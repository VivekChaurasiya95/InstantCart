package in.swiggy.klytics.swiggylytics;

import defpackage.w;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f84658e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f84659a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f84660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f84661d;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f84658e = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.widget.stackedDiscovery.utils.b(24)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.widget.stackedDiscovery.utils.b(25)), null};
    }

    public /* synthetic */ f(int i2, i iVar, List list, List list2, int i3) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, d.f84657a.getDescriptor());
            throw null;
        }
        this.f84659a = iVar;
        this.b = list;
        this.f84660c = list2;
        this.f84661d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f84659a, fVar.f84659a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f84660c, fVar.f84660c) && this.f84661d == fVar.f84661d;
    }

    public final int hashCode() {
        i iVar = this.f84659a;
        return Integer.hashCode(this.f84661d) + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iVar == null ? 0 : iVar.hashCode()) * 31, 31, this.b), 31, this.f84660c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConfigData(globalConfig=");
        sb.append(this.f84659a);
        sb.append(", realTimeEvents=");
        sb.append(this.b);
        sb.append(", droppedEvents=");
        sb.append(this.f84660c);
        sb.append(", configVersion=");
        return w.o(sb, this.f84661d, ')');
    }
}
