package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.a1;
import androidx.compose.runtime.b1;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f6341c = new h(0, 4, 1);

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.k0
    public final void a(m0 m0Var, androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var) {
        b1 b1Var = (b1) m0Var.e(2);
        b1 b1Var2 = (b1) m0Var.e(3);
        androidx.compose.runtime.q qVar = (androidx.compose.runtime.q) m0Var.e(1);
        a1 a1VarP = (a1) m0Var.e(0);
        if (a1VarP == null && (a1VarP = qVar.p(b1Var)) == null) {
            androidx.compose.runtime.o.b("Could not resolve state for movable content");
            androidx.work.impl.model.p.e();
            return;
        }
        androidx.compose.runtime.composer.gapbuffer.h hVarD = androidx.compose.runtime.composer.gapbuffer.j.d(a1VarP.f6276a);
        if (kVar.n > 0 || kVar.u(kVar.t + 1) != 1) {
            androidx.compose.runtime.o.a("Check failed");
        }
        int i2 = kVar.t;
        int i3 = kVar.f6416i;
        int i4 = kVar.f6417j;
        kVar.a(1);
        kVar.R();
        kVar.d();
        androidx.compose.runtime.composer.gapbuffer.k kVarH = hVarD.h();
        try {
            List listM = com.facebook.appevents.cloudbridge.c.M(kVarH, 2, kVar, false, true, true);
            kVarH.e(true);
            kVar.k();
            kVar.j();
            kVar.t = i2;
            kVar.f6416i = i3;
            kVar.f6417j = i4;
            androidx.compose.runtime.t.b(kVar, listM, b1Var2.f6281c);
        } catch (Throwable th) {
            kVarH.e(false);
            throw th;
        }
    }
}
