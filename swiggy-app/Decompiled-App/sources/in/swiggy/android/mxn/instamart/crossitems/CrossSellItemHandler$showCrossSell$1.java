package in.swiggy.android.mxn.instamart.crossitems;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.instamart.crossitems.CrossSellItemHandler", f = "CrossSellItemHandler.kt", l = {327, 337}, m = "showCrossSell", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CrossSellItemHandler$showCrossSell$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f59768a;
    public in.swiggy.android.widget.instamart.item.kit.interfaces.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f59769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f59770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f59772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f59773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f59774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f59775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f59776j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossSellItemHandler$showCrossSell$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f59775i = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f59774h = obj;
        this.f59776j |= Integer.MIN_VALUE;
        return this.f59775i.g(null, null, null, null, null, null, null, null, false, null, null, false, null, this);
    }
}
