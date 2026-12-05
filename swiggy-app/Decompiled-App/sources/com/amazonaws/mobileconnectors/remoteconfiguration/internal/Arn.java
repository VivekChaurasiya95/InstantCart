package com.amazonaws.mobileconnectors.remoteconfiguration.internal;

import androidx.compose.ui.unit.a;
import com.google.gson.internal.c;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public class Arn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14841a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14844e;

    public Arn(String str, String str2, String str3, String str4, String str5) {
        this.f14841a = str;
        this.b = str2;
        this.f14842c = str3;
        this.f14843d = str4;
        this.f14844e = str5;
    }

    public static Arn fromArn(String str) {
        String[] strArrSplit = str.split(":", 6);
        if (strArrSplit.length == 6) {
            String[] strArrSplit2 = strArrSplit[5].split("[:/]", 2);
            return new Arn(strArrSplit[2], strArrSplit[3], strArrSplit[4], strArrSplit2[0], strArrSplit2[1]);
        }
        c.t("Invalid ARN");
        return null;
    }

    public String getAccount() {
        return this.f14842c;
    }

    public String getId() {
        return this.f14844e;
    }

    public String getRegion() {
        return this.b;
    }

    public String getType() {
        return this.f14843d;
    }

    public String getVendor() {
        return this.f14841a;
    }

    public String toArn() {
        String str = this.f14841a;
        String str2 = this.b;
        String str3 = this.f14842c;
        String str4 = this.f14843d;
        String str5 = this.f14844e;
        StringBuilder sbW = w.w("arn:aws:", str, ":", str2, ":");
        a.z(sbW, str3, ":", str4, ":");
        sbW.append(str5);
        return sbW.toString();
    }
}
