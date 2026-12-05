package in.swiggy.android.commonsui.utils.coil;

import android.content.Context;
import coil.fetch.h;
import kotlin.coroutines.d;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32562a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f32563c;

    public c(Context context, String str, String str2) {
        str.getClass();
        context.getClass();
        this.f32562a = str;
        this.b = str2;
        this.f32563c = context;
    }

    @Override // coil.fetch.h
    public final Object a(d dVar) {
        e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new SvgFetcher$fetch$2(this, null), dVar);
    }
}
