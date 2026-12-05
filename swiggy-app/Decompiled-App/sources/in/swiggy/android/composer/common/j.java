package in.swiggy.android.composer.common;

import in.swiggy.android.widget.rig.compose.y0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37710a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f37711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f37712d;

    public /* synthetic */ j(androidx.compose.ui.q qVar, String str, String str2, int i2) {
        this.f37712d = qVar;
        this.b = str;
        this.f37711c = str2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37710a;
        androidx.compose.ui.q qVar = this.f37712d;
        String str = this.f37711c;
        String str2 = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                g.e(androidx.compose.runtime.j.t(1), mVar, qVar, str2, str);
                break;
            default:
                y0.f(androidx.compose.runtime.j.t(1), mVar, qVar, str2, str);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ j(String str, String str2, androidx.compose.ui.q qVar, int i2) {
        this.b = str;
        this.f37711c = str2;
        this.f37712d = qVar;
    }
}
