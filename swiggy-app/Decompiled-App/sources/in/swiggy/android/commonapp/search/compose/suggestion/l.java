package in.swiggy.android.commonapp.search.compose.suggestion;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31788a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f31789c;

    public /* synthetic */ l(in.swiggy.android.widget.compose.kit.y yVar, int i2, int i3) {
        this.f31788a = i3;
        this.b = yVar;
        this.f31789c = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f31788a;
        int i3 = this.f31789c;
        in.swiggy.android.widget.compose.kit.y yVar = this.b;
        switch (i2) {
            case 0:
                yVar.f69998a.invoke(new i(i3));
                break;
            default:
                yVar.f69998a.invoke(new in.swiggy.android.widget.menu.header.compose.kit.v(i3));
                break;
        }
        return Unit.f87273a;
    }
}
