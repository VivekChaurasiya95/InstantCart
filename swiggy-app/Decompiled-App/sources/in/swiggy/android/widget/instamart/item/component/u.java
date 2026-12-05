package in.swiggy.android.widget.instamart.item.component;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class u implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74103a;
    public final /* synthetic */ in.swiggy.android.widget_instamart_item.databinding.j b;

    public /* synthetic */ u(in.swiggy.android.widget_instamart_item.databinding.j jVar, int i2) {
        this.f74103a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f74103a;
        in.swiggy.android.widget_instamart_item.databinding.j jVar = this.b;
        switch (i2) {
            case 0:
                int i3 = OpenFullItemV3Component.f73821l;
                break;
            case 1:
                int i4 = OpenItemV3Component.n;
                break;
            default:
                int i5 = OpenItemV3CrossSellComponent.f73846h;
                break;
        }
        return jVar.f79130a;
    }
}
