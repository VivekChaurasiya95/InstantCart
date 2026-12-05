package in.swiggy.android.mvvm.viewmodels;

import in.swiggy.android.dls.button.ButtonType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58194a;
    public final /* synthetic */ s b;

    public /* synthetic */ r(s sVar, int i2) {
        this.f58194a = i2;
        this.b = sVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f58194a;
        s sVar = this.b;
        switch (i2) {
            case 0:
                return new in.swiggy.android.dls.button.c(ButtonType.Primary, sVar.R3().f57187c, null, null, true, null, 224);
            case 1:
                return new in.swiggy.android.dls.button.c(ButtonType.Secondary, sVar.R3().f57188d, null, null, true, null, 224);
            case 2:
                sVar.R3().f57189e.invoke();
                return Unit.f87273a;
            case 3:
                sVar.R3().f57192h.invoke();
                return Unit.f87273a;
            default:
                sVar.R3().f57191g.invoke();
                return Unit.f87273a;
        }
    }
}
