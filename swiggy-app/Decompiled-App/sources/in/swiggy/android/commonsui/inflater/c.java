package in.swiggy.android.commonsui.inflater;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.concurrent.futures.q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.appevents.internal.e;
import in.swiggy.android.feature.home.bookinghud.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f32293a;
    public final q b = n.a(o0.f88175a.plus(n.d()));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f32294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f32295d;

    public c(Context context) {
        this.f32293a = context;
        final int i2 = 0;
        this.f32294c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.inflater.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                c cVar = this.b;
                switch (i3) {
                    case 0:
                        return new a(cVar.f32293a);
                    default:
                        return new a(f.g0(cVar.f32293a));
                }
            }
        });
        final int i3 = 1;
        this.f32295d = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commonsui.inflater.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        return new a(cVar.f32293a);
                    default:
                        return new a(f.g0(cVar.f32293a));
                }
            }
        });
        Activity activityQ = e.q(context);
        ComponentActivity componentActivity = activityQ instanceof ComponentActivity ? (ComponentActivity) activityQ : null;
        Lifecycle lifecycle = componentActivity != null ? componentActivity.getLifecycle() : null;
        if (lifecycle != null) {
            lifecycle.addObserver(this);
        }
    }

    public final void a(int i2, ViewGroup viewGroup, Function1 function1) {
        n.w(this.b, null, null, new SwiggyAsyncLayoutInflater$inflate$1(this, i2, viewGroup, function1, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(int i2, ViewGroup viewGroup, boolean z, ContinuationImpl continuationImpl) throws Throwable {
        SwiggyAsyncLayoutInflater$inflateAsync$1 swiggyAsyncLayoutInflater$inflateAsync$1;
        if (continuationImpl instanceof SwiggyAsyncLayoutInflater$inflateAsync$1) {
            swiggyAsyncLayoutInflater$inflateAsync$1 = (SwiggyAsyncLayoutInflater$inflateAsync$1) continuationImpl;
            int i3 = swiggyAsyncLayoutInflater$inflateAsync$1.f32290c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                swiggyAsyncLayoutInflater$inflateAsync$1.f32290c = i3 - Integer.MIN_VALUE;
            } else {
                swiggyAsyncLayoutInflater$inflateAsync$1 = new SwiggyAsyncLayoutInflater$inflateAsync$1(this, continuationImpl);
            }
        } else {
            swiggyAsyncLayoutInflater$inflateAsync$1 = new SwiggyAsyncLayoutInflater$inflateAsync$1(this, continuationImpl);
        }
        Object objD = swiggyAsyncLayoutInflater$inflateAsync$1.f32289a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = swiggyAsyncLayoutInflater$inflateAsync$1.f32290c;
        if (i4 == 0) {
            l.b(objD);
            a aVar = z ? (a) this.f32295d.getF87262a() : (a) this.f32294c.getF87262a();
            swiggyAsyncLayoutInflater$inflateAsync$1.f32290c = 1;
            aVar.getClass();
            objD = n.D(o0.f88175a, new BackgroundInflater$inflate$2(aVar, i2, viewGroup, null), swiggyAsyncLayoutInflater$inflateAsync$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objD);
        }
        return (View) objD;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        lifecycleOwner.getClass();
        event.getClass();
        if (event == Lifecycle.Event.ON_DESTROY) {
            n.j(this.b.b);
        }
    }
}
