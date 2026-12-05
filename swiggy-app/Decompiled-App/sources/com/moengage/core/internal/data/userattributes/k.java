package com.moengage.core.internal.data.userattributes;

import kotlin.collections.builders.MapBuilder;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24069a;
    public final /* synthetic */ MapBuilder b;

    public /* synthetic */ k(MapBuilder mapBuilder) {
        this.f24069a = 0;
        this.b = mapBuilder;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24069a;
        MapBuilder mapBuilder = this.b;
        switch (i2) {
            case 0:
                kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                aVar.getClass();
                z1 z1Var = z1.f88597a;
                return z.c(new com.moengage.core.internal.model.logging.d("updatedIdentifiers", aVar.d(new r0(z1Var, z1Var), mapBuilder)));
            case 1:
                return "Core_UserIdentityHandler updateIdentifier() : update identifiers:" + mapBuilder;
            default:
                return "Core_UserIdentityHandler updateIdentifier() : Merged identifiers: " + mapBuilder;
        }
    }

    public /* synthetic */ k(l lVar, MapBuilder mapBuilder, int i2) {
        this.f24069a = i2;
        this.b = mapBuilder;
    }
}
