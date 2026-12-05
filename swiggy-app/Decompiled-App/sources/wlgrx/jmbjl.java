package wlgrx;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class jmbjl {

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public final jmjou f91167chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public final qwsnv f91168cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final rmqfk f91169irjuc;

    public /* synthetic */ jmbjl(rmqfk rmqfkVar, qwsnv qwsnvVar, jmjou jmjouVar, int i2) {
        this((i2 & 1) != 0 ? null : rmqfkVar, (i2 & 2) != 0 ? null : qwsnvVar, (i2 & 4) != 0 ? null : jmjouVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jmbjl)) {
            return false;
        }
        jmbjl jmbjlVar = (jmbjl) obj;
        return Intrinsics.e(this.f91169irjuc, jmbjlVar.f91169irjuc) && Intrinsics.e(this.f91168cqqlq, jmbjlVar.f91168cqqlq) && Intrinsics.e(this.f91167chmha, jmbjlVar.f91167chmha);
    }

    public final int hashCode() {
        rmqfk rmqfkVar = this.f91169irjuc;
        int iHashCode = (rmqfkVar == null ? 0 : rmqfkVar.hashCode()) * 31;
        qwsnv qwsnvVar = this.f91168cqqlq;
        int iHashCode2 = (iHashCode + (qwsnvVar == null ? 0 : qwsnvVar.hashCode())) * 31;
        jmjou jmjouVar = this.f91167chmha;
        return iHashCode2 + (jmjouVar != null ? jmjouVar.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "B2BPGResponseWrapper(b2BPGResponse=" + this.f91169irjuc + ", screenData=" + this.f91168cqqlq + ", error=" + this.f91167chmha + ')';
    }

    public jmbjl(rmqfk rmqfkVar, qwsnv qwsnvVar, jmjou jmjouVar) {
        this.f91169irjuc = rmqfkVar;
        this.f91168cqqlq = qwsnvVar;
        this.f91167chmha = jmjouVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jmbjl() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 7);
    }
}
