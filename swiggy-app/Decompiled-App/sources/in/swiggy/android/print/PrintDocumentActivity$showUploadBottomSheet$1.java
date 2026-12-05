package in.swiggy.android.print;

import android.os.Bundle;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.print.PrintDocumentActivity$showUploadBottomSheet$1", f = "PrintDocumentActivity.kt", l = {in.swiggy.android.tejas.r.ERROR_CODE_IRCTC_LANDING_FAILURE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PrintDocumentActivity$showUploadBottomSheet$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62298a;
    public final /* synthetic */ PrintDocumentActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f62299c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrintDocumentActivity$showUploadBottomSheet$1(PrintDocumentActivity printDocumentActivity, ArrayList arrayList, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = printDocumentActivity;
        this.f62299c = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PrintDocumentActivity$showUploadBottomSheet$1(this.b, this.f62299c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrintDocumentActivity$showUploadBottomSheet$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62298a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f62298a = 1;
            if (kotlinx.coroutines.n.l(150L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        PrintDocumentActivity printDocumentActivity = this.b;
        if (!printDocumentActivity.getSupportFragmentManager().isStateSaved() && !printDocumentActivity.isFinishing()) {
            int i3 = FileUploadBottomSheetFragment.d2;
            String str = printDocumentActivity.z;
            boolean z = printDocumentActivity.B;
            FileUploadBottomSheetFragment fileUploadBottomSheetFragment = new FileUploadBottomSheetFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("arg_file_infos", this.f62299c);
            if (str != null) {
                bundle.putString("screenName", str);
            }
            bundle.putBoolean("from_share", z);
            fileUploadBottomSheetFragment.setArguments(bundle);
            in.swiggy.android.dodineoutwidgets.di.a.M(fileUploadBottomSheetFragment, printDocumentActivity.getSupportFragmentManager(), "FileUploadBottomSheetFragment", false);
        }
        return Unit.f87273a;
    }
}
