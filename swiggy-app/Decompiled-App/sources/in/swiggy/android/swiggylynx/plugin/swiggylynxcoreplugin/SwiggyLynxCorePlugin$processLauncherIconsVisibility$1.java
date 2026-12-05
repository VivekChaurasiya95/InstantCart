package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin;

import in.swiggy.android.commons.utils.launchericons.LauncherType;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.launchericons.LauncherIconsPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.utils.s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.SwiggyLynxCorePlugin$processLauncherIconsVisibility$1", f = "SwiggyLynxCorePlugin.kt", l = {2006}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SwiggyLynxCorePlugin$processLauncherIconsVisibility$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65702a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LauncherIconsPayload f65703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f65705e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyLynxCorePlugin$processLauncherIconsVisibility$1(i iVar, LauncherIconsPayload launcherIconsPayload, SwiggyLynxWebView swiggyLynxWebView, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f65703c = launcherIconsPayload;
        this.f65704d = swiggyLynxWebView;
        this.f65705e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SwiggyLynxCorePlugin$processLauncherIconsVisibility$1(this.b, this.f65703c, this.f65704d, this.f65705e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SwiggyLynxCorePlugin$processLauncherIconsVisibility$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LauncherIconsPayload launcherIconsPayload = this.f65703c;
        boolean z = launcherIconsPayload.b;
        String str = launcherIconsPayload.f65772a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65702a;
        i iVar = this.b;
        if (i2 == 0) {
            l.b(obj);
            s sVar = iVar.V;
            this.f65702a = 1;
            if (sVar.i(str, z, false, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        com.swiggy.lynx.webinterface.f.b(this.f65704d, this.f65705e, null, aVar, aVar.serializer(), 2);
        if (Intrinsics.e(str, LauncherType.IM.getIcon())) {
            com.facebook.appevents.internal.e.P(iVar.f65766m, "user_consented_im_launch", Boolean.valueOf(z));
        }
        return Unit.f87273a;
    }
}
