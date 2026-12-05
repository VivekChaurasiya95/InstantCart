package in.swiggy.android.swiggylynx.lynxdata;

import android.content.SharedPreferences;
import com.bumptech.glide.e;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.otpparser.d;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    @NotNull
    public static final a Companion = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.api.a f64849a;
    public final in.swiggy.koordinates.compass.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f64850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f64851d;

    public b(in.swiggy.android.tejas.api.a aVar, in.swiggy.koordinates.compass.core.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.a aVar2) {
        aVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        this.f64849a = aVar;
        this.b = bVar;
        this.f64850c = sharedPreferences;
        this.f64851d = aVar2;
    }

    public final LynxData a(String str, String str2, boolean z) {
        Set setU = x.U(new SwiggyLynxPluginData[]{new SwiggyLynxPluginData.DashPluginData(str), new SwiggyLynxPluginData.PaymentLynxPluginData("DASH")});
        HashMap mapP = androidx.compose.ui.unit.a.p("x-websdk", "true");
        String strQ = d.Q(this.f64850c);
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = strQ.toLowerCase(locale);
        lowerCase.getClass();
        if (!lowerCase.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            mapP.put("Clear-Site-Data", ComposeSessionReplayConstants.Masking.MASK_CHARACTER);
        }
        if (str2 != null) {
            mapP.put(EditReceiverDetailsProcessor.KEY_ADDRESS_ID, str2);
        } else {
            String strO = e.o(this.b);
            if (strO != null) {
                mapP.put(EditReceiverDetailsProcessor.KEY_ADDRESS_ID, strO);
            }
        }
        mapP.put("versionCode", String.valueOf(((in.swiggy.android.dependencyconfig.d) this.f64851d).b()));
        return new LynxData(str, false, 0, mapP, setU, null, z, null, 166, null);
    }
}
