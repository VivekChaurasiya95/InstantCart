package in.swiggy.android.food.pageviewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50956a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f50957c;

    public /* synthetic */ t(y yVar, int i2, int i3) {
        this.f50956a = i3;
        this.b = yVar;
        this.f50957c = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f50956a;
        int i3 = this.f50957c;
        y yVar = this.b;
        int iIntValue = ((Integer) obj).intValue();
        switch (i2) {
            case 0:
                yVar.n6(i3, iIntValue);
                break;
            default:
                yVar.n6(i3, iIntValue);
                break;
        }
        return Unit.f87273a;
    }
}
