package kotlin.internal.jdk7;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class b extends kotlin.internal.b {
    @Override // kotlin.internal.b
    public final void a(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        Integer num = a.b;
        if (num == null || num.intValue() >= 19) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }

    @Override // kotlin.internal.b
    public final List b(Throwable th) {
        th.getClass();
        Integer num = a.b;
        if (num != null && num.intValue() < 19) {
            return super.b(th);
        }
        Throwable[] suppressed = th.getSuppressed();
        suppressed.getClass();
        List listAsList = Arrays.asList(suppressed);
        listAsList.getClass();
        return listAsList;
    }
}
