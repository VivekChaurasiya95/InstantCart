package kotlinx.serialization.json.internal;

import androidx.compose.ui.node.w1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.d0;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88682a = 1;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f88683c;

    public t(kotlinx.serialization.json.i iVar, w1 w1Var) {
        this.f88683c = w1Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:21:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:25:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x009a  */
    /* JADX WARN: Code duplicated, block: B:27:0x009c  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0085 -> B:23:0x0089). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(kotlinx.serialization.json.internal.t r13, kotlin.b r14, kotlin.coroutines.jvm.internal.BaseContinuationImpl r15) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.t.a(kotlinx.serialization.json.internal.t, kotlin.b, kotlin.coroutines.jvm.internal.BaseContinuationImpl):java.lang.Object");
    }

    public void b(int i2, int i3) {
        int i4 = i3 + i2;
        char[] cArr = (char[]) this.f88683c;
        if (cArr.length <= i4) {
            int i5 = i2 * 2;
            if (i4 < i5) {
                i4 = i5;
            }
            this.f88683c = Arrays.copyOf(cArr, i4);
        }
    }

    public kotlinx.serialization.json.l c() {
        kotlinx.serialization.json.l zVar;
        w1 w1Var = (w1) this.f88683c;
        byte bW = w1Var.w();
        if (bW == 1) {
            return e(true);
        }
        if (bW == 0) {
            return e(false);
        }
        if (bW != 6) {
            if (bW == 8) {
                return d();
            }
            w1.q(w1Var, "Cannot read Json element because of unexpected ".concat(k.m(bW)), 0, null, 6);
            throw null;
        }
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 == 200) {
            zVar = (kotlinx.serialization.json.l) kotlin.a.a(new in.swiggy.dls.dodigitalmenu.databinding.f(new JsonTreeReader$readDeepRecursive$1(this, null)), Unit.f87273a);
        } else {
            byte bG = w1Var.g((byte) 6);
            if (w1Var.w() == 4) {
                w1.q(w1Var, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (w1Var.b()) {
                String strK = w1Var.k();
                w1Var.g((byte) 5);
                linkedHashMap.put(strK, c());
                bG = w1Var.f();
                if (bG != 4) {
                    if (bG == 7) {
                        break;
                    }
                    w1.q(w1Var, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bG == 6) {
                w1Var.g((byte) 7);
            } else if (bG == 4) {
                kotlin.jvm.internal.m.G(w1Var, "object");
                throw null;
            }
            zVar = new kotlinx.serialization.json.z(linkedHashMap);
        }
        this.b--;
        return zVar;
    }

    public kotlinx.serialization.json.d d() {
        w1 w1Var = (w1) this.f88683c;
        byte bF = w1Var.f();
        if (w1Var.w() == 4) {
            w1.q(w1Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (w1Var.b()) {
            arrayList.add(c());
            bF = w1Var.f();
            if (bF != 4) {
                boolean z = bF == 9;
                int i2 = w1Var.b;
                if (!z) {
                    w1.q(w1Var, "Expected end of the array or comma", i2, null, 4);
                    throw null;
                }
            }
        }
        if (bF == 8) {
            w1Var.g((byte) 9);
        } else if (bF == 4) {
            kotlin.jvm.internal.m.G(w1Var, "array");
            throw null;
        }
        return new kotlinx.serialization.json.d(arrayList);
    }

    public d0 e(boolean z) {
        w1 w1Var = (w1) this.f88683c;
        String strL = !z ? w1Var.l() : w1Var.k();
        return (z || !Intrinsics.e(strL, "null")) ? new kotlinx.serialization.json.t(strL, z, null) : kotlinx.serialization.json.w.INSTANCE;
    }

    public void f() {
        d dVar = d.f88649c;
        char[] cArr = (char[]) this.f88683c;
        dVar.getClass();
        cArr.getClass();
        synchronized (dVar) {
            int i2 = dVar.b;
            if (cArr.length + i2 < c.f88648a) {
                dVar.b = i2 + cArr.length;
                dVar.f88650a.addLast(cArr);
            }
        }
    }

    public void g(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        b(this.b, length);
        str.getChars(0, str.length(), (char[]) this.f88683c, this.b);
        this.b += length;
    }

    public String toString() {
        switch (this.f88682a) {
            case 1:
                return new String((char[]) this.f88683c, 0, this.b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ t() {
    }
}
