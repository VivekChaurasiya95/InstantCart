package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AbstractClickableNode$focusableNode$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    /* JADX WARN: Code duplicated, block: B:20:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005e A[LOOP:0: B:11:0x001e->B:21:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0061 A[EDGE_INSN: B:28:0x0061->B:22:0x0061 BREAK  A[LOOP:0: B:11:0x001e->B:21:0x005e], SYNTHETIC] */
    public final void e(boolean z) {
        c cVar = (c) this.receiver;
        androidx.collection.e0 e0Var = cVar.D;
        if (z) {
            cVar.k1();
            return;
        }
        if (cVar.q != null) {
            Object[] objArr = e0Var.f2119c;
            long[] jArr = e0Var.f2118a;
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
                            if ((255 & j2) < 128) {
                                kotlinx.coroutines.n.w(cVar.O0(), null, null, new AbstractClickableNode$onFocusChange$1$1(cVar, (androidx.compose.foundation.interaction.n) objArr[(i2 << 3) + i4], null), 3);
                            }
                            j2 >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            androidx.compose.foundation.interaction.n nVar = cVar.F;
            if (nVar != null) {
                kotlinx.coroutines.n.w(cVar.O0(), null, null, new AbstractClickableNode$onFocusChange$2$1(cVar, nVar, null), 3);
            }
        }
        e0Var.a();
        cVar.F = null;
        cVar.l1();
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e(((Boolean) obj).booleanValue());
        return Unit.f87273a;
    }
}
