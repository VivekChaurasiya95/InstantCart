package in.swiggy.android.categoryTab;

import android.view.View;
import android.widget.ImageView;
import androidx.activity.f0;
import androidx.compose.foundation.lazy.b0;
import in.swiggy.android.bottombar.j;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.dls.filterchip.dropdown.q;
import in.swiggy.android.track.v4.viewmodels.widgetvm.z;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31071a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f31073d;

    public /* synthetic */ e(OrderTrackingStatusCardView orderTrackingStatusCardView, List list, int i2, z zVar) {
        this.f31071a = 2;
        this.f31072c = list;
        this.b = i2;
        this.f31073d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f31071a;
        Object obj = this.f31073d;
        int i3 = this.b;
        Object obj2 = this.f31072c;
        switch (i2) {
            case 0:
                TopNavigationTabBarV2 topNavigationTabBarV2 = (TopNavigationTabBarV2) obj2;
                j jVar = (j) obj;
                h hVar = topNavigationTabBarV2.q;
                if (hVar != null) {
                    topNavigationTabBarV2.w = i3;
                    in.swiggy.android.discovery.category.c cVar = (in.swiggy.android.discovery.category.c) ((f0) hVar).b;
                    if (cVar.n) {
                        in.swiggy.android.deeplink.interfaces.b bVar = cVar.f41670l;
                        String str = jVar.t;
                        if (str == null) {
                            str = "";
                        }
                        cVar.f41671m.setValue(new l(new in.swiggy.android.mvvm.home.l(((in.swiggy.android.deeplinks.a) bVar).e(str), new b0(cVar, i3, 9))));
                        break;
                    }
                }
                break;
            case 1:
                q qVar = (q) obj2;
                Integer num = (Integer) obj;
                com.facebook.appevents.codeless.i iVar = qVar.f45075g;
                if (iVar != null && (iVar instanceof in.swiggy.android.dls.filterchip.dropdown.h) && num != null && i3 == num.intValue()) {
                    qVar.dismiss();
                }
                break;
            default:
                List list = (List) obj2;
                z zVar = (z) obj;
                int i4 = OrderTrackingStatusCardView.N;
                int i5 = OrderTrackingStatusCardView.N;
                if (i3 >= 0) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= 0 && i6 < list.size()) {
                            ImageView imageView = (ImageView) list.get(i6);
                            if (imageView != null) {
                                imageView.setImageResource(in.swiggy.dls.componentkit.f.dls_ck_star_filled);
                            }
                        }
                        if (i6 != i3) {
                            i6++;
                        }
                    }
                }
                zVar.invoke(Integer.valueOf(i3 + 1));
                break;
        }
    }

    public /* synthetic */ e(Object obj, int i2, Object obj2, int i3) {
        this.f31071a = i3;
        this.f31072c = obj;
        this.b = i2;
        this.f31073d = obj2;
    }
}
