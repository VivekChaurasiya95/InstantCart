package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5994a;
    public final /* synthetic */ g2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.d0 f5995c;

    public /* synthetic */ u1(g2 g2Var, kotlinx.coroutines.d0 d0Var, int i2) {
        this.f5994a = i2;
        this.b = g2Var;
        this.f5995c = d0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f5994a;
        kotlinx.coroutines.d0 d0Var = this.f5995c;
        g2 g2Var = this.b;
        switch (i2) {
            case 0:
                if (((Boolean) g2Var.f5608a.f5858d.invoke(ModalBottomSheetValue.Hidden)).booleanValue()) {
                    kotlinx.coroutines.n.w(d0Var, null, null, new ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1(g2Var, null), 3);
                }
                return Boolean.TRUE;
            case 1:
                if (((Boolean) g2Var.f5608a.f5858d.invoke(ModalBottomSheetValue.Expanded)).booleanValue()) {
                    kotlinx.coroutines.n.w(d0Var, null, null, new ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1(g2Var, null), 3);
                }
                return Boolean.TRUE;
            case 2:
                if (((Boolean) g2Var.f5608a.f5858d.invoke(ModalBottomSheetValue.HalfExpanded)).booleanValue()) {
                    kotlinx.coroutines.n.w(d0Var, null, null, new ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1(g2Var, null), 3);
                }
                return Boolean.TRUE;
            default:
                if (((Boolean) g2Var.f5608a.f5858d.invoke(ModalBottomSheetValue.Hidden)).booleanValue()) {
                    kotlinx.coroutines.n.w(d0Var, null, null, new ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1(g2Var, null), 3);
                }
                return Unit.f87273a;
        }
    }
}
