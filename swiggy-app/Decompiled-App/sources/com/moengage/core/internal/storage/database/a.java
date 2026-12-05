package com.moengage.core.internal.storage.database;

import androidx.appcompat.app.v;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24576a;
    public final /* synthetic */ v b;

    public /* synthetic */ a(v vVar, int i2) {
        this.f24576a = i2;
        this.b = vVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24576a;
        v vVar = this.b;
        switch (i2) {
            case 0:
                vVar.getClass();
                return "Core_BaseDao insert() : ";
            case 1:
                vVar.getClass();
                return "Core_BaseDao query() : ";
            case 2:
                vVar.getClass();
                return "Core_BaseDao delete() : ";
            default:
                vVar.getClass();
                return "Core_BaseDao queryNumEntries() : ";
        }
    }
}
