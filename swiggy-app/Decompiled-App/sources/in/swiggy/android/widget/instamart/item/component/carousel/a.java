package in.swiggy.android.widget.instamart.item.component.carousel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73922a;
    public final /* synthetic */ ListingMediaPagerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f73923c;

    public /* synthetic */ a(ListingMediaPagerView listingMediaPagerView, int i2, int i3) {
        this.f73922a = i3;
        this.b = listingMediaPagerView;
        this.f73923c = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f73922a;
        int i3 = this.f73923c;
        ListingMediaPagerView listingMediaPagerView = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.mxn_common.helpers.b bVar = ListingMediaPagerView.K;
                listingMediaPagerView.m(i3);
                break;
            default:
                in.swiggy.android.mxn_common.helpers.b bVar2 = ListingMediaPagerView.K;
                listingMediaPagerView.m(i3);
                break;
        }
        return Unit.f87273a;
    }
}
