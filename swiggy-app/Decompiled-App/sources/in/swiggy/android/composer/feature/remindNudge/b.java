package in.swiggy.android.composer.feature.remindNudge;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38821a;
    public final /* synthetic */ in.swiggy.android.composer.feature.remindNudge.data.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f38822c;

    public /* synthetic */ b(in.swiggy.android.composer.feature.remindNudge.data.a aVar, Function0 function0, int i2) {
        this.f38821a = i2;
        this.b = aVar;
        this.f38822c = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f38821a;
        Function0 function0 = this.f38822c;
        in.swiggy.android.composer.feature.remindNudge.data.a aVar = this.b;
        switch (i2) {
            case 0:
                if (aVar != null) {
                    aVar.f38833g.invoke();
                }
                function0.invoke();
                break;
            default:
                if (aVar != null) {
                    aVar.f38834h.invoke();
                }
                function0.invoke();
                break;
        }
        return Unit.f87273a;
    }
}
