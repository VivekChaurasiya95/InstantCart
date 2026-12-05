package io.ktor.util.date;

import androidx.camera.camera2.internal.l;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@g
public final class d implements Comparable<d> {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Lazy[] f86261j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86262a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeekDay f86264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f86265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f86266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Month f86267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f86268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f86269i;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f86261j = new Lazy[]{null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.klytics.transformer.b(28)), null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.klytics.transformer.b(29)), null, null};
        a.a(0L);
    }

    public /* synthetic */ d(int i2, int i3, int i4, int i5, WeekDay weekDay, int i6, int i7, Month month, int i8, long j2) {
        if (511 != (i2 & 511)) {
            a2.b(i2, 511, b.f86260a.getDescriptor());
            throw null;
        }
        this.f86262a = i3;
        this.b = i4;
        this.f86263c = i5;
        this.f86264d = weekDay;
        this.f86265e = i6;
        this.f86266f = i7;
        this.f86267g = month;
        this.f86268h = i8;
        this.f86269i = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(d dVar) {
        d dVar2 = dVar;
        dVar2.getClass();
        return Intrinsics.g(this.f86269i, dVar2.f86269i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f86262a == dVar.f86262a && this.b == dVar.b && this.f86263c == dVar.f86263c && this.f86264d == dVar.f86264d && this.f86265e == dVar.f86265e && this.f86266f == dVar.f86266f && this.f86267g == dVar.f86267g && this.f86268h == dVar.f86268h && this.f86269i == dVar.f86269i;
    }

    public final int hashCode() {
        return Long.hashCode(this.f86269i) + l.b(this.f86268h, (this.f86267g.hashCode() + l.b(this.f86266f, l.b(this.f86265e, (this.f86264d.hashCode() + l.b(this.f86263c, l.b(this.b, Integer.hashCode(this.f86262a) * 31, 31), 31)) * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GMTDate(seconds=");
        sb.append(this.f86262a);
        sb.append(", minutes=");
        sb.append(this.b);
        sb.append(", hours=");
        sb.append(this.f86263c);
        sb.append(", dayOfWeek=");
        sb.append(this.f86264d);
        sb.append(", dayOfMonth=");
        sb.append(this.f86265e);
        sb.append(", dayOfYear=");
        sb.append(this.f86266f);
        sb.append(", month=");
        sb.append(this.f86267g);
        sb.append(", year=");
        sb.append(this.f86268h);
        sb.append(", timestamp=");
        return androidx.activity.a.n(sb, this.f86269i, ')');
    }

    public d(int i2, int i3, int i4, WeekDay weekDay, int i5, int i6, Month month, int i7, long j2) {
        weekDay.getClass();
        month.getClass();
        this.f86262a = i2;
        this.b = i3;
        this.f86263c = i4;
        this.f86264d = weekDay;
        this.f86265e = i5;
        this.f86266f = i6;
        this.f86267g = month;
        this.f86268h = i7;
        this.f86269i = j2;
    }
}
