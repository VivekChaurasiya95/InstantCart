package kotlinx.datetime.internal.format.parser;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.ktor.client.engine.i f88391a;
    public final String b;

    public q(io.ktor.client.engine.i iVar, String str) {
        this.f88391a = iVar;
        this.b = str;
    }

    @Override // kotlinx.datetime.internal.format.parser.l
    public final Object a(b bVar, String str, int i2) {
        if (i2 >= str.length()) {
            return Integer.valueOf(i2);
        }
        final char cCharAt = str.charAt(i2);
        io.ktor.client.engine.i iVar = this.f88391a;
        if (cCharAt == '-') {
            iVar.invoke(bVar, Boolean.TRUE);
            return Integer.valueOf(i2 + 1);
        }
        if (cCharAt != '+') {
            return new g(i2, new Function0() { // from class: kotlinx.datetime.internal.format.parser.p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "Expected " + this.f88390a.b + " but got " + cCharAt;
                }
            });
        }
        iVar.invoke(bVar, Boolean.FALSE);
        return Integer.valueOf(i2 + 1);
    }

    public final String toString() {
        return this.b;
    }
}
