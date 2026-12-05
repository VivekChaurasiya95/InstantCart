package in.swiggy.android.compose.instamart.print.composable;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import in.swiggy.android.compose.instamart.print.viewmodel.f0;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import in.swiggy.android.tejas.print.data.FileInfo;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33568a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33569c;

    public /* synthetic */ i(in.swiggy.android.mvvm.aarch.a aVar, Object obj, int i2) {
        this.f33568a = i2;
        this.b = aVar;
        this.f33569c = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f33568a;
        Object obj2 = this.f33569c;
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.compose.instamart.print.viewmodel.k kVar = (in.swiggy.android.compose.instamart.print.viewmodel.k) aVar;
                in.swiggy.android.compose.instamart.print.viewmodel.a aVar2 = (in.swiggy.android.compose.instamart.print.viewmodel.a) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                kVar.getClass();
                aVar2.getClass();
                kVar.S3(aVar2.f33652a, new in.swiggy.android.feature.print.model.f(zBooleanValue));
                break;
            case 1:
                in.swiggy.android.compose.instamart.print.viewmodel.k kVar2 = (in.swiggy.android.compose.instamart.print.viewmodel.k) aVar;
                in.swiggy.android.compose.instamart.print.viewmodel.a aVar3 = (in.swiggy.android.compose.instamart.print.viewmodel.a) obj2;
                f0 f0Var = (f0) obj;
                f0Var.getClass();
                kVar2.getClass();
                aVar3.getClass();
                if (!f0Var.f33680f) {
                    String str = aVar3.f33652a;
                    in.swiggy.android.feature.print.d dVar = kVar2.f33695e;
                    String str2 = f0Var.f33676a;
                    String str3 = f0Var.b;
                    dVar.getClass();
                    kVar2.S3(str, in.swiggy.android.feature.print.d.c(str2, str3));
                }
                break;
            default:
                y yVar = (y) aVar;
                Context context = (Context) obj2;
                ActivityResult activityResult = (ActivityResult) obj;
                activityResult.getClass();
                if (activityResult.f189a == -1) {
                    Intent intent = activityResult.b;
                    if (intent != null) {
                        ArrayList<FileInfo> arrayListJ = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.J(context, intent);
                        if (arrayListJ.isEmpty()) {
                            yVar.d4();
                        } else {
                            ArrayList arrayList = new ArrayList(b0.q(arrayListJ, 10));
                            for (FileInfo fileInfo : arrayListJ) {
                                arrayList.add(new Pair(fileInfo, Long.valueOf(in.swiggy.android.widget.rxcards.viewmodels.rdg.h.w(context, fileInfo.getUri()))));
                            }
                            yVar.e4(arrayList);
                        }
                    }
                } else {
                    yVar.d4();
                }
                break;
        }
        return Unit.f87273a;
    }
}
