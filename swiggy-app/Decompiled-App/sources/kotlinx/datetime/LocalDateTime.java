package kotlinx.datetime;

import j$.time.chrono.ChronoLocalDateTime;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0002\f\rJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lkotlinx/datetime/LocalDateTime;", "", "Ljava/io/Serializable;", "Ljava/io/ObjectInputStream;", "ois", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "", "writeReplace", "()Ljava/lang/Object;", "Companion", "kotlinx/datetime/p", "kotlinx/datetime/q", "kotlinx-datetime"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g(with = kotlinx.datetime.serializers.f.class)
public final class LocalDateTime implements Comparable<LocalDateTime>, Serializable {

    @NotNull
    public static final p Companion = new p();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j$.time.LocalDateTime f88298a;

    static {
        j$.time.LocalDateTime localDateTime = j$.time.LocalDateTime.MIN;
        localDateTime.getClass();
        new LocalDateTime(localDateTime);
        j$.time.LocalDateTime localDateTime2 = j$.time.LocalDateTime.MAX;
        localDateTime2.getClass();
        new LocalDateTime(localDateTime2);
    }

    public LocalDateTime(LocalDate localDate, LocalTime localTime) {
        j$.time.LocalDateTime localDateTimeOf = j$.time.LocalDateTime.of(localDate.f88297a, localTime.f88299a);
        localDateTimeOf.getClass();
        this.f88298a = localDateTimeOf;
    }

    private final void readObject(ObjectInputStream ois) throws InvalidObjectException {
        throw new InvalidObjectException("kotlinx.datetime.LocalDateTime must be deserialized via kotlinx.datetime.Ser");
    }

    private final Object writeReplace() {
        return new Ser(4, this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(LocalDateTime localDateTime) {
        LocalDateTime localDateTime2 = localDateTime;
        localDateTime2.getClass();
        return this.f88298a.compareTo((ChronoLocalDateTime<?>) localDateTime2.f88298a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            return Intrinsics.e(this.f88298a, ((LocalDateTime) obj).f88298a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88298a.hashCode();
    }

    public final String toString() {
        String string = this.f88298a.toString();
        string.getClass();
        return string;
    }

    public LocalDateTime(j$.time.LocalDateTime localDateTime) {
        localDateTime.getClass();
        this.f88298a = localDateTime;
    }
}
