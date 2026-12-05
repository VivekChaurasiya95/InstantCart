package kotlinx.datetime;

import j$.time.DateTimeException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lkotlinx/datetime/LocalTime;", "", "Ljava/io/Serializable;", "Ljava/io/ObjectInputStream;", "ois", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "", "writeReplace", "()Ljava/lang/Object;", "Companion", "kotlinx/datetime/r", "kotlinx-datetime"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g(with = kotlinx.datetime.serializers.g.class)
public final class LocalTime implements Comparable<LocalTime>, Serializable {

    @NotNull
    public static final r Companion = new r();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j$.time.LocalTime f88299a;

    static {
        j$.time.LocalTime localTime = j$.time.LocalTime.MIN;
        localTime.getClass();
        new LocalTime(localTime);
        j$.time.LocalTime localTime2 = j$.time.LocalTime.MAX;
        localTime2.getClass();
        new LocalTime(localTime2);
    }

    public LocalTime(int i2, int i3, int i4, int i5) {
        try {
            j$.time.LocalTime localTimeOf = j$.time.LocalTime.of(i2, i3, i4, i5);
            localTimeOf.getClass();
            this.f88299a = localTimeOf;
        } catch (DateTimeException e2) {
            com.google.gson.internal.c.q(e2);
            throw null;
        }
    }

    private final void readObject(ObjectInputStream ois) throws InvalidObjectException {
        throw new InvalidObjectException("kotlinx.datetime.LocalTime must be deserialized via kotlinx.datetime.Ser");
    }

    private final Object writeReplace() {
        return new Ser(3, this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(LocalTime localTime) {
        LocalTime localTime2 = localTime;
        localTime2.getClass();
        return this.f88299a.compareTo(localTime2.f88299a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalTime) {
            return Intrinsics.e(this.f88299a, ((LocalTime) obj).f88299a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88299a.hashCode();
    }

    public final String toString() {
        String string = this.f88299a.toString();
        string.getClass();
        return string;
    }

    public LocalTime(j$.time.LocalTime localTime) {
        localTime.getClass();
        this.f88299a = localTime;
    }
}
