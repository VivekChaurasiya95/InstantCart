package in.swiggy.android.discovery.contextualtrigger.triggers.usecase;

import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.discovery.contextualtrigger.triggers.f;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41759a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f41759a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f41759a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                ObservableField observableField = cVar.n;
                f fVar = cVar.b;
                in.swiggy.android.contextualtriggerkit.models.a aVar = (in.swiggy.android.contextualtriggerkit.models.a) observableField.b;
                if (aVar != null) {
                    String str = aVar.f39072l;
                    fVar.getClass();
                    str.getClass();
                    HashMap map = fVar.f41738a;
                    Boolean bool = Boolean.TRUE;
                    map.put(str, bool);
                    fVar.b.put(str, null);
                    cVar.f41769j.setValue(new l(new in.swiggy.android.contextualtriggerkit.models.c(aVar.f39071k)));
                    if (!Intrinsics.e(cVar.f41768i, bool)) {
                        in.swiggy.android.notificationkit.processors.b.s(cVar, false);
                    }
                }
                return Unit.f87273a;
            default:
                return Boolean.valueOf(cVar.o());
        }
    }
}
