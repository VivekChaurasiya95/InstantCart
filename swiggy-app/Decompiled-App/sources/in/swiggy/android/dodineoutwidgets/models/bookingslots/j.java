package in.swiggy.android.dodineoutwidgets.models.bookingslots;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46653a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CTA f46654c;

    public /* synthetic */ j(Function1 function1, CTA cta, int i2) {
        this.f46653a = i2;
        this.b = function1;
        this.f46654c = cta;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f46653a;
        CTA cta = this.f46654c;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(cta);
                break;
            default:
                function1.invoke(cta);
                break;
        }
        return Unit.f87273a;
    }
}
