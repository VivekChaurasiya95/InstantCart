package com.moengage.core.internal.remoteconfig;

import com.moengage.core.internal.model.remoteconfig.e;
import com.moengage.core.internal.model.remoteconfig.f;
import com.moengage.core.internal.model.remoteconfig.g;
import com.moengage.core.internal.model.remoteconfig.h;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.p0;
import kotlin.collections.x0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EmptySet f24506a = EmptySet.f87282a;
    public static final Set b = x0.b("NOTIFICATION_RECEIVED_MOE");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f24507c = p0.c();

    public static final c a() {
        f fVar = new f(true, true, false, false, false, new b(false));
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet(b);
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        EmptySet emptySet = EmptySet.f87282a;
        return new c(true, fVar, new com.moengage.core.internal.model.remoteconfig.c(1800000L, 60L, 30, hashSet, hashSet2, 43200L, hashSet3, hashSet4, true, hashSet5, 43200L, 1000, false, 3L, emptySet, emptySet, 43200L, emptySet), new com.moengage.core.internal.model.remoteconfig.b(1800000L, new HashSet()), new com.google.android.play.core.splitcompat.c(10800000L, f24506a, f24507c), new e(0, false), new h(10800000L), new com.moengage.core.internal.model.remoteconfig.d(true), new g(false), 604800000L, new com.moengage.core.internal.model.remoteconfig.a(5184000L, true), new com.moengage.core.internal.model.f(false), new a(null));
    }
}
