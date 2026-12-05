package com.moengage.core.internal.storage;

import com.moengage.core.internal.model.storage.SharedPrefState;
import com.moengage.core.internal.model.storage.StorageEncryptionState;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24571a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24573d;

    public /* synthetic */ b(Http2Connection.ReaderRunnable readerRunnable, boolean z, Settings settings) {
        this.f24571a = 2;
        this.f24572c = readerRunnable;
        this.b = z;
        this.f24573d = settings;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24571a;
        Object obj = this.f24573d;
        boolean z = this.b;
        Object obj2 = this.f24572c;
        switch (i2) {
            case 0:
                return "Core_EncryptionHandler setUpStorage(): Storage encryption: saved storageEncryptionState : " + ((StorageEncryptionState) obj2) + ", sharedPrefEncryptionVersion = " + ((SharedPrefState) obj) + ", shouldEncryptStorage: " + z;
            case 1:
                StringBuilder sbW = w.w("FCM_8.2.0_FcmController processToken() oldId: = ", (String) obj2, " token = ", (String) obj, "--updating[true/false]: ");
                sbW.append(z);
                return sbW.toString();
            default:
                return Http2Connection.ReaderRunnable.settings$lambda$0((Http2Connection.ReaderRunnable) obj2, z, (Settings) obj);
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, boolean z, int i2) {
        this.f24571a = i2;
        this.f24572c = obj2;
        this.f24573d = obj3;
        this.b = z;
    }
}
