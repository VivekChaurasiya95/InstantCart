package androidx.compose.foundation.text;

import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.digests.Blake2xsDigest;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a2 implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4564a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4565c;

    public /* synthetic */ a2(int i2, Object obj, Object obj2) {
        this.f4564a = i2;
        this.b = obj;
        this.f4565c = obj2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Typeface typefaceT;
        int i2 = this.f4564a;
        Object obj4 = this.f4565c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                y1 y1Var = (y1) obj5;
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) obj4;
                ((Integer) obj3).getClass();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var.j0(-102778667);
                Object objU = i0Var.U();
                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                    i0Var.t0(objU);
                }
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU;
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = androidx.compose.runtime.t.p(null);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU2;
                androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(y1Var, i0Var);
                boolean zG = i0Var.g(lVar);
                Object objU3 = i0Var.U();
                if (zG || objU3 == w0Var) {
                    objU3 = new androidx.compose.foundation.y(5, h1Var, lVar);
                    i0Var.t0(objU3);
                }
                androidx.compose.runtime.j.e(lVar, (Function1) objU3, i0Var);
                boolean zI = i0Var.i(d0Var) | i0Var.g(lVar) | i0Var.g(h1VarW);
                Object objU4 = i0Var.U();
                if (zI || objU4 == w0Var) {
                    objU4 = new b2(d0Var, h1Var, lVar, h1VarW);
                    i0Var.t0(objU4);
                }
                androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(androidx.compose.ui.n.b, lVar, (PointerInputEventHandler) objU4);
                i0Var.s(false);
                return qVarA;
            default:
                Spannable spannable = (Spannable) obj5;
                androidx.compose.ui.text.platform.c cVar = (androidx.compose.ui.text.platform.c) obj4;
                androidx.compose.ui.text.s0 s0Var = (androidx.compose.ui.text.s0) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int iIntValue2 = ((Integer) obj3).intValue();
                androidx.compose.ui.text.font.i iVar = s0Var.f8637f;
                androidx.compose.ui.text.font.t tVar = s0Var.f8634c;
                if (tVar == null) {
                    tVar = androidx.compose.ui.text.font.t.f8453g;
                }
                androidx.compose.ui.text.font.p pVar = s0Var.f8635d;
                int i3 = pVar != null ? pVar.f8446a : 0;
                androidx.compose.ui.text.font.q qVar = s0Var.f8636e;
                int i4 = qVar != null ? qVar.f8447a : Blake2xsDigest.UNKNOWN_DIGEST_LENGTH;
                androidx.compose.ui.text.platform.d dVar = (androidx.compose.ui.text.platform.d) cVar.b;
                androidx.compose.ui.text.font.h0 h0VarB = ((androidx.compose.ui.text.font.k) dVar.f8572e).b(iVar, tVar, i3, i4);
                if (h0VarB instanceof androidx.compose.ui.text.font.g0) {
                    Object obj6 = ((androidx.compose.ui.text.font.g0) h0VarB).f8429a;
                    obj6.getClass();
                    typefaceT = (Typeface) obj6;
                } else {
                    org.jose4j.jwa.e eVar = new org.jose4j.jwa.e(h0VarB, dVar.f8577j);
                    dVar.f8577j = eVar;
                    typefaceT = eVar.t();
                }
                spannable.setSpan(new androidx.compose.ui.text.android.style.l(typefaceT, 0), iIntValue, iIntValue2, 33);
                return Unit.f87273a;
        }
    }
}
