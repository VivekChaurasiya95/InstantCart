package in.swiggy.android.discovery.overlay;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.mndutils.navigation.g4;
import in.swiggy.android.mndutils.navigation.m4;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f42023a;
    public OverlayState b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OverlayState f42024c;

    public a(MediatorLiveData mediatorLiveData) {
        mediatorLiveData.getClass();
        this.f42023a = mediatorLiveData;
        OverlayState overlayState = OverlayState.VISIBLE;
        this.b = overlayState;
        this.f42024c = overlayState;
    }

    public static void b(a aVar) {
        aVar.getClass();
        aVar.b = OverlayState.VISIBLE;
        aVar.f42023a.setValue(new l(new m4(null, 2, true, false)));
    }

    public final void a(boolean z) {
        if (z && this.b == OverlayState.HIDDEN) {
            b(this);
        } else {
            if (this.b != OverlayState.VISIBLE || z) {
                return;
            }
            this.b = OverlayState.HIDDEN;
            this.f42023a.setValue(new l(new m4(null, 6, false, false)));
        }
    }

    public final void c(boolean z) {
        MutableLiveData mutableLiveData = this.f42023a;
        if (z && this.f42024c == OverlayState.HIDDEN) {
            this.f42024c = OverlayState.VISIBLE;
            mutableLiveData.setValue(new l(new g4(true)));
        } else {
            if (this.f42024c != OverlayState.VISIBLE || z) {
                return;
            }
            this.f42024c = OverlayState.HIDDEN;
            mutableLiveData.setValue(new l(new g4(false)));
        }
    }
}
