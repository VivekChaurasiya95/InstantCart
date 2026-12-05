package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import android.view.View;
import in.swiggy.dls.componentkit.databinding.m2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81290a;
    public final /* synthetic */ androidx.compose.foundation.text.contextmenu.provider.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m2 f81291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OrderTrackingStatusCardView f81292d;

    public /* synthetic */ m(androidx.compose.foundation.text.contextmenu.provider.d dVar, m2 m2Var, OrderTrackingStatusCardView orderTrackingStatusCardView, int i2) {
        this.f81290a = i2;
        this.b = dVar;
        this.f81291c = m2Var;
        this.f81292d = orderTrackingStatusCardView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f81290a;
        OrderTrackingStatusCardView orderTrackingStatusCardView = this.f81292d;
        m2 m2Var = this.f81291c;
        androidx.compose.foundation.text.contextmenu.provider.d dVar = this.b;
        switch (i2) {
            case 0:
                int i3 = OrderTrackingStatusCardView.N;
                dVar.invoke(new WeakReference(view), Boolean.valueOf(Intrinsics.e(m2Var, orderTrackingStatusCardView.minimizedSecondaryCtaPillBinding)));
                break;
            default:
                int i4 = OrderTrackingStatusCardView.N;
                dVar.invoke(new WeakReference(view), Boolean.valueOf(Intrinsics.e(m2Var, orderTrackingStatusCardView.minimizedSecondaryCtaPillBinding)));
                break;
        }
    }
}
