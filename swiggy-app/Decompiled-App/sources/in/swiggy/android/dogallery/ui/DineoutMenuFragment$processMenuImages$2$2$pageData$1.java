package in.swiggy.android.dogallery.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.f0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dogallery.ui.DineoutMenuFragment$processMenuImages$2$2$pageData$1", f = "DineoutMenuFragment.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/dogallery/ui/e;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/dogallery/ui/e;"}, k = 3, mv = {2, 2, 0})
final class DineoutMenuFragment$processMenuImages$2$2$pageData$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super e>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DineoutMenuFragment f47094a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.imageloading.h f47095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f47096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f47097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextRecognizer f47098f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutMenuFragment$processMenuImages$2$2$pageData$1(DineoutMenuFragment dineoutMenuFragment, Context context, in.swiggy.android.dls.imageloading.h hVar, String str, int i2, TextRecognizer textRecognizer, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47094a = dineoutMenuFragment;
        this.b = context;
        this.f47095c = hVar;
        this.f47096d = str;
        this.f47097e = i2;
        this.f47098f = textRecognizer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DineoutMenuFragment$processMenuImages$2$2$pageData$1(this.f47094a, this.b, this.f47095c, this.f47096d, this.f47097e, this.f47098f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutMenuFragment$processMenuImages$2$2$pageData$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        f fVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        Context context = this.b;
        context.getClass();
        TextRecognizer textRecognizer = this.f47098f;
        int i2 = DineoutMenuFragment.A1;
        this.f47094a.getClass();
        in.swiggy.android.dls.imageloading.h hVar = this.f47095c;
        int i3 = this.f47097e;
        com.bumptech.glide.request.e eVar = null;
        try {
            try {
                try {
                    com.bumptech.glide.request.e eVarA0 = com.bumptech.glide.c.b(context).f(context).k().X(hVar.b(-1, i3, this.f47096d)).a0(i3, i3);
                    try {
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        Bitmap bitmap = (Bitmap) eVarA0.get(10L, timeUnit);
                        List<Text.TextBlock> textBlocks = ((Text) com.bumptech.glide.d.w(textRecognizer.process(InputImage.fromBitmap(bitmap, 0)), 5L, timeUnit)).getTextBlocks();
                        textBlocks.getClass();
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = textBlocks.iterator();
                        while (it.hasNext()) {
                            List<Text.Line> lines = ((Text.TextBlock) it.next()).getLines();
                            lines.getClass();
                            ArrayList arrayList2 = new ArrayList();
                            for (Text.Line line : lines) {
                                Rect boundingBox = line.getBoundingBox();
                                if (boundingBox != null) {
                                    String text = line.getText();
                                    text.getClass();
                                    fVar = new f(text, new Rect(boundingBox));
                                } else {
                                    fVar = null;
                                }
                                if (fVar != null) {
                                    arrayList2.add(fVar);
                                }
                            }
                            f0.u(arrayList2, arrayList);
                        }
                        e eVar2 = new e(bitmap.getWidth(), bitmap.getHeight(), arrayList);
                        com.bumptech.glide.c.b(context).f(context).n(eVarA0);
                        return eVar2;
                    } catch (Exception unused) {
                        eVar = eVarA0;
                        e eVar3 = new e(1, 1, EmptyList.f87280a);
                        if (eVar != null) {
                            com.bumptech.glide.c.b(context).f(context).n(eVar);
                        }
                        return eVar3;
                    } catch (Throwable th2) {
                        th = th2;
                        eVar = eVarA0;
                        if (eVar != null) {
                            com.bumptech.glide.c.b(context).f(context).n(eVar);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception unused2) {
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
