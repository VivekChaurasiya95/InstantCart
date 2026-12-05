package com.moengage.core.internal.data.userattributes;

import kotlin.collections.z;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24053a;
    public final /* synthetic */ com.moengage.core.internal.model.d b;

    public /* synthetic */ a(h hVar, com.moengage.core.internal.model.d dVar, int i2) {
        this.f24053a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24053a;
        com.moengage.core.internal.model.d dVar = this.b;
        switch (i2) {
            case 0:
                return z.c(new com.moengage.core.internal.model.logging.d("Attribute", com.moengage.core.internal.logger.e.b(com.moengage.core.internal.model.d.Companion.serializer(), dVar)));
            case 1:
                return "Core_UserAttributeHandler getEventForAttribute() : " + dVar;
            case 2:
                return androidx.camera.camera2.internal.l.v(new StringBuilder("Core_UserAttributeHandler Not supported data-type for attribute name: "), dVar.f24217a, ". Supported data types: String, Int, Long, Double, Float, Boolean, Date, IntArray, FloatArray, DoubleArray, ShortArray , LongArray, Array<Int>, Array<String>, Array<Short>, Array<Float>, Array<Double>, Array<Long>GeoLocation, Location, JSONObject and JSONArray");
            case 3:
                return z.c(new com.moengage.core.internal.model.logging.d("Attribute", com.moengage.core.internal.logger.e.b(com.moengage.core.internal.model.d.Companion.serializer(), dVar)));
            default:
                return androidx.camera.camera2.internal.l.v(new StringBuilder("Core_UserAttributeHandler trackUserAttribute(): user attribute with name "), dVar.f24217a, " is not trackable");
        }
    }

    public /* synthetic */ a(com.moengage.core.internal.model.d dVar, int i2) {
        this.f24053a = i2;
        this.b = dVar;
    }
}
