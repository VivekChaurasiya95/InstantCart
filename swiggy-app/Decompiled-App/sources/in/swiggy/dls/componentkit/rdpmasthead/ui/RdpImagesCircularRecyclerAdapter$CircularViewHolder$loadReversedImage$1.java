package in.swiggy.dls.componentkit.rdpmasthead.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.dls.componentkit.overlay.OverlayGradient;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.componentkit.rdpmasthead.ui.RdpImagesCircularRecyclerAdapter$CircularViewHolder$loadReversedImage$1", f = "RdpImagesCircularRecyclerAdapter.kt", l = {117, 127}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RdpImagesCircularRecyclerAdapter$CircularViewHolder$loadReversedImage$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f81636a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f81637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f81638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f81639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.dls.componentkit.rdpmasthead.datamodels.c f81640f;

    /* JADX INFO: renamed from: in.swiggy.dls.componentkit.rdpmasthead.ui.RdpImagesCircularRecyclerAdapter$CircularViewHolder$loadReversedImage$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.componentkit.rdpmasthead.ui.RdpImagesCircularRecyclerAdapter$CircularViewHolder$loadReversedImage$1$1", f = "RdpImagesCircularRecyclerAdapter.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f81641a;
        public final /* synthetic */ Bitmap b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f81642c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.dls.componentkit.rdpmasthead.datamodels.c f81643d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b bVar, Bitmap bitmap, Context context, in.swiggy.dls.componentkit.rdpmasthead.datamodels.c cVar, d dVar) {
            super(2, dVar);
            this.f81641a = bVar;
            this.b = bitmap;
            this.f81642c = context;
            this.f81643d = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f81641a, this.b, this.f81642c, this.f81643d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            b bVar = this.f81641a;
            in.swiggy.dls.componentkit.databinding.l lVar = bVar.u;
            if (bVar.p() != -1) {
                lVar.x.setImageBitmap(this.b);
                View view = lVar.y;
                OverlayGradient overlayGradient = OverlayGradient.Regular;
                Context context = this.f81642c;
                context.getClass();
                view.setBackground(h0.m(overlayGradient, context));
                kotlin.jvm.functions.c cVar = this.f81643d.f81628e;
                if (cVar != null) {
                    cVar.invoke(new Integer(bVar.p()), null, Boolean.TRUE);
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.dls.componentkit.rdpmasthead.ui.RdpImagesCircularRecyclerAdapter$CircularViewHolder$loadReversedImage$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.componentkit.rdpmasthead.ui.RdpImagesCircularRecyclerAdapter$CircularViewHolder$loadReversedImage$1$2", f = "RdpImagesCircularRecyclerAdapter.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Exception f81644a;
        public final /* synthetic */ in.swiggy.dls.componentkit.rdpmasthead.datamodels.c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b f81645c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Exception exc, in.swiggy.dls.componentkit.rdpmasthead.datamodels.c cVar, b bVar, d dVar) {
            super(2, dVar);
            this.f81644a = exc;
            this.b = cVar;
            this.f81645c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass2(this.f81644a, this.b, this.f81645c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            String strR = g.r(this.f81644a);
            kotlin.jvm.functions.c cVar = this.b.f81628e;
            if (cVar == null) {
                return null;
            }
            cVar.invoke(new Integer(this.f81645c.p()), strR, Boolean.FALSE);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RdpImagesCircularRecyclerAdapter$CircularViewHolder$loadReversedImage$1(Context context, float f2, Bitmap bitmap, b bVar, in.swiggy.dls.componentkit.rdpmasthead.datamodels.c cVar, d dVar) {
        super(2, dVar);
        this.b = context;
        this.f81637c = f2;
        this.f81638d = bitmap;
        this.f81639e = bVar;
        this.f81640f = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new RdpImagesCircularRecyclerAdapter$CircularViewHolder$loadReversedImage$1(this.b, this.f81637c, this.f81638d, this.f81639e, this.f81640f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RdpImagesCircularRecyclerAdapter$CircularViewHolder$loadReversedImage$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0091, code lost:
    
        if (kotlinx.coroutines.n.D(r0, r2, r14) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a4, code lost:
    
        if (r0 == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a6, code lost:
    
        return r8;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.c cVar;
        b bVar;
        Object objD;
        Bitmap bitmap = this.f81638d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f81636a;
        in.swiggy.dls.componentkit.rdpmasthead.datamodels.c cVar2 = this.f81640f;
        b bVar2 = this.f81639e;
        try {
            if (i2 == 0) {
                l.b(obj);
                com.bumptech.glide.c.a(this.b).f14980a.getClass();
                float f2 = this.f81637c;
                bitmap.getWidth();
                bitmap.getHeight();
                Matrix matrix = new Matrix();
                matrix.preScale(1.0f, -1.0f);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                bitmapCreateBitmap.getClass();
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmap.getWidth(), (int) (bitmap.getHeight() * f2));
                bitmapCreateBitmap2.getClass();
                try {
                    bitmapCreateBitmap.recycle();
                } catch (Exception e2) {
                    LogInstrumentation.e("CropTransformation", e2.toString());
                }
                e eVar = o0.f88175a;
                kotlinx.coroutines.android.d dVar = m.f88127a;
                cVar = cVar2;
                bVar = bVar2;
                try {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(bVar, bitmapCreateBitmap2, this.b, cVar, null);
                    this.f81636a = 1;
                } catch (Exception e3) {
                    e = e3;
                    e eVar2 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar2 = m.f88127a;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(e, cVar, bVar, null);
                    this.f81636a = 2;
                    objD = n.D(dVar2, anonymousClass2, this);
                }
            } else if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
                objD = obj;
            }
        } catch (Exception e4) {
            e = e4;
            cVar = cVar2;
            bVar = bVar2;
        }
        return Unit.f87273a;
    }
}
