package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.y1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class r extends k0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f6364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f6365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f6366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r f6367g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6368c;

    static {
        int i2 = 1;
        f6364d = new r(i2, 2, 0);
        int i3 = 1;
        f6365e = new r(i3, i3, 1);
        f6366f = new r(i2, 2, 2);
        int i4 = 1;
        f6367g = new r(i4, i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i2, int i3, int i4) {
        super(i2, i3);
        this.f6368c = i4;
    }

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.k0
    public final void a(m0 m0Var, androidx.compose.runtime.b bVar, androidx.compose.runtime.composer.gapbuffer.k kVar, androidx.compose.runtime.internal.l lVar, l0 l0Var) {
        switch (this.f6368c) {
            case 0:
                Object objInvoke = ((Function0) m0Var.e(0)).invoke();
                androidx.compose.runtime.composer.gapbuffer.b bVar2 = (androidx.compose.runtime.composer.gapbuffer.b) m0Var.e(1);
                int iD = m0Var.d(0);
                bVar2.getClass();
                kVar.X(kVar.c(bVar2), objInvoke);
                bVar.d(iD, objInvoke);
                bVar.i(objInvoke);
                break;
            case 1:
                androidx.compose.runtime.composer.gapbuffer.b bVar3 = (androidx.compose.runtime.composer.gapbuffer.b) m0Var.e(0);
                int iD2 = m0Var.d(0);
                bVar.l();
                bVar3.getClass();
                bVar.h(iD2, kVar.E(kVar.c(bVar3)));
                break;
            case 2:
                Object objE = m0Var.e(0);
                androidx.compose.runtime.composer.gapbuffer.b bVar4 = (androidx.compose.runtime.composer.gapbuffer.b) m0Var.e(1);
                int iD3 = m0Var.d(0);
                if (objE instanceof androidx.compose.runtime.n0) {
                    androidx.compose.runtime.n0 n0Var = (androidx.compose.runtime.n0) objE;
                    lVar.f6582e.b(n0Var);
                    lVar.f6581d.a(n0Var);
                }
                Object objM = kVar.M(kVar.c(bVar4), iD3, objE);
                if (objM instanceof androidx.compose.runtime.n0) {
                    lVar.e((androidx.compose.runtime.n0) objM);
                } else if (objM instanceof y1) {
                    ((y1) objM).c();
                }
                break;
            default:
                Object objE2 = m0Var.e(0);
                int iD4 = m0Var.d(0);
                if (objE2 instanceof androidx.compose.runtime.n0) {
                    androidx.compose.runtime.n0 n0Var2 = (androidx.compose.runtime.n0) objE2;
                    lVar.f6582e.b(n0Var2);
                    lVar.f6581d.a(n0Var2);
                }
                Object objM2 = kVar.M(kVar.t, iD4, objE2);
                if (objM2 instanceof androidx.compose.runtime.n0) {
                    lVar.e((androidx.compose.runtime.n0) objM2);
                } else if (objM2 instanceof y1) {
                    ((y1) objM2).c();
                }
                break;
        }
    }

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.k0
    public androidx.compose.runtime.composer.gapbuffer.b b(m0 m0Var) {
        switch (this.f6368c) {
            case 0:
                return (androidx.compose.runtime.composer.gapbuffer.b) m0Var.e(1);
            case 1:
                return (androidx.compose.runtime.composer.gapbuffer.b) m0Var.e(0);
            default:
                return super.b(m0Var);
        }
    }
}
