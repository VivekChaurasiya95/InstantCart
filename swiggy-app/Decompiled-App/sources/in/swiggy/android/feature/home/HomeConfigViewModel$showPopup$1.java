package in.swiggy.android.feature.home;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.home.HomeConfigViewModel", f = "HomeConfigViewModel.kt", l = {168, 179, 188, 191}, m = "showPopup", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HomeConfigViewModel$showPopup$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f48962a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f48963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f48965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f48966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f48967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f48968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BusinessLine f48969i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f48970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f48971k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f48972l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeConfigViewModel$showPopup$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f48971k = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48970j = obj;
        this.f48972l |= Integer.MIN_VALUE;
        return this.f48971k.p(false, 0, null, this);
    }
}
