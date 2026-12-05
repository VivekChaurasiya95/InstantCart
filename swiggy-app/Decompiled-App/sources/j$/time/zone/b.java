package j$.time.zone;

import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Comparable, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f87195e = 0;
    private static final long serialVersionUID = -6946044323557704546L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87196a;
    public final LocalDateTime b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ZoneOffset f87197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ZoneOffset f87198d;

    public b(long j2, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f87196a = j2;
        this.b = LocalDateTime.H(j2, 0, zoneOffset);
        this.f87197c = zoneOffset;
        this.f87198d = zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 2, this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f87196a, ((b) obj).f87196a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f87196a == bVar.f87196a && this.f87197c.equals(bVar.f87197c) && this.f87198d.equals(bVar.f87198d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f87198d.hashCode(), 16) ^ (this.b.hashCode() ^ this.f87197c.hashCode());
    }

    public final boolean p() {
        return this.f87198d.getTotalSeconds() > this.f87197c.getTotalSeconds();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Transition[");
        sb.append(p() ? "Gap" : "Overlap");
        sb.append(" at ");
        sb.append(this.b);
        sb.append(this.f87197c);
        sb.append(" to ");
        sb.append(this.f87198d);
        sb.append(']');
        return sb.toString();
    }

    public b(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f87196a = localDateTime.u(zoneOffset);
        this.b = localDateTime;
        this.f87197c = zoneOffset;
        this.f87198d = zoneOffset2;
    }
}
