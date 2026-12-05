package androidx.sqlite.db.framework;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class f implements androidx.sqlite.db.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12010a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.sqlite.db.a f12011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f12014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12015g;

    public f(Context context, String str, androidx.sqlite.db.a aVar, boolean z, boolean z2) {
        context.getClass();
        aVar.getClass();
        this.f12010a = context;
        this.b = str;
        this.f12011c = aVar;
        this.f12012d = z;
        this.f12013e = z2;
        this.f12014f = LazyKt.lazy(new androidx.compose.foundation.relocation.b(this, 20));
    }

    @Override // androidx.sqlite.db.d
    public final b I0() {
        return ((e) this.f12014f.getF87262a()).a(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Lazy lazy = this.f12014f;
        if (lazy.isInitialized()) {
            ((e) lazy.getF87262a()).close();
        }
    }

    @Override // androidx.sqlite.db.d
    public final String getDatabaseName() {
        return this.b;
    }

    @Override // androidx.sqlite.db.d
    public final void setWriteAheadLoggingEnabled(boolean z) {
        Lazy lazy = this.f12014f;
        if (lazy.isInitialized()) {
            ((e) lazy.getF87262a()).setWriteAheadLoggingEnabled(z);
        }
        this.f12015g = z;
    }
}
