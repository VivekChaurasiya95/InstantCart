package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59227a;
    public final /* synthetic */ s b;

    public /* synthetic */ a(s sVar, int i2) {
        this.f59227a = i2;
        this.b = sVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f59227a;
        s sVar = this.b;
        switch (i2) {
            case 0:
                c cVar = (c) sVar;
                if (((Boolean) obj).booleanValue() && !cVar.f59240m.b) {
                    cVar.f59239l.invoke(cVar.f59229a.getId());
                }
                break;
            default:
                n nVar = (n) sVar;
                if (((Boolean) obj).booleanValue()) {
                    nVar.f59284e.invoke(nVar.f59281a.getId());
                }
                break;
        }
        return Unit.f87273a;
    }
}
