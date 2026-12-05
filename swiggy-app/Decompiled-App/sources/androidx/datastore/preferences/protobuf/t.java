package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f10475c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a1 f10476a = a1.f();
    public boolean b;

    static {
        new t(0);
    }

    public t(int i2) {
        a();
        a();
    }

    public static void b(m mVar, WireFormat$FieldType wireFormat$FieldType, int i2, Object obj) {
        if (wireFormat$FieldType == WireFormat$FieldType.GROUP) {
            mVar.B(i2, 3);
            ((a) obj).b(mVar);
            mVar.B(i2, 4);
        }
        mVar.B(i2, wireFormat$FieldType.getWireType());
        switch (s.b[wireFormat$FieldType.ordinal()]) {
            case 1:
                mVar.u(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 2:
                mVar.s(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 3:
                mVar.F(((Long) obj).longValue());
                break;
            case 4:
                mVar.F(((Long) obj).longValue());
                break;
            case 5:
                mVar.w(((Integer) obj).intValue());
                break;
            case 6:
                mVar.u(((Long) obj).longValue());
                break;
            case 7:
                mVar.s(((Integer) obj).intValue());
                break;
            case 8:
                mVar.m(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 9:
                ((a) obj).b(mVar);
                break;
            case 10:
                a aVar = (a) obj;
                mVar.D(((z) aVar).a(null));
                aVar.b(mVar);
                break;
            case 11:
                if (!(obj instanceof ByteString)) {
                    mVar.A((String) obj);
                } else {
                    mVar.q((ByteString) obj);
                }
                break;
            case 12:
                if (!(obj instanceof ByteString)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    mVar.D(length);
                    mVar.n(bArr, 0, length);
                } else {
                    mVar.q((ByteString) obj);
                }
                break;
            case 13:
                mVar.D(((Integer) obj).intValue());
                break;
            case 14:
                mVar.s(((Integer) obj).intValue());
                break;
            case 15:
                mVar.u(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                mVar.D((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                mVar.F((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 18:
                mVar.w(((Integer) obj).intValue());
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        a1 a1Var = this.f10476a;
        int size = a1Var.f10394a.size();
        for (int i2 = 0; i2 < size; i2++) {
            Map.Entry entryC = a1Var.c(i2);
            if (entryC.getValue() instanceof z) {
                z zVar = (z) entryC.getValue();
                zVar.getClass();
                v0 v0Var = v0.f10478c;
                v0Var.getClass();
                v0Var.a(zVar.getClass()).c(zVar);
                zVar.h();
            }
        }
        if (!a1Var.f10395c) {
            if (a1Var.f10394a.size() > 0) {
                a1Var.c(0).getKey().getClass();
                defpackage.e.c();
                return;
            } else {
                Iterator it = a1Var.d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    defpackage.e.c();
                    return;
                }
            }
        }
        if (!a1Var.f10395c) {
            a1Var.b = a1Var.b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(a1Var.b);
            a1Var.f10397e = a1Var.f10397e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(a1Var.f10397e);
            a1Var.f10395c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        t tVar = new t();
        a1 a1Var = this.f10476a;
        if (a1Var.f10394a.size() > 0) {
            Map.Entry entryC = a1Var.c(0);
            androidx.activity.a.z(entryC.getKey());
            entryC.getValue();
            throw null;
        }
        Iterator it = a1Var.d().iterator();
        if (!it.hasNext()) {
            return tVar;
        }
        Map.Entry entry = (Map.Entry) it.next();
        androidx.activity.a.z(entry.getKey());
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return this.f10476a.equals(((t) obj).f10476a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10476a.hashCode();
    }

    public t() {
    }
}
