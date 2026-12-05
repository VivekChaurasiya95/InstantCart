package in.swiggy.android.commonsui.bindingadapters;

import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import in.swiggy.android.widget.instamart.item.component.ImageContainerV4View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32144a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b0(Object obj, Ref$IntRef ref$IntRef, int i2, LottieAnimationView lottieAnimationView) {
        this.f32144a = 0;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f32144a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return Unit.f87273a;
            case 1:
                in.swiggy.android.widget.grid.open.item.v4.compose.factory.i iVar = obj instanceof in.swiggy.android.widget.grid.open.item.v4.compose.factory.i ? (in.swiggy.android.widget.grid.open.item.v4.compose.factory.i) obj : null;
                if (iVar != null) {
                    return iVar.v;
                }
                return null;
            case 2:
                int i3 = ImageContainerV4View.o;
                return (View) obj;
            default:
                return (View) obj;
        }
    }

    public /* synthetic */ b0(Object obj, int i2) {
        this.f32144a = i2;
        this.b = obj;
    }
}
