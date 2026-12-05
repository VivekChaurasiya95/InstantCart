package in.swiggy.android.compose.screen.host;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hb implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35014a;
    public final /* synthetic */ View b;

    public /* synthetic */ hb(View view, int i2) {
        this.f35014a = i2;
        this.b = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zHasWindowFocus;
        int i2 = this.f35014a;
        View view = this.b;
        switch (i2) {
            case 0:
                zHasWindowFocus = view.hasWindowFocus();
                break;
            default:
                zHasWindowFocus = view.hasWindowFocus();
                break;
        }
        return Boolean.valueOf(zHasWindowFocus);
    }
}
