package in.swiggy.android.composer.feature.deliveryInstructions.ui;

import in.swiggy.android.widget.presearchquery.compose.n;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37878a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f37879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37880d;

    public /* synthetic */ c(kotlin.f fVar, Object obj, int i2, int i3) {
        this.f37878a = i3;
        this.f37879c = fVar;
        this.f37880d = obj;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f37878a;
        int i3 = this.b;
        Object obj = this.f37880d;
        kotlin.f fVar = this.f37879c;
        switch (i2) {
            case 0:
                ((Function2) fVar).invoke(((in.swiggy.android.composer.feature.deliveryInstructions.data.e) obj).f37864a, Integer.valueOf(i3));
                break;
            case 1:
                ((Function1) fVar).invoke(((List) obj).get(i3));
                break;
            default:
                ((Function2) fVar).invoke((n) obj, Integer.valueOf(i3));
                break;
        }
        return Unit.f87273a;
    }
}
