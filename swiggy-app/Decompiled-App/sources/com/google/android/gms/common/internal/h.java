package com.google.android.gms.common.internal;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f20758a;
    public final Set b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f20759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f20761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.signin.a f20762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f20763g;

    public h(String str, String str2, Set set) {
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f20758a = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f20759c = map;
        this.f20760d = str;
        this.f20761e = str2;
        this.f20762f = com.google.android.gms.signin.a.f21777a;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.b = Collections.unmodifiableSet(hashSet);
        } else {
            it.next().getClass();
            defpackage.e.c();
            throw null;
        }
    }
}
