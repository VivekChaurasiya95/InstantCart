package in.swiggy.android.swiggylytics.config;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Lazy[] f66111j = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.nux.feature.fraudDetection.a(23)), null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66112a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f66113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f66114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f66115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f66116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f66117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f66118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f66119i;

    public /* synthetic */ c(int i2, int i3, int i4, int i5, int i6, int i7, int i8, List list, boolean z, String str) {
        if (511 != (i2 & 511)) {
            a2.b(i2, 511, a.f66110a.getDescriptor());
            throw null;
        }
        this.f66112a = i3;
        this.b = i4;
        this.f66113c = i5;
        this.f66114d = i6;
        this.f66115e = i7;
        this.f66116f = i8;
        this.f66117g = list;
        this.f66118h = z;
        this.f66119i = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f66112a == cVar.f66112a && this.b == cVar.b && this.f66113c == cVar.f66113c && this.f66114d == cVar.f66114d && this.f66115e == cVar.f66115e && this.f66116f == cVar.f66116f && Intrinsics.e(this.f66117g, cVar.f66117g) && this.f66118h == cVar.f66118h && Intrinsics.e(this.f66119i, cVar.f66119i);
    }

    public final int hashCode() {
        return this.f66119i.hashCode() + w.c(l.d(l.b(this.f66116f, l.b(this.f66115e, l.b(this.f66114d, l.b(this.f66113c, l.b(this.b, Integer.hashCode(this.f66112a) * 31, 31), 31), 31), 31), 31), 31, this.f66117g), 31, this.f66118h);
    }

    public final String toString() {
        StringBuilder sbU = w.u("HighPriorityEventConfig(maxLiableLimit=", ", batchSize=", this.f66112a, this.b, ", backgroundBatchSize=");
        l.B(this.f66113c, this.f66114d, ", maxFailureCount=", ", maxEventsList=", sbU);
        l.B(this.f66115e, this.f66116f, ", pollingDurationForTimer=", ", eventsList=", sbU);
        sbU.append(this.f66117g);
        sbU.append(", isEnabled=");
        sbU.append(this.f66118h);
        sbU.append(", schemaVersion=");
        return l.v(sbU, this.f66119i, ")");
    }

    public c(EmptyList emptyList) {
        emptyList.getClass();
        this.f66112a = 0;
        this.b = 0;
        this.f66113c = 0;
        this.f66114d = 0;
        this.f66115e = 0;
        this.f66116f = 99999;
        this.f66117g = emptyList;
        this.f66118h = false;
        this.f66119i = "1.0.1";
    }
}
