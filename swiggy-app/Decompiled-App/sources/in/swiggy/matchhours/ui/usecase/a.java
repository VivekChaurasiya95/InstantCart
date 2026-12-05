package in.swiggy.matchhours.ui.usecase;

import com.airbnb.lottie.j0;
import in.swiggy.android.composer.common.m;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.widget.multisizemxn.item.d;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.o;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DLSLottieAnimationView f85304a;
    public final o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f85305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f85306d;

    public a(DLSLottieAnimationView dLSLottieAnimationView, o oVar) {
        this.f85304a = dLSLottieAnimationView;
        this.b = oVar;
    }

    public final void a(d dVar) {
        DLSLottieAnimationView dLSLottieAnimationView = this.f85304a;
        j0 j0Var = new j0(dLSLottieAnimationView);
        Map map = (Map) dVar.f75923i.b;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                j0Var.a((String) entry.getKey(), (String) entry.getValue());
            }
        }
        dLSLottieAnimationView.setTextDelegate(j0Var);
    }
}
