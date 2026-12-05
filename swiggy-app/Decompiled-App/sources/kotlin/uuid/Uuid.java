package kotlin.uuid;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.text.x;
import kotlin.u;
import kotlin.v;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00020\n2\n\u0010\t\u001a\u00060\u0007j\u0002`\bH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lkotlin/uuid/Uuid;", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "writeReplace", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "input", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Uuid implements Comparable<Uuid>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Uuid f87595c = new Uuid(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87596a;
    public final long b;

    public Uuid(long j2, long j3) {
        this.f87596a = j2;
        this.b = j3;
    }

    private final void readObject(ObjectInputStream input) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return a.c(this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Uuid uuid) {
        Uuid uuid2 = uuid;
        uuid2.getClass();
        long j2 = uuid2.f87596a;
        long j3 = this.f87596a;
        if (j3 != j2) {
            u uVar = v.b;
            return Long.compare(j3 ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
        }
        u uVar2 = v.b;
        return Long.compare(this.b ^ Long.MIN_VALUE, uuid2.b ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Uuid)) {
            return false;
        }
        Uuid uuid = (Uuid) obj;
        return this.f87596a == uuid.f87596a && this.b == uuid.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f87596a ^ this.b);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        a.b(this.f87596a, bArr, 0, 0, 4);
        bArr[8] = 45;
        a.b(this.f87596a, bArr, 9, 4, 6);
        bArr[13] = 45;
        a.b(this.f87596a, bArr, 14, 6, 8);
        bArr[18] = 45;
        a.b(this.b, bArr, 19, 0, 2);
        bArr[23] = 45;
        a.b(this.b, bArr, 24, 2, 8);
        return x.m(bArr);
    }
}
