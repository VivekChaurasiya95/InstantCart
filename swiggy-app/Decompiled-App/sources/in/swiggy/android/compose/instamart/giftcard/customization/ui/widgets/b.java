package in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import in.swiggy.android.compose.screen.host.zg;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.widget.grid.dish.first.compose.t;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33318a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33319c;

    public /* synthetic */ b(String str, int i2, int i3) {
        this.f33318a = i3;
        this.b = str;
        this.f33319c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (this.f33318a) {
            case 0:
                num.intValue();
                f.a(this.b, mVar, j.t(this.f33319c | 1));
                break;
            case 1:
                num.getClass();
                zg.c(this.b, this.f33319c, mVar, j.t(1));
                break;
            case 2:
                num.intValue();
                in.swiggy.android.composer.feature.shoppingList.ui.a.b(this.b, mVar, j.t(this.f33319c | 1));
                break;
            case 3:
                num.getClass();
                l.e(this.b, this.f33319c, mVar, j.t(1));
                break;
            case 4:
                num.intValue();
                h.c(this.b, mVar, j.t(this.f33319c | 1));
                break;
            default:
                num.intValue();
                t.j(this.b, mVar, j.t(this.f33319c | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(String str, int i2, int i3, int i4) {
        this.f33318a = i4;
        this.b = str;
        this.f33319c = i2;
    }
}
