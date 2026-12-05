package in.swiggy.android.feature.rating.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49995a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f49995a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f49995a;
        b bVar = this.b;
        String str = (String) obj;
        switch (i2) {
            case 0:
                str.getClass();
                bVar.f50003i.invoke(bVar.f49997c.f49902a, str);
                break;
            default:
                str.getClass();
                bVar.f50004j.invoke(bVar.f49997c.f49902a, str);
                break;
        }
        return Unit.f87273a;
    }
}
