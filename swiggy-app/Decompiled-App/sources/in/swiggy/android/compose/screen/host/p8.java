package in.swiggy.android.compose.screen.host;

import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final class p8 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35364a;
    public final /* synthetic */ q8 b;

    public /* synthetic */ p8(q8 q8Var, int i2) {
        this.f35364a = i2;
        this.b = q8Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f35364a;
        q8 q8Var = this.b;
        switch (i2) {
            case 0:
                oc ocVar = q8Var.f35463m;
                if (ocVar != null) {
                    ocVar.m();
                }
                q8Var.f35457g.h();
                q8Var.f();
                break;
            case 1:
                q8Var.f35457g.h();
                q8Var.f();
                break;
            case 2:
                q8Var.f();
                break;
            case 3:
                q8Var.f();
                break;
            case 4:
                q8Var.f();
                break;
            default:
                ((Boolean) obj).booleanValue();
                q8Var.f();
                break;
        }
        return Unit.f87273a;
    }
}
