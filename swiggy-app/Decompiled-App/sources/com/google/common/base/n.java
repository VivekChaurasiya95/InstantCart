package com.google.common.base;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n {
    public static m a(m mVar, m mVar2) {
        mVar.getClass();
        return new Predicates$AndPredicate(Arrays.asList(mVar, mVar2));
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean c(CharSequence charSequence, String str) {
        char c2;
        int length = charSequence.length();
        if (charSequence == str) {
            return true;
        }
        if (length == str.length()) {
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = charSequence.charAt(i2);
                char cCharAt2 = str.charAt(i2);
                if (cCharAt == cCharAt2 || ((c2 = (char) ((cCharAt | SafeJsonPrimitive.NULL_CHAR) - 97)) < 26 && c2 == ((char) ((cCharAt2 | SafeJsonPrimitive.NULL_CHAR) - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    public static q d(q qVar) {
        if ((qVar instanceof r) || (qVar instanceof Suppliers$MemoizingSupplier)) {
            return qVar;
        }
        if (qVar instanceof Serializable) {
            return new Suppliers$MemoizingSupplier(qVar);
        }
        r rVar = new r();
        rVar.f22926a = qVar;
        return rVar;
    }

    public static q e(Object obj) {
        return new Suppliers$SupplierOfInstance(obj);
    }

    public static String f(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i2 < length) {
                    char c2 = charArray[i2];
                    if (c2 >= 'A' && c2 <= 'Z') {
                        charArray[i2] = (char) (c2 ^ SafeJsonPrimitive.NULL_CHAR);
                    }
                    i2++;
                }
                return String.valueOf(charArray);
            }
            i2++;
        }
        return str;
    }

    public static String g(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i2 < length) {
                    char c2 = charArray[i2];
                    if (c2 >= 'a' && c2 <= 'z') {
                        charArray[i2] = (char) (c2 ^ SafeJsonPrimitive.NULL_CHAR);
                    }
                    i2++;
                }
                return String.valueOf(charArray);
            }
            i2++;
        }
        return str;
    }
}
