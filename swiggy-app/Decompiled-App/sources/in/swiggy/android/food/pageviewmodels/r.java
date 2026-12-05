package in.swiggy.android.food.pageviewmodels;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.dagger.j4;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50953a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f50954c;

    public /* synthetic */ r(y yVar, int i2, int i3) {
        this.f50953a = i3;
        this.b = yVar;
        this.f50954c = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50953a;
        int i3 = this.f50954c;
        y yVar = this.b;
        switch (i2) {
            case 0:
                ObservableArrayList observableArrayList = yVar.t3;
                if (yVar.R5()) {
                    i3++;
                }
                observableArrayList.subList(i3, observableArrayList.size()).clear();
                break;
            case 1:
                ObservableArrayList observableArrayList2 = yVar.t3;
                if (yVar.R5()) {
                    i3++;
                }
                observableArrayList2.subList(i3, observableArrayList2.size()).clear();
                break;
            default:
                j4.r(yVar.t3, i3);
                break;
        }
        return Unit.f87273a;
    }
}
