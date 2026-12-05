package androidx.compose.ui.focus;

import androidx.collection.q0;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.y1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FocusInvalidationManager$scheduleInvalidation$1 extends FunctionReferenceImpl implements Function0<Unit> {
    /* JADX WARN: Code duplicated, block: B:16:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x005a A[LOOP:0: B:7:0x0023->B:17:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0116 A[LOOP:4: B:56:0x00e6->B:66:0x0116, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x0119 A[EDGE_INSN: B:74:0x0119->B:67:0x0119 BREAK  A[LOOP:0: B:7:0x0023->B:17:0x005a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0119 A[EDGE_INSN: B:92:0x0119->B:67:0x0119 BREAK  A[LOOP:4: B:56:0x00e6->B:66:0x0116], SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        c1 c1Var;
        h hVar = (h) this.receiver;
        q0 q0Var = hVar.f6959c;
        q0 q0Var2 = hVar.f6960d;
        m mVar = hVar.f6958a;
        z zVarI = mVar.i();
        if (zVarI == null) {
            Object[] objArr = q0Var2.b;
            long[] jArr = q0Var2.f2188a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j2 = jArr[i2];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((j2 & 255) < 128) {
                                ((f) objArr[(i2 << 3) + i4]).O(FocusStateImpl.Inactive);
                            }
                            j2 >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        }
                        if (i2 != length) {
                            break;
                        }
                        i2++;
                    }
                }
            }
        } else if (zVarI.n) {
            if (q0Var.c(zVarI)) {
                zVarI.g1();
            }
            FocusStateImpl focusStateImplF1 = zVarI.f1();
            if (!zVarI.f7911a.n) {
                androidx.compose.ui.internal.a.c("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.p pVar = zVarI.f7911a;
            androidx.compose.ui.node.f0 f0VarJ = androidx.compose.ui.node.k.j(zVarI);
            int i5 = 0;
            while (f0VarJ != null) {
                if ((((androidx.compose.ui.p) f0VarJ.G.f7783g).f7913d & 5120) != 0) {
                    while (pVar != null) {
                        int i6 = pVar.f7912c;
                        if ((i6 & 5120) != 0) {
                            if ((i6 & 1024) != 0) {
                                i5++;
                            }
                            if ((pVar instanceof f) && q0Var2.c(pVar)) {
                                if (i5 <= 1) {
                                    ((f) pVar).O(focusStateImplF1);
                                } else {
                                    ((f) pVar).O(FocusStateImpl.ActiveParent);
                                }
                                q0Var2.l(pVar);
                            }
                        }
                        pVar = pVar.f7914e;
                    }
                }
                f0VarJ = f0VarJ.v();
                pVar = (f0VarJ == null || (c1Var = f0VarJ.G) == null) ? null : (y1) c1Var.f7782f;
            }
            Object[] objArr2 = q0Var2.b;
            long[] jArr2 = q0Var2.f2188a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i7 = 0;
                while (true) {
                    long j3 = jArr2[i7];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i7 != length2) {
                            break;
                            break;
                        }
                        i7++;
                    } else {
                        int i8 = 8 - ((~(i7 - length2)) >>> 31);
                        for (int i9 = 0; i9 < i8; i9++) {
                            if ((j3 & 255) < 128) {
                                ((f) objArr2[(i7 << 3) + i9]).O(FocusStateImpl.Inactive);
                            }
                            j3 >>= 8;
                        }
                        if (i8 != 8) {
                            break;
                        }
                        if (i7 != length2) {
                            break;
                        }
                        i7++;
                    }
                }
            }
        }
        if (mVar.i() == null || mVar.f6964c.f1() == FocusStateImpl.Inactive) {
            mVar.f();
        }
        q0Var.b();
        q0Var2.b();
        hVar.f6961e = false;
        return Unit.f87273a;
    }
}
