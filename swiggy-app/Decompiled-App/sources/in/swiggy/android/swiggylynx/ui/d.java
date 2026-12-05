package in.swiggy.android.swiggylynx.ui;

import android.content.Intent;
import android.net.Uri;
import android.widget.FrameLayout;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65941a;
    public final /* synthetic */ LynxActivity b;

    public /* synthetic */ d(LynxActivity lynxActivity, int i2) {
        this.f65941a = i2;
        this.b = lynxActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f65941a;
        LynxActivity lynxActivity = this.b;
        switch (i2) {
            case 0:
                SwiggyLynxWebView swiggyLynxWebView = lynxActivity.C0;
                if (swiggyLynxWebView != null) {
                    swiggyLynxWebView.k();
                }
                SwiggyLynxWebView swiggyLynxWebView2 = lynxActivity.C0;
                if (swiggyLynxWebView2 != null) {
                    swiggyLynxWebView2.reload();
                }
                return Unit.f87273a;
            case 1:
                SwiggyLynxWebView swiggyLynxWebView3 = lynxActivity.C0;
                if (swiggyLynxWebView3 != null) {
                    swiggyLynxWebView3.k();
                }
                SwiggyLynxWebView swiggyLynxWebView4 = lynxActivity.C0;
                if (swiggyLynxWebView4 != null) {
                    swiggyLynxWebView4.reload();
                }
                return Unit.f87273a;
            case 2:
                h hVar = LynxActivity.Companion;
                lynxActivity.x();
                return Unit.f87273a;
            case 3:
                h hVar2 = LynxActivity.Companion;
                lynxActivity.finish();
                return Unit.f87273a;
            case 4:
                h hVar3 = LynxActivity.Companion;
                return Boolean.valueOf(lynxActivity.J0().a(new Intent("android.intent.action.VIEW", Uri.parse("swiggy://stores/instamart").buildUpon().appendQueryParameter("addToBackStack", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).build()), lynxActivity, true) != null);
            case 5:
                FrameLayout frameLayout = lynxActivity.c1;
                return frameLayout != null ? frameLayout : lynxActivity.C0;
            case 6:
                return lynxActivity.I2;
            case 7:
                return Boolean.valueOf(lynxActivity.L2);
            case 8:
                h hVar4 = LynxActivity.Companion;
                lynxActivity.finish();
                return Unit.f87273a;
            case 9:
                h hVar5 = LynxActivity.Companion;
                String value = lynxActivity.K0().getValue("enable_lynx_keyboard_callback");
                if (value == null) {
                    value = "true";
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(value, true));
            case 10:
                h hVar6 = LynxActivity.Companion;
                lynxActivity.W0().b(lynxActivity, true);
                return Unit.f87273a;
            case 11:
                h hVar7 = LynxActivity.Companion;
                lynxActivity.x();
                return Unit.f87273a;
            case 12:
                h hVar8 = LynxActivity.Companion;
                LinkedHashMap linkedHashMap = in.swiggy.android.swiggylynx.utils.e.f66058a;
                return new in.swiggy.android.swiggylynx.usecase.f(lynxActivity);
            case 13:
                h hVar9 = LynxActivity.Companion;
                return in.swiggy.android.instamart.deeplink.b.c(lynxActivity.K0());
            case 14:
                h hVar10 = LynxActivity.Companion;
                return new in.swiggy.android.swiggylynx.mixpanel.b("LynxActivity", new d(lynxActivity, 5));
            case 15:
                h hVar11 = LynxActivity.Companion;
                try {
                    String value2 = lynxActivity.K0().getValue("im_cart_shimmer_changes_v2");
                    if (value2 == null) {
                        value2 = "{\"isEnabled\":false,\"shimmerTimeout\":10000}";
                    }
                    kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                    aVar.getClass();
                    return (in.swiggy.android.web.tejas.resources.j) aVar.b(value2, in.swiggy.android.web.tejas.resources.j.Companion.serializer());
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l(LynxActivity.class.getName(), e2);
                    return new in.swiggy.android.web.tejas.resources.j();
                }
            case 16:
                lynxActivity.finish();
                return Unit.f87273a;
            default:
                Function0 function0C = lynxActivity.c1().c();
                if (function0C != null) {
                    function0C.invoke();
                }
                return Unit.f87273a;
        }
    }
}
