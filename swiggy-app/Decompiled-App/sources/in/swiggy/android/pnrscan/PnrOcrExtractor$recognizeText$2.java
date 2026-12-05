package in.swiggy.android.pnrscan;

import android.graphics.Bitmap;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.f0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.pnrscan.PnrOcrExtractor$recognizeText$2", f = "PnrOcrExtractor.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
final class PnrOcrExtractor$recognizeText$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f62181a;
    public final /* synthetic */ float b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PnrOcrExtractor$recognizeText$2(Bitmap bitmap, float f2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62181a = bitmap;
        this.b = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PnrOcrExtractor$recognizeText$2(this.f62181a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PnrOcrExtractor$recognizeText$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        TextRecognizer client = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
        client.getClass();
        try {
            InputImage inputImageFromBitmap = InputImage.fromBitmap(this.f62181a, 0);
            inputImageFromBitmap.getClass();
            List<Text.TextBlock> textBlocks = ((Text) com.bumptech.glide.d.v(client.process(inputImageFromBitmap))).getTextBlocks();
            textBlocks.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = textBlocks.iterator();
            while (it.hasNext()) {
                List<Text.Line> lines = ((Text.TextBlock) it.next()).getLines();
                lines.getClass();
                f0.u(lines, arrayList);
            }
            float f2 = this.b;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((Text.Line) obj2).getConfidence() >= f2) {
                    arrayList2.add(obj2);
                }
            }
            String strB0 = CollectionsKt.b0(arrayList2, "\n", null, null, new in.swiggy.android.perfkit.jankstats.i(11), 30);
            in.swiggy.android.commons.utils.w.e("IrctcPnrScan", strB0);
            return strB0;
        } finally {
            client.close();
        }
    }
}
