package in.swiggy.android.widget.deal.and.offer.compose;

import in.swiggy.android.widget.instamart.item.grid.viewModel.c0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70075a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f70076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f70077d;

    public /* synthetic */ h(int i2, Function1 function1, boolean z) {
        this.b = z;
        this.f70077d = function1;
        this.f70076c = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f70075a;
        Object obj = this.f70077d;
        int iD = this.f70076c;
        boolean z = this.b;
        switch (i2) {
            case 0:
                Function1 function1 = (Function1) obj;
                if (!z) {
                    function1.invoke(Integer.valueOf(iD));
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.instamart.item.dependencies.a aVar = ((c0) obj).p0;
                if (z) {
                    iD = kotlin.ranges.r.d(iD, aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_214dp), aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_231dp));
                }
                return Integer.valueOf(iD);
        }
    }

    public /* synthetic */ h(boolean z, int i2, c0 c0Var) {
        this.b = z;
        this.f70076c = i2;
        this.f70077d = c0Var;
    }
}
