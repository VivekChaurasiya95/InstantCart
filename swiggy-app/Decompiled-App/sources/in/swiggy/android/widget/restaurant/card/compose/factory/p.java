package in.swiggy.android.widget.restaurant.card.compose.factory;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76905a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(Object obj, int i2) {
        this.f76905a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f76905a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((r) obj).f76913g.b();
                return Unit.f87273a;
            case 1:
                ((r) obj).f76913g.a();
                return Unit.f87273a;
            case 2:
                ((r) obj).f(true);
                return Unit.f87273a;
            default:
                c cVar = (c) obj;
                return Boolean.valueOf(!cVar.f76855j && ((Boolean) cVar.f76853h.invoke()).booleanValue());
        }
    }
}
