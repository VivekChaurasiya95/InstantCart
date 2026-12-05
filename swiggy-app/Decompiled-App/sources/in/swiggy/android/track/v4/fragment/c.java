package in.swiggy.android.track.v4.fragment;

import android.content.ClipData;
import android.content.ClipboardManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.track.n;
import in.swiggy.android.track.v4.navigation.i1;
import in.swiggy.android.track.v4.navigation.j1;
import in.swiggy.android.track.v4.navigation.p0;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66830a;
    public final /* synthetic */ TrackActionsFragment b;

    public /* synthetic */ c(TrackActionsFragment trackActionsFragment, int i2) {
        this.f66830a = i2;
        this.b = trackActionsFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f66830a;
        TrackActionsFragment trackActionsFragment = this.b;
        switch (i2) {
            case 0:
                ((Unit) obj).getClass();
                String string = trackActionsFragment.getString(n.delivery_instructions_saved);
                string.getClass();
                trackActionsFragment.v1(string);
                return Unit.f87273a;
            case 1:
                Map map = (Map) obj;
                map.getClass();
                trackActionsFragment.t1().T3(map);
                return Unit.f87273a;
            case 2:
                ((Unit) obj).getClass();
                trackActionsFragment.t1().V3("toast-delivery-instruction-success");
                String string2 = trackActionsFragment.getString(n.directions_to_reach_saved);
                string2.getClass();
                trackActionsFragment.v1(string2);
                return Unit.f87273a;
            case 3:
                String str = (String) obj;
                str.getClass();
                trackActionsFragment.u1(str);
                return Unit.f87273a;
            case 4:
                if (((Boolean) obj).booleanValue()) {
                    trackActionsFragment.t1().S3();
                }
                return Unit.f87273a;
            case 5:
                p0 p0Var = (p0) obj;
                p0Var.getClass();
                if (p0Var instanceof i1) {
                    in.swiggy.android.track.v4.deeplink.impl.f fVar = trackActionsFragment.P;
                    if (fVar == null) {
                        Intrinsics.l("trackDeeplinkNavigator");
                        throw null;
                    }
                    i1 i1Var = (i1) p0Var;
                    fVar.a(i1Var.f66874a, i1Var.b, i1Var.f66875c);
                } else if (p0Var instanceof j1) {
                    in.swiggy.android.navigation.a aVar = trackActionsFragment.R;
                    if (aVar == null) {
                        Intrinsics.l("navigation");
                        throw null;
                    }
                    FragmentActivity fragmentActivityRequireActivity = trackActionsFragment.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    j1 j1Var = (j1) p0Var;
                    aVar.f((AppCompatActivity) fragmentActivityRequireActivity, j1Var.f66878a, j1Var.b, "order_info_and_instructions", new e(trackActionsFragment, 1), false, BusinessLine.Food);
                }
                return Unit.f87273a;
            default:
                String str2 = (String) obj;
                str2.getClass();
                in.swiggy.android.track.v4.viewmodels.i iVarT1 = trackActionsFragment.t1();
                in.swiggy.android.analytics.interfaces.a aVar2 = iVarT1.f67508i;
                aVar2.d(aVar2.f(9999, "order_info_and_instructions", "click-copy-order-id", iVarT1.v, "-"));
                Object systemService = trackActionsFragment.requireContext().getSystemService("clipboard");
                systemService.getClass();
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Order ID", str2));
                return Unit.f87273a;
        }
    }
}
