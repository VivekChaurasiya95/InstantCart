package androidx.compose.material;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n5 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5791a;
    public final /* synthetic */ androidx.compose.ui.text.y0 b;

    public /* synthetic */ n5(androidx.compose.ui.text.y0 y0Var, int i2) {
        this.f5791a = i2;
        this.b = y0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f5791a;
        androidx.compose.ui.text.y0 y0Var = this.b;
        androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) obj;
        switch (i2) {
            case 0:
                androidx.compose.ui.text.b bVar = (androidx.compose.ui.text.b) fVar.f8400a;
                if (bVar instanceof androidx.compose.ui.text.u) {
                    androidx.compose.ui.text.u uVar = (androidx.compose.ui.text.u) bVar;
                    if (uVar.b == null) {
                        return androidx.compose.ui.text.f.a(fVar, androidx.compose.ui.text.u.c(uVar, y0Var), 0, 14);
                    }
                }
                if (!(bVar instanceof androidx.compose.ui.text.t)) {
                    return fVar;
                }
                androidx.compose.ui.text.t tVar = (androidx.compose.ui.text.t) bVar;
                return tVar.b == null ? androidx.compose.ui.text.f.a(fVar, androidx.compose.ui.text.t.c(tVar, y0Var), 0, 14) : fVar;
            default:
                androidx.compose.ui.text.b bVar2 = (androidx.compose.ui.text.b) fVar.f8400a;
                if (bVar2 instanceof androidx.compose.ui.text.u) {
                    androidx.compose.ui.text.u uVar2 = (androidx.compose.ui.text.u) bVar2;
                    if (uVar2.b == null) {
                        return androidx.compose.ui.text.f.a(fVar, androidx.compose.ui.text.u.c(uVar2, y0Var), 0, 14);
                    }
                }
                if (!(bVar2 instanceof androidx.compose.ui.text.t)) {
                    return fVar;
                }
                androidx.compose.ui.text.t tVar2 = (androidx.compose.ui.text.t) bVar2;
                return tVar2.b == null ? androidx.compose.ui.text.f.a(fVar, androidx.compose.ui.text.t.c(tVar2, y0Var), 0, 14) : fVar;
        }
    }
}
