package com.google.android.gms.internal.time;

/* JADX INFO: loaded from: classes4.dex */
final class zzhj implements zzhi {
    private static final int zzc(StackTraceElement[] stackTraceElementArr, Class cls, int i2) {
        String name = cls.getName();
        boolean z = false;
        for (int i3 = 3; i3 < stackTraceElementArr.length; i3++) {
            if (stackTraceElementArr[i3].getClassName().equals(name)) {
                z = true;
            } else if (z) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.time.zzhi
    public final StackTraceElement zza(Class cls, int i2) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iZzc = zzc(stackTrace, cls, 3);
        if (iZzc != -1) {
            return stackTrace[iZzc];
        }
        return null;
    }

    @Override // com.google.android.gms.internal.time.zzhi
    public final StackTraceElement[] zzb(Class cls, int i2, int i3) {
        boolean z = true;
        if (i2 != -1 && i2 <= 0) {
            z = false;
        }
        zzhf.zzc(z, "maxDepth must be > 0 or -1");
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iZzc = zzc(stackTrace, cls, 3);
        if (iZzc == -1) {
            return new StackTraceElement[0];
        }
        int length = stackTrace.length - iZzc;
        if (i2 <= 0 || i2 >= length) {
            i2 = length;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i2];
        System.arraycopy(stackTrace, iZzc, stackTraceElementArr, 0, i2);
        return stackTraceElementArr;
    }
}
