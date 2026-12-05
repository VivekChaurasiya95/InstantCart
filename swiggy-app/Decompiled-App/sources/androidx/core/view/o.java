package androidx.core.view;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.maps.MapView;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9980a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9981c;

    public /* synthetic */ o(int i2, Object obj, Object obj2) {
        this.f9980a = i2;
        this.b = obj;
        this.f9981c = obj2;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        int i2 = this.f9980a;
        Object obj = this.f9981c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                q qVar = (q) obj2;
                s sVar = (s) obj;
                qVar.getClass();
                if (event == Lifecycle.Event.ON_DESTROY) {
                    qVar.b(sVar);
                }
                break;
            case 1:
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj2;
                MapView mapView = (MapView) obj;
                h1Var.getClass();
                mapView.getClass();
                lifecycleOwner.getClass();
                event.getClass();
                event.getTargetState();
                switch (com.google.maps.android.compose.h.f23407a[event.ordinal()]) {
                    case 1:
                        if (h1Var.getValue() != Lifecycle.Event.ON_STOP) {
                            mapView.b(new Bundle());
                        }
                        break;
                    case 2:
                        mapView.h();
                        break;
                    case 3:
                        mapView.f();
                        break;
                    case 4:
                        mapView.e();
                        break;
                    case 5:
                        mapView.i();
                        break;
                    case 6:
                        break;
                    default:
                        kotlinx.io.a.z();
                        break;
                }
                h1Var.setValue(event);
                break;
            default:
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) obj;
                lifecycleOwner.getClass();
                event.getClass();
                if (!((Ref$BooleanRef) obj2).f87424a) {
                    int i3 = in.swiggy.android.widget.grid.open.item.v4.compose.p0.f72780a[event.ordinal()];
                    if (i3 == 1) {
                        h1Var2.setValue(Boolean.TRUE);
                        break;
                    } else if (i3 == 2) {
                        h1Var2.setValue(Boolean.FALSE);
                        break;
                    }
                }
                break;
        }
    }
}
