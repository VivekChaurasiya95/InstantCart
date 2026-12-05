package in.swiggy.android.instamart.crosssell.core;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.crosssell.core.IMCrossSellCoordinator", f = "IMCrossSellCoordinator.kt", l = {277, 303}, m = "showCrossSell", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class IMCrossSellCoordinator$showCrossSell$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f53462a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f53463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f53464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f53465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f53466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.widget.instamart.item.kit.interfaces.c f53467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f53468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f53469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f53470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f53471k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e f53472l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f53473m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCrossSellCoordinator$showCrossSell$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f53472l = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f53471k = obj;
        this.f53473m |= Integer.MIN_VALUE;
        return this.f53472l.d(null, null, null, null, null, false, null, false, null, this);
    }
}
