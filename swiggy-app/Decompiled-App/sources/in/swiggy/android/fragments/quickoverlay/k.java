package in.swiggy.android.fragments.quickoverlay;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51485a;
    public final /* synthetic */ v b;

    public /* synthetic */ k(v vVar, int i2) {
        this.f51485a = i2;
        this.b = vVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f51485a;
        v vVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                vVar.g4 = str;
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    vVar.I5();
                }
                break;
        }
        return Unit.f87273a;
    }
}
