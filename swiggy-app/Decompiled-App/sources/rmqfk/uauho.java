package rmqfk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyperupi.UPIConstants;
import in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class uauho extends rmqfk {
    public static final Parcelable.Creator<uauho> CREATOR = new irjuc();

    public class irjuc implements Parcelable.Creator<uauho> {
        @Override // android.os.Parcelable.Creator
        public final uauho createFromParcel(Parcel parcel) {
            return new uauho(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final uauho[] newArray(int i2) {
            return new uauho[i2];
        }
    }

    public uauho() {
    }

    @Override // rmqfk.rmqfk, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // rmqfk.rmqfk, rmqfk.irjuc, jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        String subtypeName;
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        super.init(jmjouVar, chmhaVar);
        krrvc.fffzd fffzdVar = (krrvc.fffzd) getObjectFactory().irjuc(krrvc.fffzd.class);
        put("deviceIccid", fffzdVar.rmqfk());
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) fffzdVar.irjuc().getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            int type = activeNetworkInfo.getType();
            int subtype = activeNetworkInfo.getSubtype();
            if (type == 1) {
                subtypeName = UPIConstants.WIFI;
            } else if (type == 0) {
                switch (subtype) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        subtypeName = "MOBILE_DATA_2G";
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        subtypeName = "MOBILE_DATA_3G";
                        break;
                    case 13:
                        subtypeName = "MOBILE_DATA_4G";
                        break;
                    default:
                        subtypeName = "MOBILE_DATA_UNKNOWN";
                        break;
                }
            } else {
                subtypeName = activeNetworkInfo.getSubtypeName();
            }
        } else {
            subtypeName = "NO_NETWORK";
        }
        put("deviceNetworkType", subtypeName);
        put("deviceCellInfo", fffzdVar.jmjou().toJsonObject());
        gvumm gvummVar = (gvumm) fffzdVar.f88742chmha.irjuc(gvumm.class);
        gvummVar.f90950jmjou = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        gvummVar.put(b.LONGITUDE, dValueOf);
        gvummVar.f90949chmha = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        gvummVar.put(b.LATITUDE, dValueOf);
        put("deviceLocation", gvummVar.toJsonObject());
        put("isJusPaySDKIntegrated", Boolean.FALSE);
        put("tlsVersion", 2);
        Intent intent = new Intent();
        intent.setData(krrvc.jmbjl.irjuc.f88733irjuc);
        List<ResolveInfo> listIrjuc = krrvc.oohtx.irjuc(getObjectFactory(), intent);
        getObjectFactory().getClass();
        ArrayList arrayList = new ArrayList();
        if (getObjectFactory() != null) {
            getObjectFactory().getClass();
            if (jmjou.jmjou.f87239irjuc != null && listIrjuc != null) {
                getObjectFactory().getClass();
                PackageManager packageManager = jmjou.jmjou.f87239irjuc.getPackageManager();
                for (ResolveInfo resolveInfo : listIrjuc) {
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    String str = activityInfo.packageName;
                    String string = packageManager.getApplicationLabel(activityInfo.applicationInfo).toString();
                    cqqlq cqqlqVar = (cqqlq) getObjectFactory().irjuc(cqqlq.class);
                    cqqlqVar.put(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, str);
                    cqqlqVar.put("lastUsed", Boolean.valueOf(((jmjou.irjuc) cqqlqVar.getObjectFactory().irjuc(jmjou.cqqlq.class)).irjuc().getString("f2aa8191-1945-4b84-a511-6bdae6556280", "").equals(str)));
                    cqqlqVar.put(AnalyticsAttribute.APP_NAME_ATTRIBUTE, string);
                    cqqlqVar.put("appVersionCode", Integer.valueOf(krrvc.oohtx.cqqlq(getObjectFactory(), str)));
                    ((jmjou.irjuc) cqqlqVar.getObjectFactory().irjuc(jmjou.cqqlq.class)).irjuc(cqqlqVar.irjuc(), resolveInfo.activityInfo.name);
                    if (((jmjou.irjuc) cqqlqVar.getObjectFactory().irjuc(jmjou.cqqlq.class)).irjuc().getString("f2aa8191-1945-4b84-a511-6bdae6556280", "").equals(cqqlqVar.irjuc())) {
                        arrayList.add(0, cqqlqVar);
                    } else {
                        arrayList.add(cqqlqVar);
                    }
                }
            }
        }
        getObjectFactory().getClass();
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.put(((cqqlq) it.next()).toJsonObject());
        }
        put("upiApps", jSONArray);
        irjuc();
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "ALLOWED_RESPONSE_SCHMEMAS");
            JSONArray jSONArray3 = new JSONArray();
            jSONArray3.put("SDK_RESONSE_V2");
            jSONObject.put("values", jSONArray3);
            jSONArray2.put(jSONObject);
        } catch (Exception e2) {
            krrvc.rcibs.irjuc("SDKContext", e2.getMessage(), e2);
        }
        put("constraints", jSONArray2);
    }

    public final void irjuc() {
        String str;
        getObjectFactory().getClass();
        Context context = jmjou.jmjou.f87239irjuc;
        String strCqqlq = krrvc.oohtx.cqqlq(getObjectFactory());
        boolean zIrjuc = krrvc.oohtx.irjuc(context, strCqqlq);
        long j2 = -1;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(strCqqlq, 1);
            j2 = packageInfo.versionCode;
            str = packageInfo.versionName;
        } catch (Exception e2) {
            krrvc.rcibs.cqqlq("SDKContext", l.q("failed to get package info for package name = {", strCqqlq, "}, exception message = {", e2.getMessage(), "}"));
            str = "-1";
        }
        put("isPPAppPresent", Boolean.valueOf(zIrjuc));
        put("ppVersionCode", Long.valueOf(j2));
        put("ppVersionName", str);
        getObjectFactory().getClass();
        String str2 = (String) jmjou.jmjou.irjuc("shouldShowPhonePe");
        if (str2 != null) {
            try {
                if (str2.isEmpty()) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject.has("loggedIn")) {
                    put("loggedInOnPP", Boolean.valueOf(jSONObject.getBoolean("loggedIn")));
                }
                if (jSONObject.has("singlePaymentInstrumentAvailable")) {
                    put("minSinglePaymentInstrument", Boolean.valueOf(jSONObject.getBoolean("singlePaymentInstrumentAvailable")));
                }
                if (jSONObject.has("supportedUriSchemas")) {
                    put("supportedUriSchemas", jSONObject.getJSONArray("supportedUriSchemas"));
                }
            } catch (Exception e3) {
                krrvc.rcibs.irjuc("SDKContext", e3.getMessage(), e3);
            }
        }
    }

    @Override // rmqfk.irjuc, jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return true;
    }

    @Override // rmqfk.rmqfk, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
    }

    public uauho(Parcel parcel) {
        super(parcel);
    }
}
