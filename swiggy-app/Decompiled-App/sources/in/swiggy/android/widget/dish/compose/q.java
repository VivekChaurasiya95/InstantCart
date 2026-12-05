package in.swiggy.android.widget.dish.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class q implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71022a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f71023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f71024d;

    public /* synthetic */ q(int i2, int i3, String str, String str2) {
        this.f71022a = i3;
        this.b = str;
        this.f71023c = str2;
        this.f71024d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f71022a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                t.C(this.b, this.f71023c, mVar, androidx.compose.runtime.j.t(this.f71024d | 1));
                break;
            default:
                in.swiggy.android.widget.lottie.compose.f.a(this.b, this.f71023c, mVar, androidx.compose.runtime.j.t(this.f71024d | 1));
                break;
        }
        return Unit.f87273a;
    }
}
