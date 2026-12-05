package in.swiggy.android.networkutils;

import android.content.Context;
import com.bumptech.glide.f;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commons.exceptions.Swiggy429InternalErrorException;
import in.swiggy.android.commons.exceptions.SwiggyExpiredTokenException;
import in.swiggy.android.commons.exceptions.SwiggyInternalErrorException;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.network.utils.i;
import kotlin.Lazy;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends io.reactivex.subscribers.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.reactivex.functions.a f60319a;
    public final /* synthetic */ io.reactivex.functions.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.b f60320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f60321d;

    public e(c cVar, io.reactivex.functions.a aVar, io.reactivex.functions.b bVar, in.swiggy.android.tejas.b bVar2) {
        this.f60321d = cVar;
        this.f60319a = aVar;
        this.b = bVar;
        this.f60320c = bVar2;
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        io.reactivex.functions.a aVar = this.f60319a;
        if (aVar != null) {
            f.g(aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0087 A[Catch: Exception -> 0x004a, TryCatch #0 {Exception -> 0x004a, blocks: (B:3:0x0006, B:5:0x0018, B:7:0x0026, B:8:0x0033, B:10:0x003e, B:12:0x0042, B:15:0x004c, B:17:0x005d, B:18:0x0064, B:20:0x0068, B:22:0x006c, B:29:0x0081, B:30:0x0087, B:31:0x008c), top: B:35:0x0006 }] */
    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        c cVar = this.f60321d;
        in.swiggy.android.commonsFeature.b bVar = cVar.f60315c;
        try {
            Lazy lazy = cVar.f60316d.f32031a;
            if (((com.facebook.network.connectionclass.e) lazy.getF87262a()).b.get() != 0) {
                com.facebook.network.connectionclass.e eVar = (com.facebook.network.connectionclass.e) lazy.getF87262a();
                if (eVar.b.decrementAndGet() == 0) {
                    eVar.f16371c.removeMessages(1);
                    eVar.a();
                    com.facebook.network.connectionclass.e.f16369e = -1L;
                }
            }
            w.i("c", "Request failed", th);
            if (bVar.j0() != null) {
                if (th instanceof SwiggyExpiredTokenException) {
                    bVar.j0().A();
                } else {
                    Context applicationContext = ((CommonAppApplication) cVar.f60317e).getApplicationContext();
                    applicationContext.getClass();
                    if (!i.p(applicationContext)) {
                        bVar.j0().S();
                    }
                }
            }
            io.reactivex.functions.b bVar2 = this.b;
            if (bVar2 != null) {
                if (th instanceof HttpException) {
                    int iCode = ((HttpException) th).code();
                    if (iCode == 403) {
                        th = new SwiggyInternalErrorException(null);
                    } else if (iCode == 429) {
                        th = new Swiggy429InternalErrorException(null);
                    } else if (iCode == 503) {
                        th = new SwiggyInternalErrorException(null);
                    }
                }
                f.h(bVar2, th);
            }
        } catch (Exception e2) {
            w.l("c", e2);
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        in.swiggy.android.tejas.b bVar = this.f60320c;
        if (bVar != null) {
            bVar.a(obj);
        }
        Lazy lazy = this.f60321d.f60316d.f32031a;
        if (((com.facebook.network.connectionclass.e) lazy.getF87262a()).b.get() != 0) {
            com.facebook.network.connectionclass.e eVar = (com.facebook.network.connectionclass.e) lazy.getF87262a();
            if (eVar.b.decrementAndGet() == 0) {
                eVar.f16371c.removeMessages(1);
                eVar.a();
                com.facebook.network.connectionclass.e.f16369e = -1L;
            }
        }
    }
}
