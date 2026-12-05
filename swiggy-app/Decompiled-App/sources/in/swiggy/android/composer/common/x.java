package in.swiggy.android.composer.common;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37755a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f37757d;

    public /* synthetic */ x(int i2, String str, String str2, boolean z) {
        this.f37755a = i2;
        this.b = z;
        this.f37756c = str;
        this.f37757d = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f37755a;
        String str = this.f37757d;
        String str2 = this.f37756c;
        boolean z = this.b;
        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
        switch (i2) {
            case 0:
                b0Var.getClass();
                if (z) {
                    str = str2;
                }
                androidx.compose.ui.semantics.y.h(b0Var, str);
                break;
            default:
                b0Var.getClass();
                if (z) {
                    str = str2;
                }
                androidx.compose.ui.semantics.y.h(b0Var, str);
                break;
        }
        return Unit.f87273a;
    }
}
