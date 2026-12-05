package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ja implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35116a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35118d;

    public /* synthetic */ ja(kotlinx.coroutines.d0 d0Var, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.q2 q2Var) {
        this.f35116a = 0;
        this.b = d0Var;
        this.f35117c = h1Var;
        this.f35118d = q2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35116a;
        Object obj3 = this.f35118d;
        Object obj4 = this.f35117c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) obj5;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj4;
                androidx.compose.runtime.q2 q2Var = (androidx.compose.runtime.q2) obj3;
                float fFloatValue = ((Float) obj).floatValue();
                Function0 function0 = (Function0) obj2;
                function0.getClass();
                kotlinx.coroutines.g1 g1Var = (kotlinx.coroutines.g1) h1Var.getValue();
                if (g1Var != null) {
                    g1Var.e(null);
                }
                h1Var.setValue(kotlinx.coroutines.n.w(d0Var, null, null, new MenuComposeScreenKt$MenuComposeScreen$7$startSheetAnimation$1$1$1(fFloatValue, function0, q2Var, null), 3));
                break;
            case 1:
                ((Integer) obj2).getClass();
                r5.h((in.swiggy.android.contextualtriggerkit.models.a) obj5, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.internal.f) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(385));
                break;
            case 2:
                ((Integer) obj2).getClass();
                s0.j((String) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                break;
            case 3:
                ((Integer) obj2).getClass();
                hc.c((wb) obj5, (Function1) obj4, (androidx.compose.foundation.lazy.d0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                kc.a((String) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(49));
                break;
            default:
                ((Integer) obj2).getClass();
                zg.b((in.swiggy.android.widget.compose.kit.s1) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(9));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ ja(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f35116a = i3;
        this.b = obj;
        this.f35117c = obj2;
        this.f35118d = obj3;
    }
}
