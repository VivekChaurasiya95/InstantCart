package org.apache.xml.security.utils;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;
import org.apache.xml.security.Init;

/* JADX INFO: loaded from: classes8.dex */
public class I18n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f89209a = null;
    static String b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static ResourceBundle f89210c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f89211d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static String f89212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static String f89213f;

    private I18n() {
    }

    public static String a(String str, Exception exc) {
        try {
            return MessageFormat.format(f89210c.getString(str), exc.getMessage());
        } catch (Throwable unused) {
            if (!Init.a()) {
                return "You must initialize the xml-security library correctly before you use it. Call the static method \"org.apache.xml.security.Init.init();\" to do that before you use any functionality from that library.";
            }
            StringBuffer stringBuffer = new StringBuffer("No message with ID \"");
            stringBuffer.append(str);
            stringBuffer.append("\" found in resource bundle \"org/apache/xml/security/resource/xmlsecurity\". Original Exception was a ");
            stringBuffer.append(exc.getClass().getName());
            stringBuffer.append(" and message ");
            stringBuffer.append(exc.getMessage());
            return stringBuffer.toString();
        }
    }

    public static void b(String str, String str2) {
        if (f89211d && str.equals(f89212e) && str2.equals(f89213f)) {
            return;
        }
        if (str == null || str2 == null || str.length() <= 0 || str2.length() <= 0) {
            f89213f = b;
            f89212e = f89209a;
        } else {
            f89212e = str;
            f89213f = str2;
        }
        f89210c = ResourceBundle.getBundle("org/apache/xml/security/resource/xmlsecurity", new Locale(f89212e, f89213f));
    }

    public static String a(String str) {
        return b(str);
    }

    public static String b(String str, Object[] objArr) {
        try {
            return MessageFormat.format(f89210c.getString(str), objArr);
        } catch (Throwable unused) {
            if (!Init.a()) {
                return "You must initialize the xml-security library correctly before you use it. Call the static method \"org.apache.xml.security.Init.init();\" to do that before you use any functionality from that library.";
            }
            StringBuffer stringBuffer = new StringBuffer("No message with ID \"");
            stringBuffer.append(str);
            stringBuffer.append("\" found in resource bundle \"org/apache/xml/security/resource/xmlsecurity\"");
            return stringBuffer.toString();
        }
    }

    public static String a(String str, Object[] objArr) {
        return b(str, objArr);
    }

    public static String b(String str) {
        try {
            return f89210c.getString(str);
        } catch (Throwable unused) {
            if (!Init.a()) {
                return "You must initialize the xml-security library correctly before you use it. Call the static method \"org.apache.xml.security.Init.init();\" to do that before you use any functionality from that library.";
            }
            StringBuffer stringBuffer = new StringBuffer("No message with ID \"");
            stringBuffer.append(str);
            stringBuffer.append("\" found in resource bundle \"org/apache/xml/security/resource/xmlsecurity\"");
            return stringBuffer.toString();
        }
    }

    public static void a(String str, String str2) {
        f89209a = str;
        if (str == null) {
            f89209a = Locale.getDefault().getLanguage();
        }
        b = str2;
        if (str2 == null) {
            b = Locale.getDefault().getCountry();
        }
        b(f89209a, b);
    }
}
