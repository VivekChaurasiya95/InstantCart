package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r2 f20129a = new r2();

    /* JADX WARN: Code duplicated, block: B:12:0x0044  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f3  */
    public static zzm a(Context context, z1 z1Var) {
        boolean z;
        String str;
        String className;
        z1Var.getClass();
        Set set = z1Var.b;
        List listUnmodifiableList = !set.isEmpty() ? Collections.unmodifiableList(new ArrayList(set)) : null;
        com.google.android.gms.ads.t tVar = d2.e().f20081g;
        com.google.android.gms.ads.internal.util.client.c cVar = u.f20132e.f20133a;
        Set set2 = z1Var.f20152e;
        String strK = com.google.android.gms.ads.internal.util.client.c.k(context);
        int i2 = 0;
        if (set2.contains(strK)) {
            z = true;
        } else {
            tVar.getClass();
            if (new ArrayList(tVar.f20266a).contains(strK)) {
                z = true;
            } else {
                z = false;
            }
        }
        Bundle bundle = z1Var.f20150c.getBundle(AdMobAdapter.class.getName());
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            String packageName = applicationContext.getPackageName();
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            while (true) {
                int i3 = i2 + 1;
                if (i3 >= stackTrace.length) {
                    className = null;
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i2];
                String className2 = stackTraceElement.getClassName();
                if ("loadAd".equalsIgnoreCase(stackTraceElement.getMethodName()) && (com.google.android.gms.ads.internal.util.client.c.b.equalsIgnoreCase(className2) || com.google.android.gms.ads.internal.util.client.c.f20219c.equalsIgnoreCase(className2) || com.google.android.gms.ads.internal.util.client.c.f20220d.equalsIgnoreCase(className2) || com.google.android.gms.ads.internal.util.client.c.f20221e.equalsIgnoreCase(className2) || com.google.android.gms.ads.internal.util.client.c.f20222f.equalsIgnoreCase(className2) || com.google.android.gms.ads.internal.util.client.c.f20223g.equalsIgnoreCase(className2))) {
                    className = stackTrace[i3].getClassName();
                    break;
                }
                i2 = i3;
            }
            if (packageName != null) {
                StringTokenizer stringTokenizer = new StringTokenizer(packageName, CLConstants.DOT_SALT_DELIMETER);
                StringBuilder sb = new StringBuilder();
                if (stringTokenizer.hasMoreElements()) {
                    sb.append(stringTokenizer.nextToken());
                    for (int i4 = 2; i4 > 0 && stringTokenizer.hasMoreElements(); i4--) {
                        sb.append(CLConstants.DOT_SALT_DELIMETER);
                        sb.append(stringTokenizer.nextToken());
                    }
                    packageName = sb.toString();
                }
                if (className == null || className.contains(packageName)) {
                    className = null;
                }
            } else {
                className = null;
            }
            str = className;
        } else {
            str = null;
        }
        boolean z2 = z1Var.f20155h;
        com.google.android.gms.ads.t tVar2 = d2.e().f20081g;
        int i5 = z1Var.f20151d;
        tVar2.getClass();
        return new zzm(8, -1L, bundle, -1, listUnmodifiableList, z, Math.max(i5, -1), false, null, null, null, null, z1Var.f20150c, z1Var.f20153f, Collections.unmodifiableList(new ArrayList(z1Var.f20154g)), null, str, z2, null, -1, (String) Collections.max(Arrays.asList(null, ""), new androidx.compose.animation.graphics.vector.d(11)), new ArrayList(z1Var.f20149a), z1Var.f20156i, null, tVar2.b.getValue(), z1Var.f20157j);
    }
}
