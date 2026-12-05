package com.newrelic.agent.android.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.stats.StatsEngine;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class PersistentUUID {
    private static final String UUID_KEY = "nr_uuid";
    private static final String UUID_FILENAME = "nr_installation";
    private static File UUID_FILE = new File(Environment.getDataDirectory(), UUID_FILENAME);
    private static AgentLog log = AgentLogManager.getAgentLog();

    public PersistentUUID(Context context) {
        UUID_FILE = new File(context.getFilesDir(), UUID_FILENAME);
    }

    @SuppressLint({"MissingPermission"})
    private String generateUniqueID(Context context) {
        String serial;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                serial = Build.getSerial();
            } catch (SecurityException e2) {
                String str = Build.HARDWARE + Build.DEVICE + Build.BOARD + Build.BRAND;
                log.debug("Unable to access device serial: " + e2.getMessage());
                serial = str;
            }
        } else {
            serial = Build.SERIAL;
        }
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (TextUtils.isEmpty(string)) {
                return UUID.randomUUID().toString();
            }
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
                if (telephonyManager != null) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        try {
                            serial = telephonyManager.getImei();
                        } catch (SecurityException e3) {
                            log.debug("Unable to access device IMEI: " + e3.getMessage());
                        }
                    } else {
                        String deviceId = telephonyManager.getDeviceId();
                        if (!TextUtils.isEmpty(deviceId)) {
                            serial = deviceId;
                        }
                    }
                }
            } catch (Exception unused) {
                serial = "badf00d";
            }
            if (TextUtils.isEmpty(serial)) {
                serial = Build.HARDWARE + Build.DEVICE + Build.BOARD + Build.BRAND;
            }
            intToHexString(string.hashCode(), 8);
            intToHexString(serial.hashCode(), 4);
            intToHexString(Build.VERSION.SDK_INT, 4);
            intToHexString(Build.VERSION.RELEASE.hashCode(), 12);
            throw new RuntimeException("Not supported (TODO)");
        } catch (Exception unused2) {
            return UUID.randomUUID().toString();
        }
    }

    private String intToHexString(int i2, int i3) {
        String hexString = Integer.toHexString(i2);
        char[] cArr = new char[i3 - hexString.length()];
        Arrays.fill(cArr, '0');
        String strConcat = new String(cArr).concat(hexString);
        String strConcat2 = "";
        int i4 = 0;
        for (int length = strConcat.length() - 1; length >= 0; length--) {
            i4++;
            strConcat2 = strConcat.charAt(length) + strConcat2;
            if (i4 % i3 == 0) {
                strConcat2 = "-".concat(strConcat2);
            }
        }
        return strConcat2.startsWith("-") ? strConcat2.substring(1) : strConcat2;
    }

    public String getDeviceId(Context context) {
        String strGenerateUniqueID = generateUniqueID(context);
        return TextUtils.isEmpty(strGenerateUniqueID) ? UUID.randomUUID().toString() : strGenerateUniqueID;
    }

    public String getPersistentUUID() {
        String uUIDFromFileStore = getUUIDFromFileStore();
        if (!TextUtils.isEmpty(uUIDFromFileStore)) {
            StatsEngine.get().inc(MetricNames.METRIC_UUID_RECOVERED);
            return uUIDFromFileStore;
        }
        String string = UUID.randomUUID().toString();
        log.info("Created random UUID: " + string);
        StatsEngine.get().inc(MetricNames.MOBILE_APP_INSTALL);
        AnalyticsControllerImpl.getInstance().addAttributeUnchecked(new AnalyticsAttribute(AnalyticsAttribute.APP_INSTALL_ATTRIBUTE, true), false);
        setPersistedUUID(string);
        return string;
    }

    public String getUUIDFromFileStore() {
        if (!UUID_FILE.exists()) {
            return null;
        }
        try {
            return new JSONObject(new BufferedReader(new FileReader(UUID_FILE)).readLine()).getString(UUID_KEY);
        } catch (IOException | NullPointerException | JSONException e2) {
            log.error(e2.getMessage());
            return null;
        }
    }

    public void noticeUUIDMetric(String str) {
        StatsEngine.get().inc(MetricNames.METRIC_MOBILE + str);
    }

    public void putUUIDToFileStore(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            FileWriter fileWriter = new FileWriter(UUID_FILE);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            jSONObject.put(UUID_KEY, str);
            bufferedWriter.write(jSONObject.toString());
            bufferedWriter.flush();
            bufferedWriter.close();
            fileWriter.close();
        } catch (Exception e2) {
            log.error(e2.getMessage());
        }
    }

    public void setPersistedUUID(String str) {
        putUUIDToFileStore(str);
    }
}
