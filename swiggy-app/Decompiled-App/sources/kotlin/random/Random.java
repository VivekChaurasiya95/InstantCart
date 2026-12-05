package kotlin.random;

import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Random {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Default f87473a = new Default(null);
    public static final a b;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001\u000fJ\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00020\n2\n\u0010\t\u001a\u00060\u0007j\u0002`\bH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlin/random/Random$Default;", "Lkotlin/random/Random;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "writeReplace", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "input", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "defaultRandom", "Lkotlin/random/Random;", "Serialized", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Default extends Random implements Serializable {

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/random/Random$Default$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "readResolve", "()Ljava/lang/Object;", "", "serialVersionUID", "J", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Serialized implements Serializable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final Serialized f87474a = new Serialized();
            private static final long serialVersionUID = 0;

            private final Object readResolve() {
                return Random.f87473a;
            }
        }

        public Default(DefaultConstructorMarker defaultConstructorMarker) {
        }

        private final void readObject(ObjectInputStream input) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final Object writeReplace() {
            return Serialized.f87474a;
        }

        @Override // kotlin.random.Random
        public final int a(int i2) {
            return Random.b.a(i2);
        }

        @Override // kotlin.random.Random
        public final int b() {
            return Random.b.b();
        }

        @Override // kotlin.random.Random
        public final int c(int i2) {
            return Random.b.c(i2);
        }

        @Override // kotlin.random.Random
        public final int d(int i2, int i3) {
            return Random.b.d(i2, i3);
        }

        @Override // kotlin.random.Random
        public final long e() {
            return Random.b.e();
        }

        @Override // kotlin.random.Random
        public final long f(long j2) {
            throw null;
        }

        @Override // kotlin.random.Random
        public final long g(long j2, long j3) {
            return Random.b.g(j2, j3);
        }

        public final float h() {
            return Random.b.h().nextFloat();
        }
    }

    static {
        Integer num = kotlin.internal.jdk8.a.b;
        b = (num == null || num.intValue() >= 34) ? new kotlin.random.jdk8.a() : new b();
    }

    public abstract int a(int i2);

    public int b() {
        return a(32);
    }

    public int c(int i2) {
        return d(0, i2);
    }

    public int d(int i2, int i3) {
        int iB;
        int i4;
        int iA;
        h.q(i2, i3);
        int i5 = i3 - i2;
        if (i5 > 0 || i5 == Integer.MIN_VALUE) {
            if (((-i5) & i5) == i5) {
                iA = a(h.t(i5));
            } else {
                do {
                    iB = b() >>> 1;
                    i4 = iB % i5;
                } while ((i5 - 1) + (iB - i4) < 0);
                iA = i4;
            }
            return i2 + iA;
        }
        while (true) {
            int iB2 = b();
            if (i2 <= iB2 && iB2 < i3) {
                return iB2;
            }
        }
    }

    public long e() {
        return (((long) b()) << 32) + ((long) b());
    }

    public long f(long j2) {
        return g(0L, j2);
    }

    public long g(long j2, long j3) {
        long jE;
        long j4;
        long jA;
        int iB;
        h.r(j2, j3);
        long j5 = j3 - j2;
        if (j5 > 0) {
            if (((-j5) & j5) == j5) {
                int i2 = (int) j5;
                int i3 = (int) (j5 >>> 32);
                if (i2 != 0) {
                    iB = a(h.t(i2));
                } else if (i3 == 1) {
                    iB = b();
                } else {
                    jA = (((long) a(h.t(i3))) << 32) + (((long) b()) & 4294967295L);
                }
                jA = ((long) iB) & 4294967295L;
            } else {
                do {
                    jE = e() >>> 1;
                    j4 = jE % j5;
                } while ((j5 - 1) + (jE - j4) < 0);
                jA = j4;
            }
            return j2 + jA;
        }
        while (true) {
            long jE2 = e();
            if (j2 <= jE2 && jE2 < j3) {
                return jE2;
            }
        }
    }
}
