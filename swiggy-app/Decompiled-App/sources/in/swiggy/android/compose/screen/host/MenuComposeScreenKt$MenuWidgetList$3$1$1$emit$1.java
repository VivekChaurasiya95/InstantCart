package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuWidgetList$3$1$1", f = "MenuComposeScreen.kt", l = {1009, 1014, 1024}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuComposeScreenKt$MenuWidgetList$3$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f34296a;
    public final /* synthetic */ gb b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34297c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeScreenKt$MenuWidgetList$3$1$1$emit$1(gb gbVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.b = gbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f34296a = obj;
        this.f34297c |= Integer.MIN_VALUE;
        return this.b.b(null, this);
    }
}
