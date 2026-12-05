package in.swiggy.android.compose.instamart.print.composable;

import android.content.Context;
import android.content.Intent;
import in.swiggy.android.tejas.print.data.FileInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.composable.InstamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1$selectedFiles$1", f = "InstamartPrintUploadScreen.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/d0;", "", "Lkotlin/Pair;", "Lin/swiggy/android/tejas/print/data/FileInfo;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
final class InstamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1$selectedFiles$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super List<? extends Pair<? extends FileInfo, ? extends Long>>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f33514a;
    public final /* synthetic */ Intent b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1$selectedFiles$1(Context context, Intent intent, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33514a = context;
        this.b = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1$selectedFiles$1(this.f33514a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartPrintUploadScreenKt$InstamartPrintUploadContent$filePicker$1$1$1$selectedFiles$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        Intent intent = this.b;
        Context context = this.f33514a;
        ArrayList<FileInfo> arrayListJ = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.J(context, intent);
        ArrayList arrayList = new ArrayList(b0.q(arrayListJ, 10));
        for (FileInfo fileInfo : arrayListJ) {
            arrayList.add(new Pair(fileInfo, new Long(in.swiggy.android.widget.rxcards.viewmodels.rdg.h.w(context, fileInfo.getUri()))));
        }
        return arrayList;
    }
}
