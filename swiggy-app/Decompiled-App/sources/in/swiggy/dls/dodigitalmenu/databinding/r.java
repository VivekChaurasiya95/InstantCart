package in.swiggy.dls.dodigitalmenu.databinding;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83358a;
    public in.swiggy.android.dodigitalmenu.lda.d b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f83358a) {
            case 0:
                in.swiggy.android.dodigitalmenu.lda.d dVar = this.b;
                if (dVar.a(false)) {
                    dVar.f45920d.d(dVar.e("consent-cancel-cta"));
                    dVar.o.setValue(new in.swiggy.android.commons.utils.l(Unit.f87273a));
                }
                break;
            default:
                in.swiggy.android.dodigitalmenu.lda.d dVar2 = this.b;
                if (dVar2.a(true)) {
                    dVar2.f45920d.d(dVar2.e("consent-agree-cta"));
                    dVar2.f45929m.setValue(new in.swiggy.android.commons.utils.l(Unit.f87273a));
                }
                break;
        }
        return null;
    }
}
