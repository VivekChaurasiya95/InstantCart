package in.swiggy.android.dish.dishviewmodels;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43563a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i2) {
        this.f43563a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f43563a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                j jVar = (j) obj;
                int iD = ((in.swiggy.android.commons.utils.contextservice.b) jVar.f43580a).b.d();
                if (980 <= iD && iD < 1001) {
                    iD = 1000;
                }
                return new i(jVar, (int) (((double) iD) / 1.519d), iD);
            default:
                return (View) obj;
        }
    }
}
