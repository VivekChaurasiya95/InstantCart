package kotlinx.datetime;

import j$.time.DateTimeException;
import j$.time.format.DateTimeFormatter;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\fJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lkotlinx/datetime/YearMonth;", "", "Ljava/io/Serializable;", "Ljava/io/ObjectInputStream;", "ois", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "", "writeReplace", "()Ljava/lang/Object;", "Companion", "kotlinx/datetime/y", "kotlinx-datetime"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g(with = kotlinx.datetime.serializers.l.class)
public final class YearMonth implements Comparable<YearMonth>, Serializable {

    @NotNull
    public static final y Companion = new y();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j$.time.YearMonth f88302a;

    public YearMonth(int i2, int i3) {
        try {
            j$.time.YearMonth yearMonthOf = j$.time.YearMonth.of(i2, i3);
            yearMonthOf.getClass();
            this.f88302a = yearMonthOf;
        } catch (DateTimeException e2) {
            com.google.gson.internal.c.q(e2);
            throw null;
        }
    }

    private final void readObject(ObjectInputStream ois) throws InvalidObjectException {
        throw new InvalidObjectException("kotlinx.datetime.YearMonth must be deserialized via kotlinx.datetime.Ser");
    }

    private final Object writeReplace() {
        return new Ser(11, this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(YearMonth yearMonth) {
        YearMonth yearMonth2 = yearMonth;
        yearMonth2.getClass();
        return this.f88302a.compareTo(yearMonth2.f88302a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof YearMonth) {
            return Intrinsics.e(this.f88302a, ((YearMonth) obj).f88302a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f88302a.hashCode();
    }

    public final String toString() {
        String str = ((DateTimeFormatter) z.f88430a.getF87262a()).format(this.f88302a);
        str.getClass();
        return str;
    }

    public YearMonth(j$.time.YearMonth yearMonth) {
        yearMonth.getClass();
        this.f88302a = yearMonth;
    }
}
