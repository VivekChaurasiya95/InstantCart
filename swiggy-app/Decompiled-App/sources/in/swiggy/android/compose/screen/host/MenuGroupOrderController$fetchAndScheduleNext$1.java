package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuGroupOrderController", f = "MenuGroupOrderController.kt", l = {446, 465}, m = "fetchAndScheduleNext", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuGroupOrderController$fetchAndScheduleNext$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f34432a;
    public Ref$BooleanRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ref$BooleanRef f34433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ref$BooleanRef f34434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f34435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ oc f34436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34437g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuGroupOrderController$fetchAndScheduleNext$1(oc ocVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f34436f = ocVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f34435e = obj;
        this.f34437g |= Integer.MIN_VALUE;
        return oc.a(this.f34436f, false, this);
    }
}
