package androidx.compose.ui.text;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f8395a;
    public static final /* synthetic */ int b = 0;

    static {
        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
        f8395a = androidx.compose.ui.unit.o.f8739c;
    }

    public static final c0 a(c0 c0Var, int i2, int i3, long j2, androidx.compose.ui.text.style.p pVar, f0 f0Var, androidx.compose.ui.text.style.i iVar, int i4, int i5, androidx.compose.ui.text.style.r rVar) {
        long j3;
        int i6 = i2;
        int i7 = i3;
        long j4 = j2;
        androidx.compose.ui.text.style.p pVar2 = pVar;
        f0 f0Var2 = f0Var;
        androidx.compose.ui.text.style.i iVar2 = iVar;
        int i8 = i4;
        int i9 = i5;
        androidx.compose.ui.text.style.r rVar2 = rVar;
        if (i6 == 0 || i6 == c0Var.f8384a) {
            androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
            if ((j4 & 1095216660480L) == 0) {
                j3 = 0;
            } else {
                j3 = 0;
                if (androidx.compose.ui.unit.o.a(j4, c0Var.f8385c)) {
                }
            }
            if ((pVar2 == null || pVar2.equals(c0Var.f8386d)) && ((i7 == 0 || i7 == c0Var.b) && ((f0Var2 == null || f0Var2.equals(c0Var.f8387e)) && ((iVar2 == null || iVar2.equals(c0Var.f8388f)) && ((i8 == 0 || i8 == c0Var.f8389g) && ((i9 == 0 || i9 == c0Var.f8390h) && (rVar2 == null || rVar2.equals(c0Var.f8391i)))))))) {
                return c0Var;
            }
        } else {
            j3 = 0;
        }
        androidx.compose.ui.unit.p[] pVarArr2 = androidx.compose.ui.unit.o.b;
        if ((j4 & 1095216660480L) == j3) {
            j4 = c0Var.f8385c;
        }
        if (pVar2 == null) {
            pVar2 = c0Var.f8386d;
        }
        if (i6 == 0) {
            i6 = c0Var.f8384a;
        }
        if (i7 == 0) {
            i7 = c0Var.b;
        }
        f0 f0Var3 = c0Var.f8387e;
        if (f0Var3 != null && f0Var2 == null) {
            f0Var2 = f0Var3;
        }
        if (iVar2 == null) {
            iVar2 = c0Var.f8388f;
        }
        if (i8 == 0) {
            i8 = c0Var.f8389g;
        }
        if (i9 == 0) {
            i9 = c0Var.f8390h;
        }
        if (rVar2 == null) {
            rVar2 = c0Var.f8391i;
        }
        return new c0(i6, i7, j4, pVar2, f0Var2, iVar2, i8, i9, rVar2);
    }
}
