package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.i0;
import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.m2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.f0;
import androidx.compose.ui.text.input.y;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4803a;
    public final /* synthetic */ g b;

    public /* synthetic */ e(g gVar, b0 b0Var) {
        this.f4803a = 3;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f4803a;
        boolean z = false;
        g gVar = this.b;
        switch (i2) {
            case 0:
                h1 h1Var = gVar.s.t;
                Boolean bool = Boolean.TRUE;
                ((w2) h1Var).setValue(bool);
                ((w2) gVar.s.s).setValue(bool);
                i1 i1Var = gVar.s;
                CharSequence charSequenceB = ((androidx.compose.ui.autofill.g) ((androidx.compose.ui.autofill.r) obj)).b();
                charSequenceB.getClass();
                g.d1(i1Var, (String) charSequenceB, gVar.t, gVar.u);
                return bool;
            case 1:
                List list = (List) obj;
                if (gVar.s.d() != null) {
                    m2 m2VarD = gVar.s.d();
                    m2VarD.getClass();
                    list.add(m2VarD.f4920a);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                g.d1(gVar.s, ((androidx.compose.ui.text.h) obj).b, gVar.t, gVar.u);
                return Boolean.TRUE;
            default:
                androidx.compose.ui.text.h hVar = (androidx.compose.ui.text.h) obj;
                if (!gVar.t && gVar.u) {
                    f0 f0Var = gVar.s.f4759e;
                    if (f0Var != null) {
                        List listJ = a0.j(new androidx.compose.ui.text.input.h(), new androidx.compose.ui.text.input.a(hVar, 1));
                        i1 i1Var2 = gVar.s;
                        androidx.work.impl.model.c cVar = i1Var2.f4758d;
                        i0 i0Var = i1Var2.v;
                        y yVarC = cVar.c(listJ);
                        f0Var.a(null, yVarC);
                        i0Var.invoke(yVarC);
                    } else {
                        y yVar = gVar.r;
                        String str = yVar.f8540a.b;
                        long j2 = yVar.b;
                        int i3 = a1.f8308c;
                        String string = StringsKt.b0(str, (int) (j2 >> 32), (int) (j2 & 4294967295L), hVar).toString();
                        int length = hVar.b.length() + ((int) (gVar.r.b >> 32));
                        gVar.s.v.invoke(new y(4, string, com.facebook.appevents.j.e(length, length)));
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ e(g gVar, int i2) {
        this.f4803a = i2;
        this.b = gVar;
    }
}
