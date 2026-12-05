package in.swiggy.dls.componentkit.reels.v2;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81704a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f81704a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f81704a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                int i3 = BytesDetailOverlayLayout.f81693e;
                cVar.s.invoke();
                break;
            case 1:
                int i4 = BytesDetailOverlayLayout.f81693e;
                cVar.t.invoke();
                break;
            case 2:
                int i5 = FoodReelView.f81697h;
                cVar.s.invoke();
                break;
            default:
                int i6 = FoodReelView.f81697h;
                cVar.t.invoke();
                break;
        }
        return Unit.f87273a;
    }
}
