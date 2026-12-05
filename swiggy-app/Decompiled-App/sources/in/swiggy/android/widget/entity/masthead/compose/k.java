package in.swiggy.android.widget.entity.masthead.compose;

import androidx.compose.ui.q;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71302a;
    public final /* synthetic */ in.swiggy.android.widget.entity.masthead.compose.kit.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RatingAssetBracket f71303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f71304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f71305e;

    public /* synthetic */ k(in.swiggy.android.widget.entity.masthead.compose.kit.m mVar, RatingAssetBracket ratingAssetBracket, q qVar, int i2, int i3) {
        this.f71302a = i3;
        this.b = mVar;
        this.f71303c = ratingAssetBracket;
        this.f71304d = qVar;
        this.f71305e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f71302a;
        int i3 = this.f71305e;
        q qVar = this.f71304d;
        RatingAssetBracket ratingAssetBracket = this.f71303c;
        in.swiggy.android.widget.entity.masthead.compose.kit.m mVar = this.b;
        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                m.o(mVar, ratingAssetBracket, qVar, mVar2, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                m.n(mVar, ratingAssetBracket, qVar, mVar2, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
