package androidx.room;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11680a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.sqlite.db.c f11681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f11682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f11683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RoomDatabase$JournalMode f11685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f11686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f11687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Intent f11688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f11689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f11690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Set f11691m;
    public final String n;
    public final File o;
    public final Callable p;
    public final List q;
    public final List r;
    public final boolean s;
    public final androidx.sqlite.b t;
    public final CoroutineContext u;
    public boolean v;

    public c(Context context, String str, androidx.sqlite.db.c cVar, l lVar, List list, boolean z, RoomDatabase$JournalMode roomDatabase$JournalMode, Executor executor, Executor executor2, Intent intent, boolean z2, boolean z3, Set set, String str2, File file, Callable callable, List list2, List list3, boolean z4, androidx.sqlite.b bVar, CoroutineContext coroutineContext) {
        context.getClass();
        lVar.getClass();
        roomDatabase$JournalMode.getClass();
        executor.getClass();
        executor2.getClass();
        list2.getClass();
        list3.getClass();
        this.f11680a = context;
        this.b = str;
        this.f11681c = cVar;
        this.f11682d = lVar;
        this.f11683e = list;
        this.f11684f = z;
        this.f11685g = roomDatabase$JournalMode;
        this.f11686h = executor;
        this.f11687i = executor2;
        this.f11688j = intent;
        this.f11689k = z2;
        this.f11690l = z3;
        this.f11691m = set;
        this.n = str2;
        this.o = file;
        this.p = callable;
        this.q = list2;
        this.r = list3;
        this.s = z4;
        this.t = bVar;
        this.u = coroutineContext;
        this.v = true;
    }
}
