package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.android.commons.utils.launchericons.LauncherType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$postLauncherGenericEvents$1$1$1", f = "HomeActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$postLauncherGenericEvents$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f57783a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$postLauncherGenericEvents$1$1$1(w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f57783a = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$postLauncherGenericEvents$1$1$1(this.f57783a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$postLauncherGenericEvents$1$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        w wVar = this.f57783a;
        ArrayList arrayList = wVar.V4().f68040a;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                in.swiggy.android.utils.launcher.b bVar = (in.swiggy.android.utils.launcher.b) next;
                String str = bVar.f68042a;
                HashMap map = new HashMap();
                boolean z = bVar.b;
                map.put("im_launched_from", str);
                map.put("isFromPinnedShortcut", Boolean.valueOf(z));
                wVar.e5().a("im_launcher_opened_v2", map);
                LinkedHashMap linkedHashMapI = p0.i(new Pair("isFromPinnedShortcut", String.valueOf(z)));
                if (Intrinsics.e(bVar.f68043c, LauncherType.IM.getIcon())) {
                    linkedHashMapI.put("bl", "IM");
                }
                ((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).a(((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).v(0, "im_launcher", "im_launcher_opened_v2", str, linkedHashMapI));
            }
        }
        wVar.V4().f68041c = false;
        in.swiggy.android.utils.launcher.a aVarV4 = wVar.V4();
        aVarV4.f68040a = null;
        aVarV4.f68041c = false;
        return Unit.f87273a;
    }
}
