package in.swiggy.android.food.pageviewmodels;

import androidx.lifecycle.ViewModelKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50926a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f50927c;

    public /* synthetic */ c(y yVar, boolean z) {
        this.f50926a = 0;
        this.f50927c = z;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f50926a;
        boolean z = this.f50927c;
        y yVar = this.b;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i2) {
            case 0:
                if (z && zBooleanValue) {
                    yVar.f6 = true;
                } else if (!z || !yVar.A4) {
                    if (!z || !yVar.O5()) {
                        if (!z || yVar.f6) {
                            if (z) {
                                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), null, null, new FoodDiscoveryFragmentViewModel$handleHomeConfigData$2$1(yVar, null), 3);
                            }
                            if (yVar.f4 || yVar.s.f64514f || !com.facebook.appevents.j.O(yVar.f50971j.getValue("enable_food_page_cppopup"), com.facebook.appevents.j.O("true", true))) {
                                yVar.g6 = true;
                            } else {
                                yVar.W6();
                            }
                        }
                    }
                }
                break;
            case 1:
                if (yVar.G5 && !zBooleanValue && com.facebook.appevents.j.O(yVar.f50971j.getValue("enable_food_page_cppopup"), com.facebook.appevents.j.O("true", true)) && !z && yVar.g6) {
                    yVar.W6();
                }
                break;
            default:
                in.swiggy.android.discovery.overlay.a aVarX4 = yVar.X4();
                boolean z2 = z ? false : zBooleanValue;
                boolean z3 = yVar.V4.b;
                aVarX4.a(z2);
                in.swiggy.android.food.utils.m mVarO5 = yVar.o5();
                if (z) {
                    zBooleanValue = false;
                }
                mVarO5.c(zBooleanValue);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(y yVar, boolean z, int i2) {
        this.f50926a = i2;
        this.b = yVar;
        this.f50927c = z;
    }
}
