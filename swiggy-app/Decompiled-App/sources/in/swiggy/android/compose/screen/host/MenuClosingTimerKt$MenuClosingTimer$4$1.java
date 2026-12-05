package in.swiggy.android.compose.screen.host;

import android.view.View;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuClosingTimerKt$MenuClosingTimer$4$1", f = "MenuClosingTimer.kt", l = {112, 113, ModuleDescriptor.MODULE_VERSION}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuClosingTimerKt$MenuClosingTimer$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f34230a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.animation.core.b f34234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f34235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.menu.header.compose.kit.a f34237i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.u2 f34238j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f34239k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f34240l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuClosingTimerKt$MenuClosingTimer$4$1(in.swiggy.android.widget.menu.header.compose.kit.a aVar, androidx.compose.runtime.u2 u2Var, androidx.compose.animation.core.b bVar, View view, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34237i = aVar;
        this.f34238j = u2Var;
        this.f34239k = bVar;
        this.f34240l = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuClosingTimerKt$MenuClosingTimer$4$1(this.f34237i, this.f34238j, this.f34239k, this.f34240l, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuClosingTimerKt$MenuClosingTimer$4$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0086  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00de  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00de -> B:31:0x00e3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.screen.host.MenuClosingTimerKt$MenuClosingTimer$4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
