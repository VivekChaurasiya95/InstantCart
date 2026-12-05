package in.swiggy.android.widget.grid.open.item.v4.compose;

import android.view.Surface;
import android.view.View;
import androidx.camera.camera2.internal.u1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.open.item.v4.compose.OpenItemV4VideoSurfaceKt$OpenItemV4VideoSurface$6$1$1$1", f = "OpenItemV4VideoSurface.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/foundation/r;", "Landroid/view/Surface;", "surface", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "", "<anonymous>", "(Landroidx/compose/foundation/r;Landroid/view/Surface;II)V"}, k = 3, mv = {2, 2, 0})
final class OpenItemV4VideoSurfaceKt$OpenItemV4VideoSurface$6$1$1$1 extends SuspendLambda implements kotlin.jvm.functions.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ androidx.compose.foundation.r f72431a;
    public /* synthetic */ Surface b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f72432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f72433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f72434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int[] f72435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f72436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean[] f72437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g1 f72438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ g1 f72439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h1 f72440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ h1 f72441l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemV4VideoSurfaceKt$OpenItemV4VideoSurface$6$1$1$1(int[] iArr, int[] iArr2, View view, boolean[] zArr, g1 g1Var, g1 g1Var2, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(5, dVar);
        this.f72434e = iArr;
        this.f72435f = iArr2;
        this.f72436g = view;
        this.f72437h = zArr;
        this.f72438i = g1Var;
        this.f72439j = g1Var2;
        this.f72440k = h1Var;
        this.f72441l = h1Var2;
    }

    @Override // kotlin.jvm.functions.e
    public final Object c0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj3).intValue();
        int iIntValue2 = ((Number) obj4).intValue();
        h1 h1Var = this.f72440k;
        h1 h1Var2 = this.f72441l;
        OpenItemV4VideoSurfaceKt$OpenItemV4VideoSurface$6$1$1$1 openItemV4VideoSurfaceKt$OpenItemV4VideoSurface$6$1$1$1 = new OpenItemV4VideoSurfaceKt$OpenItemV4VideoSurface$6$1$1$1(this.f72434e, this.f72435f, this.f72436g, this.f72437h, this.f72438i, this.f72439j, h1Var, h1Var2, (kotlin.coroutines.d) obj5);
        openItemV4VideoSurfaceKt$OpenItemV4VideoSurface$6$1$1$1.f72431a = (androidx.compose.foundation.r) obj;
        openItemV4VideoSurfaceKt$OpenItemV4VideoSurface$6$1$1$1.b = (Surface) obj2;
        openItemV4VideoSurfaceKt$OpenItemV4VideoSurface$6$1$1$1.f72432c = iIntValue;
        openItemV4VideoSurfaceKt$OpenItemV4VideoSurface$6$1$1$1.f72433d = iIntValue2;
        return openItemV4VideoSurfaceKt$OpenItemV4VideoSurface$6$1$1$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [in.swiggy.android.widget.grid.open.item.v4.compose.m0, java.lang.Runnable] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.compose.foundation.r rVar = this.f72431a;
        final Surface surface = this.b;
        int i2 = this.f72432c;
        int i3 = this.f72433d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        final int[] iArr = this.f72434e;
        iArr[0] = i2;
        iArr[1] = i3;
        final int[] iArr2 = this.f72435f;
        final int i4 = iArr2[0] + 1;
        iArr2[0] = i4;
        final boolean[] zArr = this.f72437h;
        final g1 g1Var = this.f72438i;
        final g1 g1Var2 = this.f72439j;
        final h1 h1Var = this.f72440k;
        ?? r15 = new Runnable() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.m0
            @Override // java.lang.Runnable
            public final void run() {
                if (zArr[0]) {
                    if (i4 == iArr2[0]) {
                        Surface surface2 = surface;
                        if (surface2.isValid()) {
                            int[] iArr3 = iArr;
                            int i5 = iArr3[0];
                            u1 u1Var = q0.f72783a;
                            ((s2) g1Var).j(i5);
                            ((s2) g1Var2).j(iArr3[1]);
                            h1Var.setValue(surface2);
                        }
                    }
                }
            }
        };
        this.f72436g.post(r15);
        int[] iArr3 = this.f72434e;
        View view = this.f72436g;
        boolean[] zArr2 = this.f72437h;
        int[] iArr4 = this.f72435f;
        g1 g1Var3 = this.f72438i;
        g1 g1Var4 = this.f72439j;
        n0 n0Var = new n0(iArr3, view, zArr2, i4, iArr4, g1Var3, g1Var4);
        androidx.compose.foundation.s sVar = rVar.f4453a;
        sVar.f4477c = n0Var;
        sVar.f4478d = new j0(view, (m0) r15, iArr4, this.f72441l, zArr2, h1Var, g1Var3, g1Var4);
        return Unit.f87273a;
    }
}
