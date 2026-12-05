package in.swiggy.android.widget.restaurant.card.compose.factory;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76906a;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f76907c;

    public /* synthetic */ q(a aVar, r rVar) {
        this.f76906a = 0;
        this.f76907c = aVar;
        this.b = rVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f76906a;
        Object obj = this.f76907c;
        r rVar = this.b;
        switch (i2) {
            case 0:
                ((a) obj).invoke(Boolean.valueOf(rVar.f76913g.a()));
                break;
            case 1:
                rVar.f(false);
                ((a) obj).invoke(Boolean.FALSE);
                break;
            default:
                rVar.f(((in.swiggy.android.tejas.feature.menu.explicitsignals.d) obj).getMarkDislike());
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ q(r rVar, Object obj, int i2) {
        this.f76906a = i2;
        this.b = rVar;
        this.f76907c = obj;
    }
}
