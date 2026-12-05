package in.swiggy.android.feature.header;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.r;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.header.HeaderWidgetStateMachine", f = "HeaderWidgetStateMachine.kt", l = {r.ERROR_CODE_REQUEST_TIMEOUT, 414}, m = "resolveAndEmitInitialState", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HeaderWidgetStateMachine$resolveAndEmitInitialState$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BusinessLine f48887a;
    public in.swiggy.android.tejas.feature.header.model.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.commonapp_kit.feature.header.e f48888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f48889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f48890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f48891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f48892g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderWidgetStateMachine$resolveAndEmitInitialState$1(d dVar, kotlin.coroutines.d dVar2) {
        super(dVar2);
        this.f48891f = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48890e = obj;
        this.f48892g |= Integer.MIN_VALUE;
        return this.f48891f.j(null, false, this);
    }
}
