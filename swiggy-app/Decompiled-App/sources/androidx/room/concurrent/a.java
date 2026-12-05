package androidx.room.concurrent;

import in.swiggy.android.commonsui.ui.fragment.e;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f11692c = new e(14);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f11693d = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f11694a;
    public final in.swiggy.android.web.intentChooser.b b;

    public a(String str, boolean z) {
        ReentrantLock reentrantLock;
        synchronized (f11692c) {
            try {
                LinkedHashMap linkedHashMap = f11693d;
                Object reentrantLock2 = linkedHashMap.get(str);
                if (reentrantLock2 == null) {
                    reentrantLock2 = new ReentrantLock();
                    linkedHashMap.put(str, reentrantLock2);
                }
                reentrantLock = (ReentrantLock) reentrantLock2;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f11694a = reentrantLock;
        this.b = z ? new in.swiggy.android.web.intentChooser.b(str) : null;
    }
}
