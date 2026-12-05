package kotlin.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u0001\rJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00020\n2\n\u0010\t\u001a\u00060\u0007j\u0002`\bH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lkotlin/time/Instant;", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "writeReplace", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "input", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "kotlin/jvm/internal/m", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Instant implements Comparable<Instant>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Instant f87569c = new Instant(-31557014167219200L, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Instant f87570d = new Instant(31556889864403199L, 999999999);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87571a;
    public final int b;

    public Instant(long j2, int i2) {
        this.f87571a = j2;
        this.b = i2;
        if (-31557014167219200L > j2 || j2 >= 31556889864403200L) {
            com.google.gson.internal.c.t("Instant exceeds minimum or maximum instant");
            throw null;
        }
    }

    private final void readObject(ObjectInputStream input) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return l.a(this);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(Instant instant) {
        instant.getClass();
        int iG = Intrinsics.g(this.f87571a, instant.f87571a);
        return iG != 0 ? iG : Intrinsics.f(this.b, instant.b);
    }

    public final Instant b(long j2) {
        e eVar = f.b;
        long jK = f.k(j2, DurationUnit.SECONDS);
        int iG = f.g(j2);
        if (jK == 0 && iG == 0) {
            return this;
        }
        long j3 = this.f87571a;
        long j4 = j3 + jK;
        if ((j3 ^ j4) >= 0 || (jK ^ j3) < 0) {
            return kotlin.jvm.internal.m.p(j4, this.b + iG);
        }
        return j2 > 0 ? f87570d : f87569c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) obj;
        return this.f87571a == instant.f87571a && this.b == instant.b;
    }

    public final int hashCode() {
        return (this.b * 51) + Long.hashCode(this.f87571a);
    }

    public final String toString() {
        return m.a(this);
    }
}
