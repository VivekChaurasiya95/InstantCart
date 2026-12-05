package in.swiggy.android.feature.home;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.feature.home.model.pageconfig.f;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.home.HomeConfigViewModel", f = "HomeConfigViewModel.kt", l = {269, 272}, m = "showDynamicWidget", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HomeConfigViewModel$showDynamicWidget$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BusinessLine f48952a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f48955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f48956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f48957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f48958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f48959i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeConfigViewModel$showDynamicWidget$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f48958h = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f48957g = obj;
        this.f48959i |= Integer.MIN_VALUE;
        return this.f48958h.m(null, 0, 0, null, false, this);
    }
}
