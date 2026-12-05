package com.bureau.devicefingerprint.security;

import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0005\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\n\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/bureau/devicefingerprint/security/SecureJNI;", "", "", "getPKP1c", "()Ljava/lang/String;", "getPKP2c", PayU3DS2Constants.KEY, "", "getKey", "(Ljava/lang/String;)Z", "getPKP3c", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0})
public final class SecureJNI {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SecureJNI f15735a = new SecureJNI();

    static {
        try {
            System.loadLibrary(Deobfuscator$devicefingerprint$Release.getString(-67084944790915L));
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
        }
    }

    public final native boolean getKey(@NotNull String key);

    @NotNull
    public final native String getPKP1c();

    @NotNull
    public final native String getPKP2c();

    @NotNull
    public final native String getPKP3c();
}
