package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0006\b\u0001\u0010\u0002 \u0001*\u0006\b\u0002\u0010\u0003 \u00012\u00060\u0004j\u0002`\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/Triple;", "A", "B", "C", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Triple<A, B, C> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f87271a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f87272c;

    public Triple(Object obj, Object obj2, Object obj3) {
        this.f87271a = obj;
        this.b = obj2;
        this.f87272c = obj3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Object getF87271a() {
        return this.f87271a;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Object getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Object getF87272c() {
        return this.f87272c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Triple)) {
            return false;
        }
        Triple triple = (Triple) obj;
        return Intrinsics.e(this.f87271a, triple.f87271a) && Intrinsics.e(this.b, triple.b) && Intrinsics.e(this.f87272c, triple.f87272c);
    }

    public final int hashCode() {
        Object obj = this.f87271a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f87272c;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.f87271a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        return androidx.camera.camera2.internal.l.s(sb, this.f87272c, ')');
    }
}
