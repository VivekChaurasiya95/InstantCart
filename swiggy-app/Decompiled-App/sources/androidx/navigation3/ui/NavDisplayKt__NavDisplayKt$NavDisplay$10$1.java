package androidx.navigation3.ui;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import in.swiggy.android.compose.screen.host.r4;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.navigation3.ui.NavDisplayKt__NavDisplayKt$NavDisplay$10$1", f = "NavDisplay.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class NavDisplayKt__NavDisplayKt$NavDisplay$10$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f11151a;
    public final /* synthetic */ SnapshotStateList b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavDisplayKt__NavDisplayKt$NavDisplay$10$1(ArrayList arrayList, SnapshotStateList snapshotStateList, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f11151a = arrayList;
        this.b = snapshotStateList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new NavDisplayKt__NavDisplayKt$NavDisplay$10$1(this.f11151a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NavDisplayKt__NavDisplayKt$NavDisplay$10$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        ArrayList arrayList = this.f11151a;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            r4 r4Var = (r4) arrayList.get(i2);
            SnapshotStateList snapshotStateList = this.b;
            ArrayList arrayList2 = new ArrayList(snapshotStateList.size());
            int size2 = snapshotStateList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList2.add(((r4) snapshotStateList.get(i3)).f35499c);
            }
            if (!arrayList2.contains(r4Var.f35499c)) {
                snapshotStateList.add(r4Var);
            }
        }
        return Unit.f87273a;
    }
}
