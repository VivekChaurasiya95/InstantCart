package in.swiggy.android.widget.instamart.item.component;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class w0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74114a;
    public final /* synthetic */ SwitchItemAnimationOverlayView b;

    public /* synthetic */ w0(SwitchItemAnimationOverlayView switchItemAnimationOverlayView, int i2) {
        this.f74114a = i2;
        this.b = switchItemAnimationOverlayView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f74114a;
        SwitchItemAnimationOverlayView switchItemAnimationOverlayView = this.b;
        switch (i2) {
            case 0:
                SwitchItemAnimationOverlayView.t(switchItemAnimationOverlayView);
                break;
            case 1:
                Function0 function0 = switchItemAnimationOverlayView.u;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                Function0 function1 = switchItemAnimationOverlayView.v;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
        }
        return Unit.f87273a;
    }
}
