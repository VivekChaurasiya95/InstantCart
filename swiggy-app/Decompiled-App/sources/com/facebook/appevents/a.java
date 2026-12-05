package com.facebook.appevents;

import android.preference.PreferenceManager;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ReentrantReadWriteLock f15939a = new ReentrantReadWriteLock();
    public static String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f15940c;

    public static void a() {
        if (f15940c) {
            return;
        }
        f15939a.writeLock().lock();
        try {
            if (!f15940c) {
                b = PreferenceManager.getDefaultSharedPreferences(com.facebook.k.a()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                f15940c = true;
            }
        } finally {
            f15939a.writeLock().unlock();
        }
    }
}
