package rx.internal.util;

import defpackage.w;
import java.io.PrintStream;
import rx.k;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f91063a;
    public static final int b;

    static {
        if (b.b) {
            f91063a = 16;
        }
        String property = System.getProperty("rx.ring-buffer.size");
        if (property != null) {
            try {
                f91063a = Integer.parseInt(property);
            } catch (Exception e2) {
                PrintStream printStream = System.err;
                StringBuilder sbV = w.v("Failed to set 'rx.buffer.size' with value ", property, " => ");
                sbV.append(e2.getMessage());
                printStream.println(sbV.toString());
            }
        }
        b = f91063a;
        new d(0);
        new d(1);
    }
}
