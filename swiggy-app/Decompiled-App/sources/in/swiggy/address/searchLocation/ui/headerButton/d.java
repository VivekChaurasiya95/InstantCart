package in.swiggy.address.searchLocation.ui.headerButton;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28806a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f28807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f28808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f28809e;

    public /* synthetic */ d(d0 d0Var, androidx.compose.animation.core.b bVar, View view, Function0 function0, int i2) {
        this.f28806a = i2;
        this.b = d0Var;
        this.f28807c = bVar;
        this.f28808d = view;
        this.f28809e = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f28806a) {
            case 0:
                n.w(this.b, null, null, new OutlinedAddressButtonKt$OutlinedAddressButton$2$1$1(this.f28807c, this.f28808d, this.f28809e, null), 3);
                break;
            default:
                n.w(this.b, null, null, new OutlinedAddressTileKt$OutlinedAddressTile$2$1$1(this.f28807c, this.f28808d, this.f28809e, null), 3);
                break;
        }
        return Unit.f87273a;
    }
}
