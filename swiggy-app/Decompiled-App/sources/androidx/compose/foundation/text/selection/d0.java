package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.y2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5143a;
    public final /* synthetic */ y2 b;

    public /* synthetic */ d0(y2 y2Var, int i2) {
        this.f5143a = i2;
        this.b = y2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f5143a;
        y2 y2Var = this.b;
        switch (i2) {
            case 0:
                break;
            default:
                androidx.compose.animation.core.l lVar = f0.f5151a;
                break;
        }
        return new androidx.compose.ui.geometry.b(((androidx.compose.ui.geometry.b) y2Var.getValue()).f6991a);
    }
}
