package in.swiggy.android.accounts.toing;

import androidx.lifecycle.ViewModelKt;
import com.facebook.appevents.j;
import in.swiggy.android.accounts.servicelines.o;
import in.swiggy.android.accounts.viewmodel.a0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.composer.feature.referral.data.f1;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29699a;
    public final /* synthetic */ i b;

    public /* synthetic */ f(i iVar, int i2) {
        this.f29699a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29699a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.analytics_sdk.d) iVar.M.a().b).a(new o(20));
                return Unit.f87273a;
            case 1:
                iVar.F3.a().B();
                ((in.swiggy.android.accounts.fragmentservices.impl.f) iVar.D3).U(ViewModelKt.getViewModelScope(iVar), new f(iVar, 3));
                return Unit.f87273a;
            case 2:
                ((in.swiggy.android.accounts.fragmentservices.impl.f) iVar.D3).Y(iVar.T3);
                return Unit.f87273a;
            case 3:
                iVar.S4();
                return Unit.f87273a;
            case 4:
                iVar.s2 = true;
                a0 a0Var = iVar.F2;
                if (a0Var != null) {
                    a0Var.H.f(4);
                }
                ((in.swiggy.android.accounts.fragmentservices.impl.f) iVar.D3).a0(((in.swiggy.android.feature.web.a) iVar.G).K);
                return Unit.f87273a;
            case 5:
                in.swiggy.android.dochatbot.databinding.b bVar = iVar.Q3;
                if (bVar == null) {
                    Intrinsics.l("referralConfig");
                    throw null;
                }
                try {
                    String value = ((IFeatureFlags) bVar.b).getValue("android_toing_referral_static_configs");
                    if (value == null) {
                        value = "{\"refer_leading_icon\":\"Toing/Referral/Accountpage_refer.png\"}";
                    }
                    kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                    aVar.getClass();
                    return new f1(((in.swiggy.android.feature.toing.c) aVar.b(value, in.swiggy.android.feature.toing.c.Companion.serializer())).f50536a);
                } catch (Exception e2) {
                    w.l("ToingReferralConfigImpl", e2);
                    return new f1("");
                }
            case 6:
                String value2 = iVar.N.getValue("toing_refer_earn_new_badge_visibility");
                if (value2 == null) {
                    value2 = "true";
                }
                return Boolean.valueOf(j.O(value2, false));
            case 7:
                String value3 = iVar.N.getValue("toing_android_food_rating_app_rating");
                if (value3 == null) {
                    value3 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                return Boolean.valueOf(j.O(value3, false));
            case 8:
                iVar.F3.a().B();
                ((in.swiggy.android.accounts.fragmentservices.impl.f) iVar.D3).U(ViewModelKt.getViewModelScope(iVar), new f(iVar, 9));
                iVar.T1.f(8);
                return Unit.f87273a;
            case 9:
                iVar.S4();
                return Unit.f87273a;
            default:
                ((in.swiggy.android.analytics_sdk.d) iVar.M.a().b).a(new o(21));
                iVar.m5();
                return Unit.f87273a;
        }
    }
}
