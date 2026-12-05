package in.swiggy.android.mvvm.viewmodels;

import android.text.SpannableString;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements kotlin.jvm.functions.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58124a;
    public final /* synthetic */ k b;

    public /* synthetic */ i(k kVar, int i2) {
        this.f58124a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.i
    public final Object d(SpannableString spannableString, Integer num, Integer num2, Float f2, Boolean bool, Object obj, Boolean bool2, Object obj2, Integer num3) {
        boolean zEquals;
        int i2 = this.f58124a;
        k kVar = this.b;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                String str = (String) obj;
                boolean zBooleanValue = bool2.booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                int iIntValue2 = num3.intValue();
                ObservableBoolean observableBoolean = kVar.J;
                ObservableBoolean observableBoolean2 = kVar.Q;
                ObservableInt observableInt = kVar.d2;
                ObservableInt observableInt2 = kVar.R;
                observableBoolean.f(!StringsKt.T(spannableString));
                if (zBooleanValue) {
                    kVar.K.f(kVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_98dp));
                }
                ObservableBoolean observableBoolean3 = kVar.c2;
                if (zBooleanValue2) {
                    observableBoolean3.f(true);
                    observableInt2.f(in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light);
                    observableInt.f(in.swiggy.android.dls.g.slateAlpha45);
                } else {
                    observableBoolean3.f(false);
                    observableInt2.f(in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark);
                    observableInt.f(in.swiggy.android.dls.g.slateAlpha92);
                }
                if (StringsKt.T(spannableString)) {
                    observableBoolean2.f(false);
                } else {
                    IFeatureFlags iFeatureFlagsO4 = kVar.o4();
                    in.swiggy.android.commons.utils.a aVar = kVar.n2;
                    if (aVar == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
                        String value = iFeatureFlagsO4.getValue("lpg_app");
                        if (value == null) {
                            value = "old";
                        }
                        zEquals = value.equals("new");
                    } else {
                        zEquals = false;
                    }
                    observableBoolean2.f(!zEquals);
                    kVar.B.f(spannableString.toString());
                }
                kVar.L.f(iIntValue);
                in.swiggy.android.discovery.b.D(str, new androidx.compose.foundation.lazy.b0(iIntValue2, kVar, 12));
                kVar.x4();
                kVar.M.f(Boolean.valueOf(!(str == null || str.length() == 0)));
                return Unit.f87273a;
            default:
                l lVar = (l) kVar;
                int iIntValue3 = num.intValue();
                String str2 = (String) obj;
                boolean zBooleanValue3 = bool2.booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                ObservableBoolean observableBoolean4 = lVar.J;
                ObservableInt observableInt3 = lVar.d2;
                ObservableInt observableInt4 = lVar.R;
                observableBoolean4.f(!StringsKt.T(spannableString));
                if (zBooleanValue3) {
                    lVar.K.f(lVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_98dp));
                }
                ObservableBoolean observableBoolean5 = lVar.c2;
                if (zBooleanValue4) {
                    observableBoolean5.f(true);
                    observableInt4.f(in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light);
                    observableInt3.f(in.swiggy.android.dls.g.slateAlpha45);
                } else {
                    observableBoolean5.f(false);
                    observableInt4.f(in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark);
                    observableInt3.f(in.swiggy.android.dls.g.slateAlpha92);
                }
                boolean zT = StringsKt.T(spannableString);
                ObservableBoolean observableBoolean6 = lVar.Q;
                if (zT) {
                    observableBoolean6.f(false);
                } else {
                    observableBoolean6.f(true);
                    lVar.B.f(spannableString.toString());
                }
                lVar.L.f(iIntValue3);
                if (str2 != null && !StringsKt.T(str2) && !StringsKt.T(str2)) {
                    lVar.v2.f(in.swiggy.android.commons.utils.contextservice.c.i(0, lVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp), 224, lVar.V3(), null, str2, false, false));
                    lVar.f2.f(lVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                }
                lVar.x4();
                lVar.M.f(Boolean.valueOf(!(str2 == null || str2.length() == 0)));
                return Unit.f87273a;
        }
    }
}
