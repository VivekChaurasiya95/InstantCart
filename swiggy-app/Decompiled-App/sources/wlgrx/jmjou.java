package wlgrx;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class jmjou {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public final String f91170cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final Integer f91171irjuc;

    public jmjou(Integer num, String str) {
        this.f91171irjuc = num;
        this.f91170cqqlq = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jmjou)) {
            return false;
        }
        jmjou jmjouVar = (jmjou) obj;
        return Intrinsics.e(this.f91171irjuc, jmjouVar.f91171irjuc) && Intrinsics.e(this.f91170cqqlq, jmjouVar.f91170cqqlq);
    }

    public final int hashCode() {
        Integer num = this.f91171irjuc;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f91170cqqlq;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "B2BPGError(errorCode=" + this.f91171irjuc + ", message=" + ((Object) this.f91170cqqlq) + ')';
    }

    public /* synthetic */ jmjou(int i2) {
        this(null, null);
    }

    public jmjou() {
        this(0);
    }
}
