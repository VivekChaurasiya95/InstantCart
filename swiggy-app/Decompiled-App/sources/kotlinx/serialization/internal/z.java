package kotlinx.serialization.internal;

import kotlin.jvm.functions.Function2;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public final class z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long[] f88591e = new long[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SerialDescriptor f88592a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f88593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f88594d;

    public z(SerialDescriptor serialDescriptor, Function2 function2) {
        serialDescriptor.getClass();
        this.f88592a = serialDescriptor;
        this.b = function2;
        int iE = serialDescriptor.e();
        if (iE <= 64) {
            this.f88593c = iE != 64 ? (-1) << iE : 0L;
            this.f88594d = f88591e;
            return;
        }
        this.f88593c = 0L;
        int i2 = (iE - 1) >>> 6;
        long[] jArr = new long[i2];
        if ((iE & 63) != 0) {
            jArr[i2 - 1] = (-1) << iE;
        }
        this.f88594d = jArr;
    }
}
