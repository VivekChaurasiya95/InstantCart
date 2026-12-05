package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbic;
import com.google.android.gms.internal.ads.zzbid;
import com.google.android.gms.internal.ads.zzbti;
import com.google.android.gms.internal.ads.zzbxc;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f20132e = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.client.c f20133a;
    public final r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final VersionInfoParcel f20134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Random f20135d;

    public u() {
        com.google.android.gms.ads.internal.util.client.c cVar = new com.google.android.gms.ads.internal.util.client.c();
        q2 q2Var = new q2("com.google.android.gms.ads.AdManagerCreatorImpl");
        f2 f2Var = new f2("com.google.android.gms.ads.AdLoaderBuilderCreatorImpl", 1);
        f2 f2Var2 = new f2("com.google.android.gms.ads.MobileAdsSettingManagerCreatorImpl", 0);
        zzbic zzbicVar = new zzbic();
        new zzbxc();
        zzbti zzbtiVar = new zzbti();
        new zzbid();
        r rVar = new r(q2Var, f2Var, f2Var2, zzbicVar, zzbtiVar, new f2("com.google.android.gms.ads.AdPreloaderRemoteCreatorImpl", 2));
        UUID uuidRandomUUID = UUID.randomUUID();
        byte[] byteArray = BigInteger.valueOf(uuidRandomUUID.getLeastSignificantBits()).toByteArray();
        byte[] byteArray2 = BigInteger.valueOf(uuidRandomUUID.getMostSignificantBits()).toByteArray();
        new BigInteger(1, byteArray).toString();
        for (int i2 = 0; i2 < 2; i2++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(byteArray);
                messageDigest.update(byteArray2);
                byte[] bArr = new byte[8];
                System.arraycopy(messageDigest.digest(), 0, bArr, 0, 8);
                new BigInteger(1, bArr).toString();
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        VersionInfoParcel versionInfoParcel = new VersionInfoParcel(0, 251815200);
        Random random = new Random();
        this.f20133a = cVar;
        this.b = rVar;
        this.f20134c = versionInfoParcel;
        this.f20135d = random;
    }
}
