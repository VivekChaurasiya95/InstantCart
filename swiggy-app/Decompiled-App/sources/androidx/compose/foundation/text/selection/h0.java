package androidx.compose.foundation.text.selection;

import android.content.Context;
import android.os.Build;
import androidx.compose.runtime.z2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5161a = 1;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5162c;

    public /* synthetic */ h0(p0 p0Var, kotlinx.coroutines.d0 d0Var) {
        this.b = p0Var;
        this.f5162c = d0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.ui.text.a1 a1Var;
        int i2 = this.f5161a;
        Object obj3 = this.f5162c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                y.a((androidx.compose.ui.q) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(49));
                break;
            default:
                p0 p0Var = (p0) obj4;
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) obj3;
                androidx.compose.foundation.text.contextmenu.builder.a aVar = (androidx.compose.foundation.text.contextmenu.builder.a) obj;
                Context context = (Context) obj2;
                boolean zK = p0Var.k();
                androidx.compose.ui.text.h hVarN = p0Var.n();
                String str = hVarN != null ? hVarN.b : null;
                androidx.compose.ui.text.a1 a1Var2 = p0Var.v;
                if (a1Var2 != null) {
                    long j2 = a1Var2.f8309a;
                    androidx.compose.ui.text.input.r rVar = p0Var.b;
                    a1Var = new androidx.compose.ui.text.a1(com.facebook.appevents.j.e(rVar.b((int) (j2 >> 32)), rVar.b((int) (j2 & 4294967295L))));
                } else {
                    a1Var = null;
                }
                m mVar = p0Var.f5200i;
                u0 u0Var = new u0(0, p0Var, d0Var, context);
                z2 z2Var = r.f5209a;
                if (Build.VERSION.SDK_INT < 28 || str == null || a1Var == null || mVar == null || !(mVar instanceof p)) {
                    u0Var.invoke(aVar);
                    if (str != null && a1Var != null) {
                        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.j(aVar, context, zK, str, a1Var.f8309a);
                    }
                } else {
                    String str2 = str;
                    ((p) mVar).b(aVar, str2, a1Var.f8309a, u0Var);
                    in.swiggy.android.widget.rxcards.viewmodels.rdg.h.j(aVar, context, zK, str2, a1Var.f8309a);
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h0(androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, int i2) {
        this.b = qVar;
        this.f5162c = fVar;
    }
}
