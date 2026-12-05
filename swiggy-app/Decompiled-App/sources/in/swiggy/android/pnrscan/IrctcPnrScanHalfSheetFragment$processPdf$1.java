package in.swiggy.android.pnrscan;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import in.swiggy.android.pnrscan_kit.PnrScanSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.pnrscan.IrctcPnrScanHalfSheetFragment$processPdf$1", f = "IrctcPnrScanHalfSheetFragment.kt", l = {230}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IrctcPnrScanHalfSheetFragment$processPdf$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62172a;
    public final /* synthetic */ IrctcPnrScanHalfSheetFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f62173c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IrctcPnrScanHalfSheetFragment$processPdf$1(IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment, Uri uri, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = irctcPnrScanHalfSheetFragment;
        this.f62173c = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IrctcPnrScanHalfSheetFragment$processPdf$1(this.b, this.f62173c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IrctcPnrScanHalfSheetFragment$processPdf$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62172a;
        IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Context contextRequireContext = irctcPnrScanHalfSheetFragment.requireContext();
            contextRequireContext.getClass();
            this.f62172a = 1;
            obj = kotlinx.coroutines.n.D(o0.f88175a, new PdfPageRenderer$renderFirstPage$2(contextRequireContext, this.f62173c, null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null) {
            irctcPnrScanHalfSheetFragment.M1(u.f62223f, PnrScanSource.PDF);
            return Unit.f87273a;
        }
        irctcPnrScanHalfSheetFragment.L1(bitmap, PnrScanSource.PDF);
        return Unit.f87273a;
    }
}
