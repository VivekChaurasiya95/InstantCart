package com.bumptech.glide.load.model;

import android.content.Context;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.PersistedEvents;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f15382a;

    public y(int i2) {
        switch (i2) {
            case 1:
                this.f15382a = new HashMap();
                break;
            default:
                this.f15382a = new HashMap();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024 A[Catch: all -> 0x0050, TryCatch #0 {, blocks: (B:3:0x0001, B:11:0x001a, B:12:0x001e, B:14:0x0024, B:16:0x0036, B:17:0x0040, B:19:0x0046, B:10:0x0017, B:7:0x000b), top: B:27:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0046 A[Catch: all -> 0x0050, LOOP:1: B:17:0x0040->B:19:0x0046, LOOP_END, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:11:0x001a, B:12:0x001e, B:14:0x0024, B:16:0x0036, B:17:0x0040, B:19:0x0046, B:10:0x0017, B:7:0x000b), top: B:27:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x001e A[SYNTHETIC] */
    public synchronized void a(PersistedEvents persistedEvents) {
        com.facebook.appevents.m mVarC;
        Iterator it;
        Set<Map.Entry> set = null;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(persistedEvents)) {
            for (Map.Entry entry : set) {
                mVarC = c((AccessTokenAppIdPair) entry.getKey());
                if (mVarC != null) {
                    it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        mVarC.a((AppEvent) it.next());
                    }
                }
            }
        } else {
            try {
                Set setEntrySet = persistedEvents.f15937a.entrySet();
                setEntrySet.getClass();
                set = setEntrySet;
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, persistedEvents);
            }
            while (r4.hasNext()) {
                mVarC = c((AccessTokenAppIdPair) entry.getKey());
                if (mVarC != null) {
                    it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        mVarC.a((AppEvent) it.next());
                    }
                }
            }
        }
        throw th;
    }

    public synchronized int b() {
        int i2;
        int size;
        i2 = 0;
        for (com.facebook.appevents.m mVar : this.f15382a.values()) {
            synchronized (mVar) {
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(mVar)) {
                    try {
                        size = mVar.f16172c.size();
                    } catch (Throwable th) {
                        com.facebook.internal.instrument.crashshield.a.a(th, mVar);
                        size = 0;
                    }
                }
                size = 0;
            }
            i2 += size;
        }
        return i2;
    }

    public synchronized com.facebook.appevents.m c(AccessTokenAppIdPair accessTokenAppIdPair) {
        Context contextA;
        com.facebook.internal.c cVarV;
        com.facebook.appevents.m mVar = (com.facebook.appevents.m) this.f15382a.get(accessTokenAppIdPair);
        if (mVar == null && (cVarV = com.facebook.appevents.c.v((contextA = com.facebook.k.a()))) != null) {
            mVar = new com.facebook.appevents.m(cVarV, com.google.android.play.core.appupdate.b.W(contextA));
        }
        if (mVar == null) {
            return null;
        }
        this.f15382a.put(accessTokenAppIdPair, mVar);
        return mVar;
    }

    public synchronized Set d() {
        Set setKeySet;
        setKeySet = this.f15382a.keySet();
        setKeySet.getClass();
        return setKeySet;
    }
}
