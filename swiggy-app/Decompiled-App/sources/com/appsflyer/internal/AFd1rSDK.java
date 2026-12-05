package com.appsflyer.internal;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.collections.x;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFd1rSDK {
    @NotNull
    public static final String AFAdRevenueData(@NotNull String str) {
        str.getClass();
        return "[Exception Manager]: " + str;
    }

    public static final String getCurrencyIso4217Code(String str, String str2) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        String strConcat = "";
        for (byte b : bArrDigest) {
            strConcat = strConcat.concat(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1)));
        }
        return strConcat;
    }

    public static final Pair<Integer, Integer> getMediationNetwork(@NotNull String str) {
        String str2;
        String str3;
        String str4;
        str.getClass();
        kotlin.text.n nVarE = new Regex("^(\\d+).(\\+)$|^(\\d+).(\\d+).(\\+)$").e(str);
        if (nVarE != null) {
            kotlin.text.m mVar = nVarE.f87565c;
            MatchGroup matchGroupA = mVar.a(1);
            Integer intOrNull = (matchGroupA == null || (str4 = matchGroupA.f87539a) == null) ? null : StringsKt.toIntOrNull(str4);
            MatchGroup matchGroupA2 = mVar.a(3);
            Integer intOrNull2 = (matchGroupA2 == null || (str3 = matchGroupA2.f87539a) == null) ? null : StringsKt.toIntOrNull(str3);
            MatchGroup matchGroupA3 = mVar.a(4);
            Integer intOrNull3 = (matchGroupA3 == null || (str2 = matchGroupA3.f87539a) == null) ? null : StringsKt.toIntOrNull(str2);
            if (intOrNull != null) {
                return new Pair<>(Integer.valueOf(intOrNull.intValue() * 1000000), Integer.valueOf(((intOrNull.intValue() + 1) * 1000000) - 1));
            }
            if (intOrNull2 != null && intOrNull3 != null) {
                return new Pair<>(Integer.valueOf((intOrNull3.intValue() * 1000) + (intOrNull2.intValue() * 1000000)), Integer.valueOf((((intOrNull3.intValue() + 1) * 1000) + (intOrNull2.intValue() * 1000000)) - 1));
            }
        }
        return null;
    }

    public static final Pair<Integer, Integer> getRevenue(@NotNull String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        str.getClass();
        kotlin.text.n nVarE = new Regex("(\\d+).(\\d+).(\\d+)-(\\d+).(\\d+).(\\d+)").e(str);
        if (nVarE != null) {
            kotlin.text.m mVar = nVarE.f87565c;
            MatchGroup matchGroupA = mVar.a(1);
            Integer intOrNull = (matchGroupA == null || (str7 = matchGroupA.f87539a) == null) ? null : StringsKt.toIntOrNull(str7);
            MatchGroup matchGroupA2 = mVar.a(2);
            Integer intOrNull2 = (matchGroupA2 == null || (str6 = matchGroupA2.f87539a) == null) ? null : StringsKt.toIntOrNull(str6);
            MatchGroup matchGroupA3 = mVar.a(3);
            Integer intOrNull3 = (matchGroupA3 == null || (str5 = matchGroupA3.f87539a) == null) ? null : StringsKt.toIntOrNull(str5);
            MatchGroup matchGroupA4 = mVar.a(4);
            Integer intOrNull4 = (matchGroupA4 == null || (str4 = matchGroupA4.f87539a) == null) ? null : StringsKt.toIntOrNull(str4);
            MatchGroup matchGroupA5 = mVar.a(5);
            Integer intOrNull5 = (matchGroupA5 == null || (str3 = matchGroupA5.f87539a) == null) ? null : StringsKt.toIntOrNull(str3);
            MatchGroup matchGroupA6 = mVar.a(6);
            Integer intOrNull6 = (matchGroupA6 == null || (str2 = matchGroupA6.f87539a) == null) ? null : StringsKt.toIntOrNull(str2);
            Integer num = intOrNull6;
            if (getRevenue(intOrNull, intOrNull2, intOrNull3, intOrNull4, intOrNull5, intOrNull6)) {
                intOrNull.getClass();
                int iIntValue = intOrNull.intValue() * 1000000;
                intOrNull2.getClass();
                int iIntValue2 = (intOrNull2.intValue() * 1000) + iIntValue;
                intOrNull3.getClass();
                Integer numValueOf = Integer.valueOf(intOrNull3.intValue() + iIntValue2);
                intOrNull4.getClass();
                int iIntValue3 = intOrNull4.intValue() * 1000000;
                intOrNull5.getClass();
                int iIntValue4 = (intOrNull5.intValue() * 1000) + iIntValue3;
                num.getClass();
                return new Pair<>(numValueOf, Integer.valueOf(num.intValue() + iIntValue4));
            }
        }
        return null;
    }

    private static boolean getRevenue(@NotNull Object... objArr) {
        objArr.getClass();
        return !x.u(objArr, null);
    }
}
