package in.swiggy.android.feature.bottombar.l1bottombar;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.appevents.j;
import in.swiggy.android.bottombar.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.interfaces.v;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47789a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(e eVar, int i2) {
        this.f47789a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f47789a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                Lazy lazy = l.f30816a;
                Object obj = eVar.f47800k.get();
                obj.getClass();
                return Integer.valueOf(l.d((IFeatureFlags) obj));
            case 1:
                String value = ((IFeatureFlags) eVar.f47800k.get()).getValue("android_botd_enabled");
                if (value == null) {
                    value = "true";
                }
                return Boolean.valueOf(j.O(value, false));
            case 2:
                return new in.swiggy.android.feature.botd.a(eVar.r, eVar.f47802m, eVar.f47801l, eVar.n, eVar.f47792c);
            default:
                LifecycleOwner lifecycleOwnerC = eVar.f47792c.c();
                v vVar = lifecycleOwnerC instanceof v ? (v) lifecycleOwnerC : null;
                if (vVar != null) {
                    vVar.n0(null);
                }
                return Unit.f87273a;
        }
    }
}
