package in.swiggy.android.accounts.help;

import androidx.databinding.ObservableInt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29615a;
    public final /* synthetic */ ObservableInt b;

    public /* synthetic */ a(ObservableInt observableInt, int i2) {
        this.f29615a = i2;
        this.b = observableInt;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29615a;
        ObservableInt observableInt = this.b;
        switch (i2) {
            case 0:
                observableInt.f(observableInt.b == 0 ? 8 : 0);
                break;
            default:
                if (observableInt != null) {
                    observableInt.f(observableInt.b + 1);
                }
                break;
        }
        return Unit.f87273a;
    }
}
