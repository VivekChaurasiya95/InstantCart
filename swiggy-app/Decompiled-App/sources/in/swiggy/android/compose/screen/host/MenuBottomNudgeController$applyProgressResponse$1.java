package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuBottomNudgeController", f = "MenuBottomNudgeController.kt", l = {610}, m = "applyProgressResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuBottomNudgeController$applyProgressResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Restaurant f34081a;
    public NudgeOfferDetails b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f34082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public NudgeOfferDetails f34083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f34084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Iterator f34085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34088i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f34089j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f34090k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f34091l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ z7 f34092m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuBottomNudgeController$applyProgressResponse$1(z7 z7Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f34092m = z7Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f34091l = obj;
        this.n |= Integer.MIN_VALUE;
        return z7.a(this.f34092m, null, null, null, this);
    }
}
