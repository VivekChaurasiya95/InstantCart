package in.swiggy.android.dochatbot.databinding;

import in.swiggy.android.commons.utils.l;
import in.swiggy.android.dochatbot.viewmodels.x;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45516a;
    public x b;

    public /* synthetic */ c(int i2) {
        this.f45516a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f45516a) {
            case 0:
                this.b.X.setValue(new l(new in.swiggy.android.dochatbot.events.b(null)));
                break;
            default:
                x xVar = this.b;
                io.reactivex.disposables.b bVar = (io.reactivex.disposables.b) xVar.S.b;
                if (bVar != null) {
                    bVar.dispose();
                }
                xVar.R.f(false);
                break;
        }
        return null;
    }
}
