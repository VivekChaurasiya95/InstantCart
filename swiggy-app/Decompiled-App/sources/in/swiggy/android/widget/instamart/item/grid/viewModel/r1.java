package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import in.swiggy.android.perfkit.mediapolicy.MediaIntent;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.dls.im.componentkit.items.MediaPlaybackIntent;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class r1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74284a;
    public final /* synthetic */ w1 b;

    public /* synthetic */ r1(w1 w1Var, int i2) {
        this.f74284a = i2;
        this.b = w1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        in.swiggy.android.perfkit.mediapolicy.c cVarA;
        int i2 = this.f74284a;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                View view = (View) obj;
                view.getClass();
                w1Var.k1(view);
                return Unit.f87273a;
            case 1:
                w1Var.X = (in.swiggy.dls.im.componentkit.items.z) obj;
                return Unit.f87273a;
            case 2:
                MediaPlaybackIntent mediaPlaybackIntent = (MediaPlaybackIntent) obj;
                mediaPlaybackIntent.getClass();
                if (mediaPlaybackIntent == MediaPlaybackIntent.USER_INITIATED) {
                    z = false;
                } else {
                    i0 i0Var = w1Var.S;
                    z = (i0Var == null || (cVarA = i0Var.a(MediaIntent.AUTOMATIC)) == null) ? true : cVarA.f61921a;
                }
                return Boolean.valueOf(z);
            default:
                String str = (String) obj;
                str.getClass();
                w1Var.f74185k.c(kotlin.collections.p0.e(new Pair("IS_DYNAMIC_HEIGHT", Boolean.TRUE), new Pair("CROSS_BUTTON_POSITION", PopUpWidgetCrossButtonPosition.TOP_RIGHT), new Pair("SEND_GENERIC_DYNAMIC_WIDGET_EVENTS", Boolean.FALSE)), "OPEN_WEB_VIEW_HALF_CARD", str);
                return Unit.f87273a;
        }
    }
}
