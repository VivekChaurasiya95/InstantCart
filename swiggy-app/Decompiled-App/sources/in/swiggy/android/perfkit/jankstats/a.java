package in.swiggy.android.perfkit.jankstats;

import android.app.Activity;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61861a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f61862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.perfkit.jankstats.internal.i f61863d;

    public /* synthetic */ a(String str, Activity activity, in.swiggy.android.perfkit.jankstats.internal.i iVar, int i2) {
        this.f61861a = i2;
        this.b = str;
        this.f61862c = activity;
        this.f61863d = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        int i2 = this.f61861a;
        in.swiggy.android.perfkit.jankstats.internal.i iVar = this.f61863d;
        Activity activity = this.f61862c;
        String str = this.b;
        switch (i2) {
            case 0:
                if (!b.b.containsKey(str) && !activity.isDestroyed()) {
                    iVar.r(activity);
                }
                break;
            default:
                com.moengage.core.internal.cache.b bVar = b.f61868f;
                bVar.getClass();
                str.getClass();
                WeakReference weakReference = (WeakReference) bVar.f23997a.get(str);
                if ((weakReference != null ? (Activity) weakReference.get() : null) == activity && !activity.isDestroyed()) {
                    iVar.s(activity);
                }
                break;
        }
        return Unit.f87273a;
    }
}
