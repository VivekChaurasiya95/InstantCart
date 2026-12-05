package in.swiggy.dls.im.componentkit.items.offerPanel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83943a;
    public final /* synthetic */ a b;

    public /* synthetic */ b(a aVar, int i2) {
        this.f83943a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f83943a;
        a aVar = this.b;
        switch (i2) {
            case 0:
                int i3 = OfferPanelFullWidthItemComponent.f83929c;
                aVar.f83942k.invoke(aVar.f83941j);
                break;
            default:
                int i4 = OfferPanelItemComponent.f83931c;
                aVar.f83942k.invoke(aVar.f83941j);
                break;
        }
        return Unit.f87273a;
    }
}
