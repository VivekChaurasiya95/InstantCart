package in.swiggy.android.commons.utils;

import android.animation.ArgbEvaluator;
import android.content.SharedPreferences;
import androidx.compose.runtime.z2;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.resolver.CityLinkResolver;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.h1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32021a;

    public /* synthetic */ q(int i2) {
        this.f32021a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String string;
        String string2;
        int i2 = this.f32021a;
        String str = null;
        in.swiggy.android.apps.swiggy.a aVar = in.swiggy.android.perfkit.recyclerview.f.o;
        switch (i2) {
            case 0:
                return e.f31961a;
            case 1:
                return com.facebook.network.connectionclass.d.f16368a;
            case 2:
                SharedPreferences sharedPreferences = in.swiggy.android.commons.utils.imageutil.g.f31998j;
                return Boolean.valueOf(com.facebook.appevents.j.O(sharedPreferences != null ? sharedPreferences.getString("key_cache_reuse_for_low_network", "true") : null, true));
            case 3:
                SharedPreferences sharedPreferences2 = in.swiggy.android.commons.utils.imageutil.g.f31998j;
                if (sharedPreferences2 != null) {
                    String string3 = sharedPreferences2.getString("use_eco_image_video_quality", "true");
                    str = string3 != null ? string3 : "";
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(str, false));
            case 4:
                SharedPreferences sharedPreferences3 = in.swiggy.android.commons.utils.imageutil.g.f31998j;
                if (sharedPreferences3 != null) {
                    String string4 = sharedPreferences3.getString("enable_no_extension_video_handling", "true");
                    str = string4 != null ? string4 : "";
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(str, false));
            case 5:
                SharedPreferences sharedPreferences4 = in.swiggy.android.commons.utils.imageutil.g.f31998j;
                if (sharedPreferences4 != null) {
                    String string5 = sharedPreferences4.getString("force_webp_for_notification", "true");
                    str = string5 != null ? string5 : "";
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(str, true));
            case 6:
                SharedPreferences sharedPreferences5 = in.swiggy.android.commons.utils.imageutil.g.f31998j;
                return (sharedPreferences5 == null || (string = sharedPreferences5.getString("dineout_base_url_wp", "dineout-media-assets.swiggy.com")) == null) ? "dineout-media-assets.swiggy.com" : string;
            case 7:
                Pair pair = new Pair(BusinessLine.HOME, in.swiggy.android.commons.utils.imageutil.g.f31997i);
                Pair pair2 = new Pair(BusinessLine.Gifting, in.swiggy.android.commons.utils.imageutil.g.f31997i);
                BusinessLine businessLine = BusinessLine.Dineout;
                in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
                return p0.g(pair, pair2, new Pair(businessLine, in.swiggy.android.commons.utils.imageutil.g.i()), new Pair(BusinessLine.Events, in.swiggy.android.commons.utils.imageutil.g.i()), new Pair(BusinessLine.Instamart, (String) in.swiggy.android.commons.utils.imageutil.g.C.getF87262a()), new Pair(BusinessLine.DigitalMenu, in.swiggy.android.commons.utils.imageutil.g.i()));
            case 8:
                SharedPreferences sharedPreferences6 = in.swiggy.android.commons.utils.imageutil.g.f31998j;
                return (sharedPreferences6 == null || (string2 = sharedPreferences6.getString("instamart_base_url_wp", "instamart-media-assets.swiggy.com")) == null) ? "instamart-media-assets.swiggy.com" : string2;
            case 9:
                return new in.swiggy.android.commonsui.rv.h(aVar.b());
            case 10:
                return new in.swiggy.android.commonsui.rv.h(aVar.b());
            case 11:
                return new in.swiggy.android.commonsui.rv.h(aVar.b());
            case 12:
                return new in.swiggy.android.commonsui.rv.h(aVar.b());
            case 13:
                return new in.swiggy.android.commonsui.rv.h(aVar.b());
            case 14:
                return in.swiggy.android.constants.h.b != null ? in.swiggy.android.utils.m.e() : new HashMap();
            case 15:
                h1 h1VarD = f.d();
                return kotlinx.coroutines.n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(f.b().R0()));
            case 16:
                return CityLinkResolver.cities_delegate$lambda$0();
            case 17:
                h1 h1VarD2 = f.d();
                return kotlinx.coroutines.n.a(com.airbnb.lottie.compose.a.u(h1VarD2, h1VarD2).plus(f.b().R0()));
            case 18:
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return androidx.compose.runtime.t.p(Boolean.FALSE);
            case 20:
                return androidx.compose.runtime.t.p(Boolean.FALSE);
            case 21:
                return new in.swiggy.android.dls.compose.theme.i(DlsTextV2RenderingMode.Legacy);
            case 22:
                z2 z2Var = in.swiggy.android.dls.compose.theme.v.f44894a;
                return Boolean.FALSE;
            case 23:
                return new in.swiggy.android.dls.compose.theme.b0(in.swiggy.android.dls.i.imagecard_placeholder_light);
            case 24:
                return new in.swiggy.android.dls.compose.theme.d0();
            case 25:
                return in.swiggy.android.dls.compose.theme.b.f44657a;
            case 26:
                return k0.a();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return l0.a();
            case 28:
                int[] iArr = DlsTextView.C;
                return new ArgbEvaluator();
            default:
                return kotlin.collections.a0.j(in.swiggy.android.feature.featureFlags.v2.constants.a.f48725a, in.swiggy.android.feature.featureFlags.v2.constants.f.f48730a, in.swiggy.android.feature.featureFlags.v2.constants.g.f48731a, in.swiggy.android.feature.featureFlags.v2.constants.c.f48727a, in.swiggy.android.feature.featureFlags.v2.constants.b.f48726a, in.swiggy.android.feature.featureFlags.v2.constants.h.f48732a, in.swiggy.android.feature.featureFlags.v2.constants.e.f48729a);
        }
    }
}
