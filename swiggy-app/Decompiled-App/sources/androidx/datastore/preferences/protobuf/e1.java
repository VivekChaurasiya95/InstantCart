package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class e1 {
    public abstract f1 a(Object obj);

    public final boolean b(int i2, l lVar, Object obj) throws InvalidProtocolBufferException {
        int i3 = lVar.b;
        j jVar = lVar.f10436a;
        int i4 = i3 >>> 3;
        int i5 = i3 & 7;
        if (i5 == 0) {
            lVar.w(0);
            ((f1) obj).c(i4 << 3, Long.valueOf(jVar.n()));
            return true;
        }
        if (i5 == 1) {
            lVar.w(1);
            ((f1) obj).c((i4 << 3) | 1, Long.valueOf(jVar.k()));
            return true;
        }
        if (i5 == 2) {
            ((f1) obj).c((i4 << 3) | 2, lVar.e());
            return true;
        }
        if (i5 != 3) {
            if (i5 == 4) {
                return false;
            }
            if (i5 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            lVar.w(5);
            ((f1) obj).c(5 | (i4 << 3), Integer.valueOf(jVar.j()));
            return true;
        }
        f1 f1Var = new f1(0, new int[8], new Object[8], true);
        int i6 = i4 << 3;
        int i7 = i6 | 4;
        int i8 = i2 + 1;
        if (i8 >= 100) {
            throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (lVar.a() != Integer.MAX_VALUE && b(i8, lVar, f1Var)) {
        }
        if (i7 != lVar.b) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
        if (f1Var.f10414e) {
            f1Var.f10414e = false;
        }
        ((f1) obj).c(i6 | 3, f1Var);
        return true;
    }
}
