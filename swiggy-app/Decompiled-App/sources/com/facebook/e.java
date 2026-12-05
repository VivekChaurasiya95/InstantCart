package com.facebook;

import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.internal.j f16248a;
    public final /* synthetic */ AccessToken b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f16249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashSet f16250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashSet f16251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashSet f16252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f16253g;

    public /* synthetic */ e(androidx.camera.core.internal.j jVar, AccessToken accessToken, AtomicBoolean atomicBoolean, HashSet hashSet, HashSet hashSet2, HashSet hashSet3, g gVar) {
        this.f16248a = jVar;
        this.b = accessToken;
        this.f16249c = atomicBoolean;
        this.f16250d = hashSet;
        this.f16251e = hashSet2;
        this.f16252f = hashSet3;
        this.f16253g = gVar;
    }

    public final void a(r rVar) {
        long j2;
        Date date;
        AccessToken accessToken = this.b;
        AtomicBoolean atomicBoolean = this.f16249c;
        AtomicBoolean atomicBoolean2 = this.f16253g.f16258d;
        rVar.getClass();
        androidx.camera.core.internal.j jVar = this.f16248a;
        String str = (String) jVar.f1678c;
        int i2 = jVar.f1677a;
        Long l2 = (Long) jVar.f1679d;
        String str2 = (String) jVar.f1680e;
        try {
            com.google.android.material.shape.e eVar = g.f16254f;
            if (eVar.q().f16257c != null) {
                AccessToken accessToken2 = eVar.q().f16257c;
                if ((accessToken2 != null ? accessToken2.f15888i : null) == accessToken.f15888i) {
                    if (!atomicBoolean.get() && str == null && i2 == 0) {
                        return;
                    }
                    Date date2 = accessToken.f15881a;
                    if (jVar.f1677a != 0) {
                        date = new Date(((long) jVar.f1677a) * 1000);
                        j2 = 1000;
                    } else {
                        if (jVar.b != 0) {
                            j2 = 1000;
                            date2 = new Date((((long) jVar.b) * 1000) + new Date().getTime());
                        } else {
                            j2 = 1000;
                        }
                        date = date2;
                    }
                    if (str == null) {
                        str = accessToken.f15884e;
                    }
                    String str3 = str;
                    String str4 = accessToken.f15887h;
                    String str5 = accessToken.f15888i;
                    Collection collection = atomicBoolean.get() ? this.f16250d : accessToken.b;
                    Collection collection2 = atomicBoolean.get() ? this.f16251e : accessToken.f15882c;
                    Collection collection3 = atomicBoolean.get() ? this.f16252f : accessToken.f15883d;
                    AccessTokenSource accessTokenSource = accessToken.f15885f;
                    Date date3 = new Date();
                    Date date4 = l2 != null ? new Date(l2.longValue() * j2) : accessToken.f15889j;
                    if (str2 == null) {
                        str2 = accessToken.f15890k;
                    }
                    eVar.q().c(new AccessToken(str3, str4, str5, collection, collection2, collection3, accessTokenSource, date, date3, date4, str2), true);
                }
            }
        } finally {
            atomicBoolean2.set(false);
        }
    }
}
