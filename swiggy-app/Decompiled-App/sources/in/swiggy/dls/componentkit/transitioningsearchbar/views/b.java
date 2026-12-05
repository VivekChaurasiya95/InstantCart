package in.swiggy.dls.componentkit.transitioningsearchbar.views;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82228a;
    public final /* synthetic */ TransitioningSearchBar b;

    public /* synthetic */ b(TransitioningSearchBar transitioningSearchBar, int i2) {
        this.f82228a = i2;
        this.b = transitioningSearchBar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f82228a;
        TransitioningSearchBar transitioningSearchBar = this.b;
        switch (i2) {
            case 0:
                transitioningSearchBar.b.f80704g.setVisibility(8);
                break;
            default:
                transitioningSearchBar.b.f80704g.setVisibility(8);
                break;
        }
        return Unit.f87273a;
    }
}
