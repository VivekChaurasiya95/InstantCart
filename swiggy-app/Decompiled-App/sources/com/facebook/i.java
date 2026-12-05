package com.facebook;

import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements com.facebook.internal.g, ObjectConstructor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16261a;
    public final /* synthetic */ String b;

    public /* synthetic */ i(String str, int i2) {
        this.f16261a = i2;
        this.b = str;
    }

    @Override // com.facebook.internal.g
    public void b(boolean z) {
        String str = this.b;
        if (z) {
            try {
                in.swiggy.android.discovery.b.N(str);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        int i2 = this.f16261a;
        String str = this.b;
        switch (i2) {
            case 1:
                return ConstructorConstructor.lambda$newUnsafeAllocator$20(str);
            case 2:
                return ConstructorConstructor.lambda$newDefaultConstructor$7(str);
            case 3:
                return ConstructorConstructor.lambda$newDefaultConstructor$8(str);
            case 4:
                return ConstructorConstructor.lambda$get$2(str);
            case 5:
                return ConstructorConstructor.lambda$get$3(str);
            default:
                return ConstructorConstructor.lambda$get$4(str);
        }
    }
}
