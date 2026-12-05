package in.swiggy.android.compose.screen.host;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class x2 implements a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f35856a;

    public x2(Function1 function1) {
        this.f35856a = function1;
    }

    public final boolean a(ComposeHostRoute composeHostRoute) {
        return ((Boolean) this.f35856a.invoke(composeHostRoute)).booleanValue();
    }
}
