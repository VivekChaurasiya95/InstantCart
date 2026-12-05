package com.moengage.core.internal.data.deviceattributes;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24021a;
    public final /* synthetic */ com.moengage.core.internal.b b;

    public /* synthetic */ b(com.moengage.core.internal.b bVar, int i2) {
        this.f24021a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24021a;
        com.moengage.core.internal.b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.getClass();
                return "Core_DeviceAttributeHandler storeDeviceAttribute(): attribute name or value is blank";
            case 1:
                bVar.getClass();
                return "Core_DeviceAttributeHandler storeDeviceAttribute(): data tracking disabled";
            case 2:
                bVar.getClass();
                return "Core_DeviceAttributeHandler trackDeviceAttribute() : Device attribute already sent once will not be sent again.";
            case 3:
                bVar.getClass();
                return "Core_DeviceAttributeHandler trackDeviceAttribute() : Device attribute will be sent to server";
            default:
                bVar.getClass();
                return "Core_DeviceAttributeHandler trackDeviceAttribute() : ";
        }
    }
}
