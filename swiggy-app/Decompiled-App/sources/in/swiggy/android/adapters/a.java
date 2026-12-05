package in.swiggy.android.adapters;

import androidx.databinding.ObservableBoolean;
import in.swiggy.dls.im.componentkit.models.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29934a;
    public final /* synthetic */ in.swiggy.dls.im.componentkit.utils.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f29935c;

    public /* synthetic */ a(in.swiggy.dls.im.componentkit.utils.c cVar, k kVar, int i2) {
        this.f29934a = i2;
        this.b = cVar;
        this.f29935c = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f29934a;
        k kVar = this.f29935c;
        in.swiggy.dls.im.componentkit.utils.c cVar = this.b;
        ObservableBoolean observableBoolean = (ObservableBoolean) obj;
        switch (i2) {
            case 0:
                observableBoolean.getClass();
                cVar.d(kVar.f84234a, observableBoolean.b);
                break;
            default:
                observableBoolean.getClass();
                cVar.d(kVar.f84234a, observableBoolean.b);
                break;
        }
        return Unit.f87273a;
    }
}
