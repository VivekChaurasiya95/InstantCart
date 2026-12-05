package androidx.compose.foundation.text;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TextFieldKeyInputKt$textFieldKeyInput$2$1$1 extends FunctionReferenceImpl implements Function1<androidx.compose.ui.input.key.b, Boolean> {
    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    /* JADX WARN: Code duplicated, block: B:4:0x0016  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Integer numValueOf;
        androidx.compose.ui.text.input.a aVar;
        KeyEvent keyEventB = ((androidx.compose.ui.input.key.b) obj).b();
        w1 w1Var = (w1) this.receiver;
        androidx.compose.foundation.text.selection.b1 b1Var = w1Var.f5267f;
        boolean z = w1Var.f5265d;
        boolean z2 = true;
        KeyCommand keyCommandY = null;
        if (in.swiggy.android.widget.instamart.item.kit.marker.c.t(keyEventB)) {
            u0 u0Var = w1Var.f5270i;
            u0Var.getClass();
            int iR = in.swiggy.android.feature.fingerprint.e.R(keyEventB);
            if ((Integer.MIN_VALUE & iR) != 0) {
                u0Var.f5251a = Integer.valueOf(iR & Integer.MAX_VALUE);
                numValueOf = null;
            } else {
                Integer num = u0Var.f5251a;
                if (num != null) {
                    u0Var.f5251a = null;
                    int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), iR);
                    Integer numValueOf2 = Integer.valueOf(deadChar);
                    if (deadChar == 0) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        iR = numValueOf2.intValue();
                    }
                    numValueOf = Integer.valueOf(iR);
                } else {
                    numValueOf = Integer.valueOf(iR);
                }
            }
            if (numValueOf != null) {
                aVar = new androidx.compose.ui.text.input.a(in.swiggy.android.widget.instamart.grid.di.a.d(numValueOf.intValue(), new StringBuilder()).toString(), 1);
            } else {
                aVar = null;
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            if (z) {
                w1Var.a(kotlin.collections.z.c(aVar));
                b1Var.f5128a = null;
            } else {
                z2 = false;
            }
        } else if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.n(in.swiggy.android.feature.fingerprint.e.Q(keyEventB), 2)) {
            w1Var.f5271j.getClass();
            int iQ = in.swiggy.android.widget.clustercard.di.a.q(keyEventB);
            if (d1.c(iQ, 9)) {
                long jM = in.swiggy.android.feature.fingerprint.e.M(keyEventB);
                int i2 = androidx.compose.ui.input.key.a.O;
                if (androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.H())) {
                    keyCommandY = KeyCommand.SELECT_LINE_LEFT;
                } else if (androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.I())) {
                    keyCommandY = KeyCommand.SELECT_LINE_RIGHT;
                } else if (androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.J())) {
                    keyCommandY = KeyCommand.SELECT_HOME;
                } else if (androidx.compose.ui.input.key.a.a(jM, in.swiggy.android.feature.egregiouscart.d.G())) {
                    keyCommandY = KeyCommand.SELECT_END;
                }
            } else if (d1.c(iQ, 1)) {
                long jM2 = in.swiggy.android.feature.fingerprint.e.M(keyEventB);
                int i3 = androidx.compose.ui.input.key.a.O;
                if (androidx.compose.ui.input.key.a.a(jM2, in.swiggy.android.feature.egregiouscart.d.H())) {
                    keyCommandY = KeyCommand.LINE_LEFT;
                } else if (androidx.compose.ui.input.key.a.a(jM2, in.swiggy.android.feature.egregiouscart.d.I())) {
                    keyCommandY = KeyCommand.LINE_RIGHT;
                } else if (androidx.compose.ui.input.key.a.a(jM2, in.swiggy.android.feature.egregiouscart.d.J())) {
                    keyCommandY = KeyCommand.HOME;
                } else if (androidx.compose.ui.input.key.a.a(jM2, in.swiggy.android.feature.egregiouscart.d.G())) {
                    keyCommandY = KeyCommand.END;
                } else if (androidx.compose.ui.input.key.a.a(jM2, in.swiggy.android.feature.egregiouscart.d.C())) {
                    keyCommandY = KeyCommand.DELETE_FROM_LINE_START;
                }
            }
            if (keyCommandY == null) {
                keyCommandY = d1.f4686a.y(keyEventB);
            }
            if (keyCommandY == null || (keyCommandY.getEditsText() && !z)) {
                z2 = false;
            } else {
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                ref$BooleanRef.f87424a = true;
                androidx.compose.foundation.i iVar = new androidx.compose.foundation.i(5, keyCommandY, w1Var, ref$BooleanRef);
                androidx.compose.ui.text.input.y yVar = w1Var.f5264c;
                androidx.compose.foundation.text.selection.l0 l0Var = new androidx.compose.foundation.text.selection.l0(yVar, w1Var.f5268g, w1Var.f5263a.d(), b1Var);
                iVar.invoke(l0Var);
                if (!androidx.compose.ui.text.a1.b(l0Var.h(), yVar.b) || !Intrinsics.e(l0Var.b(), yVar.f8540a)) {
                    w1Var.f5272k.invoke(l0Var.i());
                }
                s2 s2Var = w1Var.f5269h;
                if (s2Var != null) {
                    s2Var.f5042e = true;
                }
                z2 = ref$BooleanRef.f87424a;
            }
        } else {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }
}
