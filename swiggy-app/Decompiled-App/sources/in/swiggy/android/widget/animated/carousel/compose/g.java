package in.swiggy.android.widget.animated.carousel.compose;

import androidx.compose.runtime.d0;
import androidx.compose.runtime.h1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68857a;
    public final /* synthetic */ LifecycleOwner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f68858c;

    public /* synthetic */ g(LifecycleOwner lifecycleOwner, h1 h1Var, int i2) {
        this.f68857a = i2;
        this.b = lifecycleOwner;
        this.f68858c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f68857a;
        final h1 h1Var = this.f68858c;
        final LifecycleOwner lifecycleOwner = this.b;
        d0 d0Var = (d0) obj;
        switch (i2) {
            case 0:
                d0Var.getClass();
                final int i3 = 0;
                LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: in.swiggy.android.widget.animated.carousel.compose.m
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        int i4 = i3;
                        h1 h1Var2 = h1Var;
                        LifecycleOwner lifecycleOwner3 = lifecycleOwner;
                        switch (i4) {
                            case 0:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(event == Lifecycle.Event.ON_RESUME || lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                            case 1:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                            case 2:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                            default:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                        }
                    }
                };
                lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
                return new androidx.activity.compose.l(17, lifecycleOwner, lifecycleEventObserver);
            case 1:
                d0Var.getClass();
                final int i4 = 1;
                LifecycleEventObserver lifecycleEventObserver2 = new LifecycleEventObserver() { // from class: in.swiggy.android.widget.animated.carousel.compose.m
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        int i5 = i4;
                        h1 h1Var2 = h1Var;
                        LifecycleOwner lifecycleOwner3 = lifecycleOwner;
                        switch (i5) {
                            case 0:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(event == Lifecycle.Event.ON_RESUME || lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                            case 1:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                            case 2:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                            default:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                        }
                    }
                };
                lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver2);
                return new androidx.activity.compose.l(19, lifecycleOwner, lifecycleEventObserver2);
            case 2:
                d0Var.getClass();
                final int i5 = 2;
                LifecycleEventObserver lifecycleEventObserver3 = new LifecycleEventObserver() { // from class: in.swiggy.android.widget.animated.carousel.compose.m
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        int i6 = i5;
                        h1 h1Var2 = h1Var;
                        LifecycleOwner lifecycleOwner3 = lifecycleOwner;
                        switch (i6) {
                            case 0:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(event == Lifecycle.Event.ON_RESUME || lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                            case 1:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                            case 2:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                            default:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                        }
                    }
                };
                lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver3);
                return new androidx.activity.compose.l(22, lifecycleOwner, lifecycleEventObserver3);
            case 3:
                d0Var.getClass();
                final int i6 = 3;
                LifecycleEventObserver lifecycleEventObserver4 = new LifecycleEventObserver() { // from class: in.swiggy.android.widget.animated.carousel.compose.m
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        int i7 = i6;
                        h1 h1Var2 = h1Var;
                        LifecycleOwner lifecycleOwner3 = lifecycleOwner;
                        switch (i7) {
                            case 0:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(event == Lifecycle.Event.ON_RESUME || lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                            case 1:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                            case 2:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                            default:
                                lifecycleOwner2.getClass();
                                event.getClass();
                                h1Var2.setValue(Boolean.valueOf(lifecycleOwner3.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                                break;
                        }
                    }
                };
                lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver4);
                return new androidx.activity.compose.l(24, lifecycleOwner, lifecycleEventObserver4);
            default:
                d0Var.getClass();
                in.swiggy.android.widget.horizontal.menu.item.compose.e eVar = new in.swiggy.android.widget.horizontal.menu.item.compose.e(h1Var);
                lifecycleOwner.getLifecycle().addObserver(eVar);
                return new androidx.activity.compose.l(27, lifecycleOwner, eVar);
        }
    }
}
