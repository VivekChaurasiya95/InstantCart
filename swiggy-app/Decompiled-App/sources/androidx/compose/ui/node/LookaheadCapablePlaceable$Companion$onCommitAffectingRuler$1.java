package androidx.compose.ui.node;

import com.payu.threedsbase.constants.APIConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/s1;", APIConstants.PAYMENT_API_RESULT, "", "invoke", "(Landroidx/compose/ui/node/s1;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class LookaheadCapablePlaceable$Companion$onCommitAffectingRuler$1 extends Lambda implements Function1<s1, Unit> {
    public static final LookaheadCapablePlaceable$Companion$onCommitAffectingRuler$1 b = new LookaheadCapablePlaceable$Companion$onCommitAffectingRuler$1(1);

    /* JADX WARN: Code duplicated, block: B:22:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005e A[LOOP:0: B:13:0x0027->B:23:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[EDGE_INSN: B:29:0x0061->B:24:0x0061 BREAK  A[LOOP:0: B:13:0x0027->B:23:0x005e], SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        s1 s1Var = (s1) obj;
        if (s1Var.b0()) {
            n0 n0Var = s1Var.b;
            if (!n0Var.f7850k) {
                Function1 function1C = s1Var.f7876a.c();
                androidx.collection.p0 p0Var = n0Var.n;
                if (function1C != null) {
                    n0Var.J0(s1Var, 9223372034707292159L, 0L);
                    n0Var.f7846g = function1C;
                } else if (p0Var != null) {
                    Object[] objArr = p0Var.f2183c;
                    long[] jArr = p0Var.f2182a;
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
                                        n0Var.U0((androidx.collection.q0) objArr[(i2 << 3) + i4]);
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
                    p0Var.a();
                }
            }
        }
        return Unit.f87273a;
    }
}
