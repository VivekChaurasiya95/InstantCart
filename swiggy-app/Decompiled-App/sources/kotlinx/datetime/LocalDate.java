package kotlinx.datetime;

import j$.time.DateTimeException;
import j$.time.chrono.ChronoLocalDate;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0002\f\rJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lkotlinx/datetime/LocalDate;", "", "Ljava/io/Serializable;", "Ljava/io/ObjectInputStream;", "ois", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "", "writeReplace", "()Ljava/lang/Object;", "Companion", "kotlinx/datetime/m", "kotlinx/datetime/n", "kotlinx-datetime"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g(with = kotlinx.datetime.serializers.e.class)
public final class LocalDate implements Comparable<LocalDate>, Serializable {

    @NotNull
    public static final m Companion = new m();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j$.time.LocalDate f88297a;

    static {
        j$.time.LocalDate localDate = j$.time.LocalDate.MIN;
        localDate.getClass();
        new LocalDate(localDate);
        j$.time.LocalDate localDate2 = j$.time.LocalDate.MAX;
        localDate2.getClass();
        new LocalDate(localDate2);
    }

    public LocalDate(int i2, int i3, int i4) {
        try {
            j$.time.LocalDate localDateOf = j$.time.LocalDate.of(i2, i3, i4);
            localDateOf.getClass();
            this.f88297a = localDateOf;
        } catch (DateTimeException e2) {
            com.google.gson.internal.c.q(e2);
            throw null;
        }
    }

    private final void readObject(ObjectInputStream ois) throws InvalidObjectException {
        throw new InvalidObjectException("kotlinx.datetime.LocalDate must be deserialized via kotlinx.datetime.Ser");
    }

    private final Object writeReplace() {
        return new Ser(2, this);
    }

    public final Month a() {
        j$.time.Month month = this.f88297a.getMonth();
        month.getClass();
        month.getClass();
        return (Month) Month.getEntries().get(month.getValue() - 1);
    }

    @Override // java.lang.Comparable
    public final int compareTo(LocalDate localDate) {
        LocalDate localDate2 = localDate;
        localDate2.getClass();
        return this.f88297a.compareTo((ChronoLocalDate) localDate2.f88297a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDate) {
            return Intrinsics.e(this.f88297a, ((LocalDate) obj).f88297a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88297a.hashCode();
    }

    public final String toString() {
        String string = this.f88297a.toString();
        string.getClass();
        return string;
    }

    public LocalDate(j$.time.LocalDate localDate) {
        localDate.getClass();
        this.f88297a = localDate;
    }
}
