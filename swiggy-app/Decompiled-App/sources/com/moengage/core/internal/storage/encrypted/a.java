package com.moengage.core.internal.storage.encrypted;

import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.storage.c;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EncryptedStorageHandler f24594a;

    static {
        try {
            Object objNewInstance = Class.forName("com.moengage.core.storage.encrypted.internal.EncryptedStorageHandlerImpl").newInstance();
            objNewInstance.getClass();
            f24594a = (EncryptedStorageHandler) objNewInstance;
        } catch (Throwable unused) {
            Lazy lazy = g.f24176c;
            com.moengage.firebase.a.q(3, null, null, new c(7), 6);
        }
    }
}
