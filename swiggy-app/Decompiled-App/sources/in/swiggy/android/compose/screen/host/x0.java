package in.swiggy.android.compose.screen.host;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x0 implements io.reactivex.functions.b, androidx.navigationevent.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35854a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x0(Object obj, int i2) {
        this.f35854a = i2;
        this.b = obj;
    }

    @Override // androidx.navigationevent.n
    public void a() {
        NavigationBackOutcome navigationBackOutcome;
        ComposeHostActivity composeHostActivity = (ComposeHostActivity) this.b;
        int i2 = ComposeHostActivity.F;
        h3 h3Var = composeHostActivity.J0().f35821a;
        if (h3Var == null || (navigationBackOutcome = (NavigationBackOutcome) h3Var.f34996e.b(new lc(4, h3Var, null))) == null) {
            navigationBackOutcome = NavigationBackOutcome.AtActivityRoot;
        }
        if (navigationBackOutcome == NavigationBackOutcome.AtActivityRoot) {
            composeHostActivity.finish();
        }
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f35854a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((ComposeCollectionViewModel$observeFavouriteChanges$1) ((Function1) obj2)).invoke(obj);
                break;
            case 1:
                ((in.swiggy.android.commonsui.ui.arch.b) obj2).invoke(obj);
                break;
            case 2:
            default:
                ((l5) obj2).invoke(obj);
                break;
            case 3:
                ((l5) obj2).invoke(obj);
                break;
        }
    }
}
