package in.swiggy.android.widget.deal.and.offer.compose;

import in.swiggy.android.widget.compose.kit.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70078a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f70079c;

    public /* synthetic */ i(String str, y yVar) {
        this.f70078a = 0;
        this.f70079c = str;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f70078a;
        String str = this.f70079c;
        y yVar = this.b;
        switch (i2) {
            case 0:
                if (str != null) {
                    yVar.f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.g(str));
                }
                break;
            case 1:
                yVar.f69998a.invoke(new in.swiggy.android.widget.image.compose.a(str));
                break;
            case 2:
                yVar.f69998a.invoke(new in.swiggy.android.widget.lottie.compose.d(str));
                break;
            case 3:
                yVar.f69998a.invoke(new in.swiggy.android.widget.lottie.compose.d(str));
                break;
            case 4:
                yVar.f69998a.invoke(new in.swiggy.android.widget.stacked.widget.compose.kit.j(str));
                break;
            default:
                yVar.f69998a.invoke(new in.swiggy.android.widget.stacked.widget.compose.kit.k(str));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i(y yVar, String str, int i2) {
        this.f70078a = i2;
        this.b = yVar;
        this.f70079c = str;
    }
}
