package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class ec implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f34876a;
    public final /* synthetic */ vb b;

    public ec(Function1 function1, vb vbVar) {
        this.f34876a = function1;
        this.b = vbVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f34876a.invoke(this.b);
        return Unit.f87273a;
    }
}
