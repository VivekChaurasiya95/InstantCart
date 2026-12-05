package com.bureau.backendconfig;

import android.content.ContentResolver;
import android.content.Context;
import com.bureau.devicefingerprint.datacollectors.c;
import com.bureau.devicefingerprint.tools.NDKMappers;
import dagger.internal.e;
import defpackage.g2;
import defpackage.l;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15632a;
    public final e b;

    public a(l lVar, e eVar) {
        this.f15632a = 3;
        this.b = eVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        int i2 = this.f15632a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                return new BureauBackendConfigInternal((com.bureau.backendconfig.data.repository.a) eVar.get());
            case 1:
                return new c((NDKMappers) eVar.get());
            case 2:
                return new g2((ContentResolver) eVar.get());
            default:
                Context context = (Context) eVar.get();
                context.getClass();
                ContentResolver contentResolver = context.getContentResolver();
                contentResolver.getClass();
                return contentResolver;
        }
    }

    public /* synthetic */ a(e eVar, int i2) {
        this.f15632a = i2;
        this.b = eVar;
    }
}
