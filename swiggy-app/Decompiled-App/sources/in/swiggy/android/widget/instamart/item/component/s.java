package in.swiggy.android.widget.instamart.item.component;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74052a;
    public final /* synthetic */ OpenFullItemV3Component b;

    public /* synthetic */ s(OpenFullItemV3Component openFullItemV3Component, int i2) {
        this.f74052a = i2;
        this.b = openFullItemV3Component;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f74052a;
        OpenFullItemV3Component openFullItemV3Component = this.b;
        switch (i2) {
            case 0:
                return OpenFullItemV3Component.n(openFullItemV3Component);
            case 1:
                return OpenFullItemV3Component.m(openFullItemV3Component);
            case 2:
                return OpenFullItemV3Component.l(openFullItemV3Component);
            default:
                return OpenFullItemV3Component.o(openFullItemV3Component);
        }
    }
}
