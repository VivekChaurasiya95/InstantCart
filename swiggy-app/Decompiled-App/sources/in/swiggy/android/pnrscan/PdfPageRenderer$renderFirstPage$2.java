package in.swiggy.android.pnrscan;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.pnrscan.PdfPageRenderer$renderFirstPage$2", f = "PdfPageRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 2, 0})
final class PdfPageRenderer$renderFirstPage$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Bitmap>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f62179a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f62180c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdfPageRenderer$renderFirstPage$2(Context context, Uri uri, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = context;
        this.f62180c = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        PdfPageRenderer$renderFirstPage$2 pdfPageRenderer$renderFirstPage$2 = new PdfPageRenderer$renderFirstPage$2(this.b, this.f62180c, dVar);
        pdfPageRenderer$renderFirstPage$2.f62179a = obj;
        return pdfPageRenderer$renderFirstPage$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PdfPageRenderer$renderFirstPage$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d0 d0Var = (d0) this.f62179a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.b.getContentResolver().openFileDescriptor(this.f62180c, "r");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                try {
                    try {
                        PdfRenderer pdfRenderer = new PdfRenderer(parcelFileDescriptorOpenFileDescriptor);
                        try {
                            if (pdfRenderer.getPageCount() <= 0) {
                                com.google.android.gms.dynamite.f.S(pdfRenderer, null);
                                parcelFileDescriptorOpenFileDescriptor.close();
                                return null;
                            }
                            PdfRenderer.Page pageOpenPage = pdfRenderer.openPage(0);
                            try {
                                kotlinx.coroutines.n.o(d0Var);
                                int width = pageOpenPage.getWidth();
                                if (width < 1) {
                                    width = 1;
                                }
                                float f2 = 1200.0f / width;
                                int width2 = (int) (pageOpenPage.getWidth() * f2);
                                if (width2 < 1) {
                                    width2 = 1;
                                }
                                int height = (int) (pageOpenPage.getHeight() * f2);
                                if (height < 1) {
                                    height = 1;
                                }
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width2, height, Bitmap.Config.ARGB_8888);
                                pageOpenPage.render(bitmapCreateBitmap, null, null, 1);
                                kotlinx.coroutines.n.n(d0Var.getCoroutineContext());
                                com.google.android.gms.dynamite.f.S(pageOpenPage, null);
                                com.google.android.gms.dynamite.f.S(pdfRenderer, null);
                                parcelFileDescriptorOpenFileDescriptor.close();
                                return bitmapCreateBitmap;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    com.google.android.gms.dynamite.f.S(pageOpenPage, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                com.google.android.gms.dynamite.f.S(pdfRenderer, th3);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                    throw th5;
                } catch (Throwable th6) {
                    com.facebook.appevents.c.j(parcelFileDescriptorOpenFileDescriptor, th5);
                    throw th6;
                }
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
        }
        return null;
    }
}
