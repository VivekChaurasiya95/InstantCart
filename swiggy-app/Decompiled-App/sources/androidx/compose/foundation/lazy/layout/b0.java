package androidx.compose.foundation.lazy.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3945a;
    public final /* synthetic */ androidx.compose.ui.graphics.layer.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f3946c;

    public /* synthetic */ b0(androidx.compose.ui.graphics.layer.b bVar, d0 d0Var, int i2) {
        this.f3945a = i2;
        this.b = bVar;
        this.f3946c = d0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f3945a;
        d0 d0Var = this.f3946c;
        androidx.compose.ui.graphics.layer.b bVar = this.b;
        androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) obj;
        switch (i2) {
            case 0:
                bVar.f(((Number) bVar2.d()).floatValue());
                d0Var.f3956c.invoke();
                break;
            default:
                bVar.f(((Number) bVar2.d()).floatValue());
                d0Var.f3956c.invoke();
                break;
        }
        return Unit.f87273a;
    }
}
