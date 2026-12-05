package com.bureau.base;

import androidx.camera.core.impl.utils.executor.i;
import com.bureau.devicefingerprint.models.EncryptedDeviceData;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EncryptedDeviceData f15672e;

    public e(EncryptedDeviceData encryptedDeviceData) {
        this.f15672e = encryptedDeviceData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f15672e == ((e) obj).f15672e;
    }

    public final int hashCode() {
        return this.f15672e.hashCode();
    }

    public final String toString() {
        return "Success(data=" + this.f15672e + ")";
    }
}
