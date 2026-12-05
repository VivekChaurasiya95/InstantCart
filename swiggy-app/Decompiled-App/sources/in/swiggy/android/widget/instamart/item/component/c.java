package in.swiggy.android.widget.instamart.item.component;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73896a;
    public final /* synthetic */ BaseItemV4Component b;

    public /* synthetic */ c(BaseItemV4Component baseItemV4Component, int i2) {
        this.f73896a = i2;
        this.b = baseItemV4Component;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f73896a;
        BaseItemV4Component baseItemV4Component = this.b;
        switch (i2) {
            case 0:
                int i3 = BaseItemV4Component.v;
                return baseItemV4Component;
            case 1:
                BaseItemV4Component.w(baseItemV4Component);
                return Unit.f87273a;
            default:
                int i4 = BaseItemV4Component.v;
                androidx.viewbinding.a aVarR = baseItemV4Component.r();
                baseItemV4Component.t(aVarR);
                return aVarR;
        }
    }
}
