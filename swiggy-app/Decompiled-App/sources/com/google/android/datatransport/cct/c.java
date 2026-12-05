package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.compose.ui.node.c1;
import com.appsflyer.AdRevenueScheme;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$MobileSubtype;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$NetworkType;
import com.google.android.datatransport.cct.internal.l;
import com.google.android.datatransport.runtime.backends.g;
import com.google.android.datatransport.runtime.i;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.json.JsonDataEncoderBuilder;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.e;
import defpackage.w;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class c implements g {
    public final ConnectivityManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f16619c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.datatransport.runtime.time.a f16621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.datatransport.runtime.time.a f16622f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataEncoder f16618a = new JsonDataEncoderBuilder().configureWith(l.f16663a).ignoreNullValues(true).build();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final URL f16620d = b(a.f16611c);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16623g = 130000;

    public c(Context context, com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2) {
        this.f16619c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f16621e = aVar2;
        this.f16622f = aVar;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e2) {
            kotlinx.io.a.t(w.k("Invalid url: ", str), e2);
            return null;
        }
    }

    public final i a(i iVar) {
        int subtype;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        c1 c1VarC = iVar.c();
        int i2 = Build.VERSION.SDK_INT;
        HashMap map = (HashMap) c1VarC.f7783g;
        if (map == null) {
            e.f("Property \"autoMetadata\" has not been set");
            return null;
        }
        map.put("sdk-version", String.valueOf(i2));
        c1VarC.r("model", Build.MODEL);
        c1VarC.r("hardware", Build.HARDWARE);
        c1VarC.r(LogSubCategory.Context.DEVICE, Build.DEVICE);
        c1VarC.r("product", Build.PRODUCT);
        c1VarC.r("os-uild", Build.ID);
        c1VarC.r("manufacturer", Build.MANUFACTURER);
        c1VarC.r(AnalyticsAttribute.APP_EXIT_FINGERPRINT_ATTRIBUTE, Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map2 = (HashMap) c1VarC.f7783g;
        if (map2 == null) {
            e.f("Property \"autoMetadata\" has not been set");
            return null;
        }
        map2.put("tz-offset", String.valueOf(offset));
        int value = activeNetworkInfo == null ? NetworkConnectionInfo$NetworkType.NONE.getValue() : activeNetworkInfo.getType();
        HashMap map3 = (HashMap) c1VarC.f7783g;
        if (map3 == null) {
            e.f("Property \"autoMetadata\" has not been set");
            return null;
        }
        map3.put("net-type", String.valueOf(value));
        int i3 = -1;
        if (activeNetworkInfo == null) {
            subtype = NetworkConnectionInfo$MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.getValue();
        } else {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                subtype = NetworkConnectionInfo$MobileSubtype.COMBINED.getValue();
            } else if (NetworkConnectionInfo$MobileSubtype.forNumber(subtype) == null) {
                subtype = 0;
            }
        }
        HashMap map4 = (HashMap) c1VarC.f7783g;
        if (map4 == null) {
            e.f("Property \"autoMetadata\" has not been set");
            return null;
        }
        map4.put("mobile-subtype", String.valueOf(subtype));
        c1VarC.r(AdRevenueScheme.COUNTRY, Locale.getDefault().getCountry());
        c1VarC.r("locale", Locale.getDefault().getLanguage());
        Context context = this.f16619c;
        String simOperator = ((TelephonyManager) context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER)).getSimOperator();
        if (simOperator == null) {
            simOperator = "";
        }
        c1VarC.r("mcc_mnc", simOperator);
        try {
            i3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            com.facebook.appevents.internal.e.p("CctTransportBackend", "Unable to find version code for package", e2);
        }
        c1VarC.r("application_build", Integer.toString(i3));
        return c1VarC.x();
    }
}
