package com.amazonaws.mobileconnectors.remoteconfiguration.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.amazonaws.mobileconnectors.remoteconfiguration.Attributes;
import com.amazonaws.mobileconnectors.remoteconfiguration.exceptions.RemoteConfigurationException;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.gear.Checks;
import com.facebook.appevents.h;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public class AttributesImpl implements Attributes {
    public static final String KEY_APP_VERSION = "_applicationVersion";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f14845d = "AttributesImpl";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14846a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentMap<String, Object> f14847c;

    public AttributesImpl(Context context) {
        this.f14847c = new ConcurrentHashMap(5, 0.9f, 1);
        this.f14846a = context.getPackageName();
        this.b = a(context);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final synchronized <T> T a(String str, Class<T> cls) {
        Object language;
        try {
            Checks.checkNotNull(str, "attrKey cannot be null");
            Checks.checkNotNull(cls, "The class cannot be null");
            if (str.startsWith("_")) {
                switch (str.hashCode()) {
                    case -1987945465:
                        language = !str.equals(KEY_APP_VERSION) ? null : this.b;
                        break;
                    case -1563395599:
                        if (str.equals("_localeLanguage")) {
                            language = Locale.getDefault().getLanguage();
                        }
                        break;
                    case -794057366:
                        if (str.equals("_localeCountryCode")) {
                            language = Locale.getDefault().getCountry();
                        }
                        break;
                    case -527144166:
                        if (str.equals("_applicationIdentifier")) {
                            language = this.f14846a;
                        }
                        break;
                    case 1965201874:
                        if (str.equals("_platform")) {
                            language = LoggingConstants.THREE_DS_ANDROID;
                        }
                        break;
                    default:
                        break;
                }
            } else {
                language = this.f14847c.get(str);
            }
            if (language == null) {
                return null;
            }
            if (cls.isAssignableFrom(language.getClass())) {
                return cls.cast(language);
            }
            throw new RemoteConfigurationException("Unable to retrieve value associated with attrKey = " + str + " as a " + cls.getSimpleName() + CLConstants.DOT_SALT_DELIMETER);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Attributes
    public void addAttribute(String str, Double d2) {
        if (d2 == null || !(d2.isNaN() || d2.isInfinite())) {
            addAttributePrivate(str, d2);
        } else {
            h.g(d2, "Invalid attribute value: ");
        }
    }

    public synchronized void addAttributePrivate(String str, Object obj) {
        Checks.checkNotNull(str, "attrKey cannot be null");
        Checks.checkNotNull(obj, "attrValue cannot be null");
        Checks.checkArgument(!str.startsWith("_"), "Custom attributes cannot begin with _");
        if (this.f14847c.size() >= 100) {
            throw new RemoteConfigurationException("Custom attributes limit 100 reached");
        }
        this.f14847c.put(str, obj);
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Attributes
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public synchronized AttributesImpl m235clone() {
        return new AttributesImpl(this.f14846a, this.b, this.f14847c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AttributesImpl attributesImpl = (AttributesImpl) obj;
        if (a(this.f14847c, attributesImpl.f14847c) && a(Locale.getDefault().getCountry(), Locale.getDefault().getCountry()) && a(Locale.getDefault().getLanguage(), Locale.getDefault().getLanguage()) && a(LoggingConstants.THREE_DS_ANDROID, LoggingConstants.THREE_DS_ANDROID) && a(this.f14846a, attributesImpl.f14846a)) {
            return a(this.b, attributesImpl.b);
        }
        return false;
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Attributes
    public synchronized Map<String, Object> getAllAttributes() {
        HashMap map;
        map = new HashMap();
        map.put("_platform", LoggingConstants.THREE_DS_ANDROID);
        map.put("_localeLanguage", Locale.getDefault().getLanguage());
        map.put("_localeCountryCode", Locale.getDefault().getCountry());
        map.put("_applicationIdentifier", this.f14846a);
        map.put(KEY_APP_VERSION, this.b);
        map.putAll(this.f14847c);
        return Collections.unmodifiableMap(map);
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Attributes
    public Boolean getBoolean(String str) {
        return (Boolean) a(str, Boolean.class);
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Attributes
    public Double getDouble(String str) {
        return (Double) a(str, Double.class);
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Attributes
    public Integer getInt(String str) {
        return (Integer) a(str, Integer.class);
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Attributes
    public Long getLong(String str) {
        return (Long) a(str, Long.class);
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Attributes
    public String getString(String str) {
        return (String) a(str, String.class);
    }

    public int hashCode() {
        return a(this.b) + ((a(this.f14846a) + ((a(LoggingConstants.THREE_DS_ANDROID) + ((a(Locale.getDefault().getLanguage()) + ((a(Locale.getDefault().getCountry()) + (a(this.f14847c) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Attributes
    public synchronized Object remove(String str) {
        Checks.checkNotNull(str, "attrKey cannot be null");
        Checks.checkArgument(!str.startsWith("_"), "Unable to delete attributes with _ prefix");
        if (!this.f14847c.containsKey(str)) {
            return null;
        }
        return this.f14847c.remove(str);
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Attributes
    public void addAttribute(String str, Integer num) {
        addAttributePrivate(str, num);
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Attributes
    public void addAttribute(String str, Long l2) {
        addAttributePrivate(str, l2);
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Attributes
    public void addAttribute(String str, String str2) {
        addAttributePrivate(str, str2);
    }

    public AttributesImpl(String str, Integer num, Map<String, Object> map) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(5, 0.9f, 1);
        this.f14847c = concurrentHashMap;
        this.f14846a = str;
        this.b = num;
        concurrentHashMap.putAll(map);
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Attributes
    public void addAttribute(String str, Boolean bool) {
        addAttributePrivate(str, bool);
    }

    public Integer a(Context context) {
        try {
            return Integer.valueOf(context.getPackageManager().getPackageInfo(this.f14846a, 0).versionCode);
        } catch (PackageManager.NameNotFoundException | NullPointerException e2) {
            Log.wtf(f14845d, "Package not found for: " + this.f14846a, e2);
            return null;
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return false;
        }
        if (obj == obj2) {
            return true;
        }
        return obj.equals(obj2);
    }

    public static int a(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }
}
