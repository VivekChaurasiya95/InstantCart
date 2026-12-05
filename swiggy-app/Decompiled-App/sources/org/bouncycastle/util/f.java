package org.bouncycastle.util;

import java.security.AccessControlException;
import java.security.AccessController;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f90049a = new ThreadLocal();

    public static String a(String str) {
        String str2;
        String str3 = (String) AccessController.doPrivileged(new org.bouncycastle.jcajce.provider.symmetric.util.a(1, str));
        if (str3 != null) {
            return str3;
        }
        Map map = (Map) f90049a.get();
        return (map == null || (str2 = (String) map.get(str)) == null) ? (String) AccessController.doPrivileged(new org.bouncycastle.jcajce.provider.symmetric.util.a(2, str)) : str2;
    }

    public static boolean b(String str, boolean z) {
        try {
            String strA = a(str);
            if (z) {
                return c(strA);
            }
            return strA != null && strA.length() == 5 && (strA.charAt(0) == 'f' || strA.charAt(0) == 'F') && ((strA.charAt(1) == 'a' || strA.charAt(1) == 'A') && ((strA.charAt(2) == 'l' || strA.charAt(2) == 'L') && ((strA.charAt(3) == 's' || strA.charAt(3) == 'S') && (strA.charAt(4) == 'e' || strA.charAt(4) == 'E'))));
        } catch (AccessControlException unused) {
        }
    }

    public static boolean c(String str) {
        if (str == null || str.length() != 4) {
            return false;
        }
        return (str.charAt(0) == 't' || str.charAt(0) == 'T') && (str.charAt(1) == 'r' || str.charAt(1) == 'R') && ((str.charAt(2) == 'u' || str.charAt(2) == 'U') && (str.charAt(3) == 'e' || str.charAt(3) == 'E'));
    }
}
