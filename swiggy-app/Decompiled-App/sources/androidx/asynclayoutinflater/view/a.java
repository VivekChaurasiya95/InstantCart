package androidx.asynclayoutinflater.view;

import android.os.Handler;
import android.os.Message;
import com.google.android.material.snackbar.o;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f884a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f884a = i2;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f884a) {
            case 0:
                f fVar = (f) this.b;
                c cVar = (c) message.obj;
                if (cVar.f888d == null) {
                    cVar.f888d = fVar.f892a.inflate(cVar.f887c, cVar.b, false);
                }
                cVar.f889e.b(cVar.f887c, cVar.f888d, cVar.b);
                d dVar = fVar.f893c;
                dVar.getClass();
                cVar.f889e = null;
                cVar.f886a = null;
                cVar.b = null;
                cVar.f887c = 0;
                cVar.f888d = null;
                dVar.b.a(cVar);
                return true;
            case 1:
                com.bumptech.glide.load.resource.gif.e eVar = (com.bumptech.glide.load.resource.gif.e) this.b;
                int i2 = message.what;
                if (i2 == 1) {
                    eVar.h((com.bumptech.glide.load.resource.gif.d) message.obj);
                    return true;
                }
                if (i2 == 2) {
                    eVar.f15476d.n((com.bumptech.glide.load.resource.gif.d) message.obj);
                }
                return false;
            default:
                if (message.what != 0) {
                    return false;
                }
                androidx.appcompat.view.f fVar2 = (androidx.appcompat.view.f) this.b;
                o oVar = (o) message.obj;
                synchronized (fVar2.b) {
                    if (((o) fVar2.f370d) == oVar || ((o) fVar2.f371e) == oVar) {
                        fVar2.v(oVar, 2);
                    }
                    break;
                }
                return true;
        }
    }
}
