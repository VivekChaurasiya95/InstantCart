package in.swiggy.android.dash.tracking.cards.viewmodels;

import androidx.databinding.ObservableArrayList;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.flowable.k0;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends in.swiggy.android.commonsui.bindingadapters.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f41246a;
    public final /* synthetic */ in.swiggy.android.analytics.interfaces.a b;

    public i(j jVar, in.swiggy.android.analytics.interfaces.a aVar) {
        this.f41246a = jVar;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0055 A[Catch: all -> 0x0094, TRY_ENTER, TryCatch #0 {all -> 0x0094, blocks: (B:4:0x0006, B:7:0x000e, B:9:0x0018, B:12:0x001f, B:20:0x0055, B:22:0x0065, B:14:0x0035, B:16:0x0039), top: B:25:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0065 A[Catch: all -> 0x0094, TRY_LEAVE, TryCatch #0 {all -> 0x0094, blocks: (B:4:0x0006, B:7:0x000e, B:9:0x0018, B:12:0x001f, B:20:0x0055, B:22:0x0065, B:14:0x0035, B:16:0x0039), top: B:25:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // in.swiggy.android.commonsui.bindingadapters.h
    public final void b(int i2) {
        String pixelSeenUrl;
        String str;
        String str2;
        String id;
        j jVar = this.f41246a;
        ObservableArrayList observableArrayList = jVar.f41255m;
        if (i2 >= 0) {
            try {
                if (i2 >= observableArrayList.size()) {
                    return;
                }
                String str3 = jVar.f41249g;
                in.swiggy.android.dash.c cVar = (in.swiggy.android.dash.c) com.facebook.appevents.j.K(i2, observableArrayList);
                if (cVar != null) {
                    boolean z = true;
                    if (!(cVar instanceof k)) {
                        if (cVar instanceof m) {
                            id = ((m) cVar).a().getId();
                            pixelSeenUrl = ((m) cVar).f41259j.getPixelSeenUrl();
                        } else {
                            z = false;
                            pixelSeenUrl = null;
                            str = "-";
                            str2 = str;
                        }
                        if (z) {
                            this.b.a(this.b.f(i2, "track", str, str2, str3));
                            if (pixelSeenUrl != null) {
                                io.reactivex.disposables.a aVar = jVar.f41252j;
                                k0 k0VarC = jVar.f41248f.c(pixelSeenUrl);
                                ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(15), 17), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(16), 18));
                                k0VarC.c(consumerSingleObserver);
                                aVar.b(consumerSingleObserver);
                            }
                        }
                    }
                    id = ((k) cVar).a().getId();
                    pixelSeenUrl = ((k) cVar).f41256j.getPixelSeenUrl();
                    str2 = id;
                    str = "impression-track-media-item-card";
                    if (z) {
                        this.b.a(this.b.f(i2, "track", str, str2, str3));
                        if (pixelSeenUrl != null) {
                            io.reactivex.disposables.a aVar2 = jVar.f41252j;
                            k0 k0VarC2 = jVar.f41248f.c(pixelSeenUrl);
                            ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(15), 17), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(16), 18));
                            k0VarC2.c(consumerSingleObserver2);
                            aVar2.b(consumerSingleObserver2);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
