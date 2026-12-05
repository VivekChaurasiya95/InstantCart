package in.swiggy.android.dash.alternativeselection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40739a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f40740c;

    public /* synthetic */ d(f fVar, Function0 function0, int i2) {
        this.f40739a = i2;
        this.b = fVar;
        this.f40740c = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f40739a;
        Function0 function0 = this.f40740c;
        f fVar = this.b;
        switch (i2) {
            case 0:
                fVar.f40751j = false;
                function0.invoke();
                fVar.v.f(false);
                break;
            default:
                fVar.v.f(false);
                fVar.u.f(false);
                function0.invoke();
                break;
        }
        return Unit.f87273a;
    }
}
