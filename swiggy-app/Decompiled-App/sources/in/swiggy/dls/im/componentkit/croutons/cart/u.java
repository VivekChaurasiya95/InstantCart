package in.swiggy.dls.im.componentkit.croutons.cart;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import kotlin.Unit;
import org.apache.commons.io.input.ReadAheadInputStream;
import zihjx.chmha;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83589a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f83590c;

    public /* synthetic */ u(int i2, Object obj, Object obj2) {
        this.f83589a = i2;
        this.b = obj;
        this.f83590c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f83589a;
        Object obj = this.f83590c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                InstamartCartCroutonV2.n((f) obj2, (InstamartCartCroutonV2) obj);
                break;
            case 1:
                in.swiggy.matchhours.ui.animation.slide.a aVar = (in.swiggy.matchhours.ui.animation.slide.a) obj2;
                View view = aVar.f85217a;
                view.setTranslationX(view.getWidth());
                view.setVisibility(0);
                ViewPropertyAnimator listener = view.animate().translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(500L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new in.swiggy.matchhours.ui.animation.expand.a((in.swiggy.matchhours.ui.animation.i) obj, 1));
                aVar.b = listener;
                if (listener != null) {
                    listener.start();
                }
                break;
            case 2:
                ((kotlinx.coroutines.selects.d) ((kotlinx.coroutines.selects.e) obj2)).g((kotlinx.coroutines.selects.a) obj, Unit.f87273a);
                break;
            case 3:
                ((ReadAheadInputStream) obj2).lambda$readAsync$1((byte[]) obj);
                break;
            default:
                ((chmha) obj2).rmqfk((String) obj);
                break;
        }
    }
}
