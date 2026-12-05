package com.bureau.base;

import android.os.Build;
import android.util.Base64;
import io.michaelrocks.paranoid.Deobfuscator$base$Release;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Result;
import kotlin.collections.x;
import kotlin.k;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static String a(byte[] bArr) {
        Object failure;
        Object failure2;
        Deobfuscator$base$Release.getString(-8906713192073753303L);
        bArr.getClass();
        try {
            k kVar = Result.b;
            failure = Base64.encodeToString(bArr, 2);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            try {
                failure2 = Build.VERSION.SDK_INT >= 26 ? j$.util.Base64.getEncoder().encodeToString(bArr) : Deobfuscator$base$Release.getString(-8906713217843557079L);
            } catch (Throwable th2) {
                k kVar3 = Result.b;
                failure2 = new Result.Failure(th2);
            }
            String string = Deobfuscator$base$Release.getString(-8906713222138524375L);
            if (failure2 instanceof Result.Failure) {
                failure2 = string;
            }
            failure = (String) failure2;
        }
        Deobfuscator$base$Release.getString(-8906713226433491671L);
        failure.getClass();
        return (String) failure;
    }

    public static String b(String str) throws NoSuchAlgorithmException {
        Deobfuscator$base$Release.getString(-8906712796936762071L);
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance(Deobfuscator$base$Release.getString(-8906712822706565847L));
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Deobfuscator$base$Release.getString(-8906712857066304215L);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        Deobfuscator$base$Release.getString(-8906713046044865239L);
        bArrDigest.getClass();
        return d(bArrDigest);
    }

    public static String c(byte[] bArr) {
        Deobfuscator$base$Release.getString(-8906713071814669015L);
        bArr.getClass();
        byte[] bArrDigest = MessageDigest.getInstance(Deobfuscator$base$Release.getString(-8906713097584472791L)).digest(bArr);
        Deobfuscator$base$Release.getString(-8906713131944211159L);
        bArrDigest.getClass();
        return d(bArrDigest);
    }

    public static String d(byte[] bArr) {
        Deobfuscator$base$Release.getString(-8906713157714014935L);
        bArr.getClass();
        return x.E(bArr, Deobfuscator$base$Release.getString(-8906713187778786007L), HashUtil$toHexString$1.b, 30);
    }
}
