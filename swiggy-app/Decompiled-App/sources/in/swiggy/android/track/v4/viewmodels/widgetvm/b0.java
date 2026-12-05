package in.swiggy.android.track.v4.viewmodels.widgetvm;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67657a;
    public final /* synthetic */ d0 b;

    public /* synthetic */ b0(d0 d0Var, int i2) {
        this.f67657a = i2;
        this.b = d0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67657a;
        d0 d0Var = this.b;
        switch (i2) {
            case 0:
                IFeatureFlags iFeatureFlags = d0Var.n;
                SharedPreferences sharedPreferences = d0Var.C0;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                iFeatureFlags.getClass();
                boolean z = false;
                if (!in.swiggy.android.menupage.fragment.g.f56307c) {
                    if (Integer.valueOf(sharedPreferences.getInt("DeCXFTUETooltipShownCountV2", 0)).intValue() < com.facebook.appevents.j.S(4, iFeatureFlags.getValue("decx_freq_cap"))) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                SharedPreferences sharedPreferences2 = d0Var.C0;
                if (sharedPreferences2 != null) {
                    return Boolean.valueOf(in.swiggy.android.orderdetails.utils.b.Z(sharedPreferences2, d0Var.n));
                }
                Intrinsics.l("sharedPreferences");
                throw null;
            default:
                if (((Boolean) d0Var.x1.getF87262a()).booleanValue()) {
                    SharedPreferences sharedPreferences3 = d0Var.C0;
                    if (sharedPreferences3 == null) {
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    }
                    com.facebook.appevents.internal.e.P(sharedPreferences3, "OrderInfoTooltipCTAClickedV2", Boolean.TRUE);
                }
                in.swiggy.android.track.v4.data.statuswidget.model.l lVar = d0Var.f67670d.f66661h;
                d0Var.Z3(lVar != null ? lVar.f66642d : null, lVar != null ? lVar.f66643e : null);
                return Unit.f87273a;
        }
    }
}
