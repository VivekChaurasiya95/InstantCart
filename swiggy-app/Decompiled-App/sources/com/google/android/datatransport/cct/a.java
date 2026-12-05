package com.google.android.datatransport.cct;

import com.bumptech.glide.e;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f16611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f16612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f16613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f16614f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16615a;
    public final String b;

    static {
        String strM = e.M("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f16611c = strM;
        String strM2 = e.M("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String strM3 = e.M("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f16612d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new com.google.android.datatransport.c("proto"), new com.google.android.datatransport.c("json"))));
        f16613e = new a(strM, null);
        f16614f = new a(strM2, strM3);
    }

    public a(String str, String str2) {
        this.f16615a = str;
        this.b = str2;
    }

    public static a a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            com.google.gson.internal.c.t("Version marker missing from extras");
            return null;
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            com.google.gson.internal.c.t("Extra is not a valid encoded LegacyFlgDestination");
            return null;
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            com.google.gson.internal.c.t("Missing endpoint in CCTDestination extras");
            return null;
        }
        String str3 = strArrSplit[1];
        return new a(str2, str3.isEmpty() ? null : str3);
    }
}
