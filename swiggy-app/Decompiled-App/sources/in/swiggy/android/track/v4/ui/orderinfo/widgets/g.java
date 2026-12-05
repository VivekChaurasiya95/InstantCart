package in.swiggy.android.track.v4.ui.orderinfo.widgets;

import androidx.compose.runtime.snapshots.s;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f67325a;
    public final /* synthetic */ in.swiggy.android.track.v4.data.trackactions.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.v4.data.trackactions.j f67326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f67327d;

    public g(s sVar, in.swiggy.android.track.v4.data.trackactions.e eVar, in.swiggy.android.track.v4.data.trackactions.j jVar, Function0 function0) {
        this.f67325a = sVar;
        this.b = eVar;
        this.f67326c = jVar;
        this.f67327d = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.track.v4.data.trackactions.e eVar = this.b;
        String str = eVar.f66715a;
        s sVar = this.f67325a;
        Boolean bool = (Boolean) sVar.get(str);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : eVar.f66718e;
        boolean z = !zBooleanValue;
        if (!zBooleanValue) {
            boolean z2 = false;
            for (in.swiggy.android.track.v4.data.trackactions.e eVar2 : this.f67326c.f66747e) {
                String str2 = eVar2.f66715a;
                if (!Intrinsics.e(str2, str)) {
                    Boolean bool2 = (Boolean) sVar.get(str2);
                    if ((bool2 != null ? bool2.booleanValue() : eVar2.f66718e) && eVar2.f66720g.contains(str)) {
                        sVar.put(str2, Boolean.FALSE);
                        z2 = true;
                    }
                }
            }
            if (z2) {
                this.f67327d.invoke();
            }
        }
        sVar.put(str, Boolean.valueOf(z));
        return Unit.f87273a;
    }
}
