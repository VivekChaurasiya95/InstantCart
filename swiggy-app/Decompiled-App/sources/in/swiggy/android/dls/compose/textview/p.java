package in.swiggy.android.dls.compose.textview;

import androidx.compose.foundation.text.d1;
import androidx.compose.runtime.i0;
import androidx.compose.ui.text.s0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.textview.y;
import java.util.Locale;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.textview.q f44641a;
    public final /* synthetic */ boolean b;

    public p(in.swiggy.android.dls.textview.q qVar, boolean z) {
        this.f44641a = qVar;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:42:0x0107  */
    /* JADX WARN: Code duplicated, block: B:49:0x014b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0152  */
    /* JADX WARN: Code duplicated, block: B:52:0x0158  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x0158, please report this as an issue */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2;
        i0 i0Var;
        String upperCase;
        y yVar;
        androidx.compose.ui.text.d dVar;
        int i3;
        int i4;
        int i5;
        a aVar = (a) obj;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
        int iIntValue = ((Number) obj3).intValue();
        aVar.getClass();
        androidx.compose.ui.text.d dVar2 = aVar.f44532a;
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? ((i0) mVar).g(aVar) : ((i0) mVar).i(aVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18) {
            i0 i0Var2 = (i0) mVar;
            if (i0Var2.I()) {
                i0Var2.c0();
            } else {
                i2 = 0;
                for (in.swiggy.android.dls.textview.p pVar : this.f44641a.f45221a) {
                    i0Var = (i0) mVar;
                    i0Var.j0(104551514);
                    if (pVar instanceof in.swiggy.android.dls.textview.o) {
                        if (this.b) {
                            upperCase = ((in.swiggy.android.dls.textview.o) pVar).f45220a.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                        } else {
                            upperCase = ((in.swiggy.android.dls.textview.o) pVar).f45220a;
                        }
                        yVar = ((in.swiggy.android.dls.textview.o) pVar).b;
                        if (yVar != null) {
                            TextStyleV2 textStyleV2 = yVar.f45227a;
                            TextColor textColor = yVar.b;
                            i0Var.j0(-153655293);
                            int iD = aVar.d(textStyleV2, textColor, i0Var, 512 | (((4096 | ((iIntValue << 9) & 7168)) >> 3) & 896));
                            i0Var.j0(-4381242);
                            dVar = new androidx.compose.ui.text.d();
                            i3 = o.f44640a[yVar.f45228c.ordinal()];
                            if (i3 != 1) {
                                i4 = dVar.i(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8661d, null, 61439));
                                try {
                                    dVar.c(upperCase);
                                    dVar.f(i4);
                                } catch (Throwable th) {
                                    dVar.f(i4);
                                    throw th;
                                }
                            } else if (i3 != 2) {
                                i5 = dVar.i(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61439));
                                try {
                                    dVar.c(upperCase);
                                    dVar.f(i5);
                                } catch (Throwable th2) {
                                    dVar.f(i5);
                                    throw th2;
                                }
                            } else {
                                if (i3 == 3) {
                                    androidx.work.impl.model.p.j();
                                    return null;
                                }
                                dVar.c(upperCase);
                            }
                            dVar2.b(dVar.j());
                            i0Var.s(false);
                            dVar2.f(iD);
                            i0Var.s(false);
                        } else {
                            upperCase.getClass();
                            dVar2.c(upperCase);
                        }
                    } else {
                        if (pVar instanceof in.swiggy.android.dls.textview.n) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        d1.a(dVar2, "image_" + i2, "[image]");
                        i2++;
                    }
                    i0Var.s(false);
                }
            }
        } else {
            i2 = 0;
            while (r5.hasNext()) {
                i0Var = (i0) mVar;
                i0Var.j0(104551514);
                if (pVar instanceof in.swiggy.android.dls.textview.o) {
                    if (this.b) {
                        upperCase = ((in.swiggy.android.dls.textview.o) pVar).f45220a.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                    } else {
                        upperCase = ((in.swiggy.android.dls.textview.o) pVar).f45220a;
                    }
                    yVar = ((in.swiggy.android.dls.textview.o) pVar).b;
                    if (yVar != null) {
                        TextStyleV2 textStyleV3 = yVar.f45227a;
                        TextColor textColor2 = yVar.b;
                        i0Var.j0(-153655293);
                        int iD2 = aVar.d(textStyleV3, textColor2, i0Var, 512 | (((4096 | ((iIntValue << 9) & 7168)) >> 3) & 896));
                        i0Var.j0(-4381242);
                        dVar = new androidx.compose.ui.text.d();
                        i3 = o.f44640a[yVar.f45228c.ordinal()];
                        if (i3 != 1) {
                            i4 = dVar.i(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8661d, null, 61439));
                            dVar.c(upperCase);
                            dVar.f(i4);
                        } else if (i3 != 2) {
                            i5 = dVar.i(new s0(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, androidx.compose.ui.text.style.k.f8660c, null, 61439));
                            dVar.c(upperCase);
                            dVar.f(i5);
                        } else {
                            if (i3 == 3) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            dVar.c(upperCase);
                        }
                        dVar2.b(dVar.j());
                        i0Var.s(false);
                        dVar2.f(iD2);
                        i0Var.s(false);
                    } else {
                        upperCase.getClass();
                        dVar2.c(upperCase);
                    }
                } else {
                    if (pVar instanceof in.swiggy.android.dls.textview.n) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    d1.a(dVar2, "image_" + i2, "[image]");
                    i2++;
                }
                i0Var.s(false);
            }
        }
        return Unit.f87273a;
    }
}
