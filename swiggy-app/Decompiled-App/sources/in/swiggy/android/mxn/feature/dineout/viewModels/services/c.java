package in.swiggy.android.mxn.feature.dineout.viewModels.services;

import androidx.compose.runtime.composer.gapbuffer.changelist.m0;
import androidx.concurrent.futures.q;
import in.swiggy.android.commons.utils.f;
import io.reactivex.android.schedulers.e;
import io.reactivex.internal.functions.d;
import io.reactivex.j;
import io.reactivex.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.dineout.favourite.b f58719a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f58720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.subjects.c f58721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f58722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.subjects.b f58723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f58724g;

    public c(in.swiggy.android.tejas.commons.feature.dineout.favourite.b bVar, in.swiggy.android.repositories.interfaces.a aVar) {
        aVar.getClass();
        this.f58719a = bVar;
        this.b = aVar;
        h1 h1VarD = f.d();
        this.f58720c = n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(f.b().R0()));
        io.reactivex.subjects.c cVar = new io.reactivex.subjects.c();
        this.f58721d = cVar;
        e eVarA = io.reactivex.android.schedulers.b.a();
        s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.f58722e = new a(this);
        j jVarObserveOn = cVar.subscribeOn(sVar).observeOn(eVarA);
        final DineoutFavouriteService$subscribeToLastItem$1 dineoutFavouriteService$subscribeToLastItem$1 = new DineoutFavouriteService$subscribeToLastItem$1(1, this, c.class, "handleOnLastItemSaved", "handleOnLastItemSaved(Lin/swiggy/android/tejas/Response;)V", 0);
        final int i2 = 0;
        io.reactivex.functions.b bVar2 = new io.reactivex.functions.b() { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.services.b
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i3 = i2;
                Function1 function1 = dineoutFavouriteService$subscribeToLastItem$1;
                switch (i3) {
                    case 0:
                        ((DineoutFavouriteService$subscribeToLastItem$1) function1).invoke(obj);
                        break;
                    default:
                        ((DineoutFavouriteService$subscribeToLastItem$2) function1).invoke(obj);
                        break;
                }
            }
        };
        final DineoutFavouriteService$subscribeToLastItem$2 dineoutFavouriteService$subscribeToLastItem$2 = new DineoutFavouriteService$subscribeToLastItem$2(1, this, c.class, "handleSubscriptionError", "handleSubscriptionError(Ljava/lang/Throwable;)V", 0);
        final int i3 = 1;
        io.reactivex.disposables.b bVarSubscribe = jVarObserveOn.subscribe(bVar2, new io.reactivex.functions.b() { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.services.b
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                int i4 = i3;
                Function1 function1 = dineoutFavouriteService$subscribeToLastItem$2;
                switch (i4) {
                    case 0:
                        ((DineoutFavouriteService$subscribeToLastItem$1) function1).invoke(obj);
                        break;
                    default:
                        ((DineoutFavouriteService$subscribeToLastItem$2) function1).invoke(obj);
                        break;
                }
            }
        });
        d.b(bVarSubscribe, "disposable is null");
        new m0(16).a(bVarSubscribe);
        this.f58723f = new io.reactivex.subjects.b();
        this.f58724g = "0";
    }

    public final void a() {
        io.reactivex.subjects.b bVar = this.f58723f;
        Object objA = bVar.a();
        in.swiggy.android.repositories.interfaces.a aVar = this.b;
        if (objA == null || Intrinsics.e(bVar.a(), Boolean.valueOf(!((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()))) {
            bVar.onNext(Boolean.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()));
        }
    }
}
