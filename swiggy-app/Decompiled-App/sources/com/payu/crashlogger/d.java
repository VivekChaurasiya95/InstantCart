package com.payu.crashlogger;

import android.content.Context;
import androidx.concurrent.futures.q;
import coil.f;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static com.payu.crashlogger.request.b f25102c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f25104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final JSONArray f25105f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f25101a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ReentrantLock f25103d = new ReentrantLock();

    static {
        f fVar = new f(a0.f87708a, 2);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        f25104e = n.a(kotlinx.coroutines.scheduling.d.f88225a.plus(fVar));
        f25105f = new JSONArray();
    }
}
