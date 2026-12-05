package in.swiggy.android.widget_item_dinersone_restaurant;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79306a;
    public final /* synthetic */ j b;

    public /* synthetic */ h(j jVar, int i2) {
        this.f79306a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f79306a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                jVar.onClick();
                return Unit.f87273a;
            default:
                return Integer.valueOf(((Number) jVar.P.getF87262a()).intValue());
        }
    }
}
