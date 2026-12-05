package in.swiggy.android.compose.instamart.giftcard.customization.viewmodel;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mndutils.interfaces.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33362a;
    public final /* synthetic */ j b;

    public /* synthetic */ h(j jVar, int i2) {
        this.f33362a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f33362a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                int i3 = in.swiggy.android.commonsui.ui.h.connection_error;
                j jVar2 = this.b;
                in.swiggy.android.viewmodelfactoryutils.error.j jVar3 = new in.swiggy.android.viewmodelfactoryutils.error.j(i3, "", null, new GiftCardCustomizationViewModel$instamartErrorViewModelFactory$2$1(0, jVar2, j.class, "load", "load()V", 0), new h(jVar2, 3));
                jVar2.f33371k.injectMembers(jVar3);
                return jVar3;
            case 1:
                return in.swiggy.android.commonsui.utils.dls.j.a(jVar.f33368h, BusinessLine.Instamart, null, null, false, false, 1022);
            case 2:
                return new in.swiggy.android.compose.instamart.error.b((in.swiggy.android.viewmodelfactoryutils.error.j) jVar.q.getF87262a(), ViewModelKt.getViewModelScope(jVar));
            default:
                Object obj = jVar.f33370j.get();
                obj.getClass();
                ((p) obj).q("store-item-view-instamart", false);
                return Unit.f87273a;
        }
    }
}
