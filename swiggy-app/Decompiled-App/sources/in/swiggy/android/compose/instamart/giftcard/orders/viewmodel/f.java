package in.swiggy.android.compose.instamart.giftcard.orders.viewmodel;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.viewmodelfactoryutils.error.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33469a;
    public final /* synthetic */ h b;

    public /* synthetic */ f(h hVar, int i2) {
        this.f33469a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f33469a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                int i3 = in.swiggy.android.commonsui.ui.h.connection_error;
                h hVar2 = this.b;
                j jVar = new j(i3, "", null, new GiftCardOrdersViewModel$instamartErrorViewModelFactory$2$1(0, hVar2, h.class, "retry", "retry()V", 0), new f(hVar2, 2));
                hVar2.f33478k.injectMembers(jVar);
                return jVar;
            case 1:
                return new in.swiggy.android.compose.instamart.error.b((j) hVar.n.getF87262a(), ViewModelKt.getViewModelScope(hVar));
            default:
                Object obj = hVar.f33475h.get();
                obj.getClass();
                ((p) obj).q("store-item-view-instamart", false);
                return Unit.f87273a;
        }
    }
}
