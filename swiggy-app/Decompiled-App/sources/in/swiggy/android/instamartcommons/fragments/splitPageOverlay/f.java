package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.discovery.models.ApiSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55101a;
    public final /* synthetic */ h b;

    public /* synthetic */ f(h hVar, int i2) {
        this.f55101a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f55101a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                ApiSource apiSource = (ApiSource) obj;
                apiSource.getClass();
                hVar.c4(apiSource);
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    ObservableBoolean observableBoolean = hVar.T;
                    if (!observableBoolean.b) {
                        observableBoolean.f(true);
                    }
                    ObservableBoolean observableBoolean2 = hVar.S;
                    if (observableBoolean2.b) {
                        observableBoolean2.f(false);
                    }
                    hVar.c4(ApiSource.Others);
                }
                break;
        }
        return Unit.f87273a;
    }
}
