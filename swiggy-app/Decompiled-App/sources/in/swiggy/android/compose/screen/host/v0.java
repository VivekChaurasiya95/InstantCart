package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.feature.home.model.dynamicinfov2.StaggeredRefreshInfo;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class v0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35761a;
    public final /* synthetic */ j1 b;

    public /* synthetic */ v0(j1 j1Var, int i2) {
        this.f35761a = 3;
        this.b = j1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35761a;
        j1 j1Var = this.b;
        switch (i2) {
            case 0:
                ((StaggeredRefreshInfo) obj).getClass();
                ((String) obj2).getClass();
                j1Var.Y3();
                break;
            case 1:
                Integer num = (Integer) obj;
                num.getClass();
                Integer num2 = (Integer) obj2;
                num2.getClass();
                h7 h7Var = j1Var.o3;
                if (h7Var != null) {
                    h7Var.invoke(num, num2);
                }
                break;
            case 2:
                String str = (String) obj;
                HashMap map = (HashMap) obj2;
                str.getClass();
                map.getClass();
                in.swiggy.android.widget.compose.kit.b2 b2Var = j1Var.f35088e;
                b2Var.f69854a.a(new in.swiggy.android.widget.compose.kit.h1("deeplink", str, map, null, null, null, null, null, 248));
                break;
            default:
                ((Integer) obj2).getClass();
                j7.e(j1Var, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ v0(j1 j1Var, int i2, byte b) {
        this.f35761a = i2;
        this.b = j1Var;
    }
}
