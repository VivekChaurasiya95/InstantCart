package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.inputmethod.EditorInfo;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f10570j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile i f10571k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f10572a;
    public final androidx.collection.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f10573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f10574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f10575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f10576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.moengage.core.internal.utils.a f10577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f10579i;

    public i(s sVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f10572a = reentrantReadWriteLock;
        this.f10573c = 3;
        this.f10576f = sVar.f10596a;
        int i2 = sVar.b;
        this.f10578h = i2;
        this.f10579i = sVar.f10597c;
        this.f10574d = new Handler(Looper.getMainLooper());
        this.b = new androidx.collection.h(0);
        this.f10577g = new com.moengage.core.internal.utils.a(11);
        f fVar = new f(this);
        this.f10575e = fVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i2 == 0) {
            try {
                this.f10573c = 0;
            } catch (Throwable th) {
                this.f10572a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (c() == 0) {
            fVar.b();
        }
    }

    public static i a() {
        i iVar;
        synchronized (f10570j) {
            iVar = f10571k;
            in.swiggy.android.feature.logout.a.o(iVar != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return iVar;
    }

    public static boolean d() {
        return f10571k != null;
    }

    public final int b(int i2, CharSequence charSequence) {
        in.swiggy.android.feature.logout.a.o(c() == 1, "Not initialized yet");
        in.swiggy.android.feature.logout.a.n(charSequence, "charSequence cannot be null");
        return this.f10575e.a(i2, charSequence);
    }

    public final int c() {
        this.f10572a.readLock().lock();
        try {
            return this.f10573c;
        } finally {
            this.f10572a.readLock().unlock();
        }
    }

    public final void e() {
        in.swiggy.android.feature.logout.a.o(this.f10578h == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (c() == 1) {
            return;
        }
        this.f10572a.writeLock().lock();
        try {
            if (this.f10573c == 0) {
                this.f10572a.writeLock().unlock();
                return;
            }
            this.f10573c = 0;
            this.f10572a.writeLock().unlock();
            this.f10575e.b();
        } catch (Throwable th) {
            this.f10572a.writeLock().unlock();
            throw th;
        }
    }

    public final void f(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f10572a.writeLock().lock();
        try {
            this.f10573c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.f10572a.writeLock().unlock();
            this.f10574d.post(new androidx.core.provider.a(arrayList, this.f10573c, th));
        } catch (Throwable th2) {
            this.f10572a.writeLock().unlock();
            throw th2;
        }
    }

    public final CharSequence g(int i2, int i3, int i4, CharSequence charSequence) {
        in.swiggy.android.feature.logout.a.o(c() == 1, "Not initialized yet");
        in.swiggy.android.feature.logout.a.m(i2, "start cannot be negative");
        in.swiggy.android.feature.logout.a.m(i3, "end cannot be negative");
        in.swiggy.android.feature.logout.a.m(Integer.MAX_VALUE, "maxEmojiCount cannot be negative");
        in.swiggy.android.feature.logout.a.j(i2 <= i3, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        in.swiggy.android.feature.logout.a.j(i2 <= charSequence.length(), "start should be < than charSequence length");
        in.swiggy.android.feature.logout.a.j(i3 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i2 == i3) {
            return charSequence;
        }
        return this.f10575e.c(charSequence, i2, i3, i4 == 1);
    }

    public final void h(g gVar) {
        in.swiggy.android.feature.logout.a.n(gVar, "initCallback cannot be null");
        this.f10572a.writeLock().lock();
        try {
            if (this.f10573c == 1 || this.f10573c == 2) {
                this.f10574d.post(new androidx.core.provider.a(gVar, this.f10573c));
            } else {
                this.b.add(gVar);
            }
        } finally {
            this.f10572a.writeLock().unlock();
        }
    }

    public final void i(EditorInfo editorInfo) {
        if (c() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f10575e.d(editorInfo);
    }
}
