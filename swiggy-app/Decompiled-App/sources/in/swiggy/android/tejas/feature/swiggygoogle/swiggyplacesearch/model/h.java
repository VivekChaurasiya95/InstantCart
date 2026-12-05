package in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR6\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/swiggygoogle/swiggyplacesearch/model/h;", "", "", "Lin/swiggy/android/tejas/feature/swiggygoogle/swiggyplacesearch/model/i;", "data", "Ljava/util/List;", "a", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/feature/google/googleplacesearch/model/a;", "Lkotlin/collections/ArrayList;", "predictions", "Ljava/util/ArrayList;", "b", "()Ljava/util/ArrayList;", "setPredictions", "(Ljava/util/ArrayList;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class h {

    @SerializedName("data")
    @NotNull
    private List<i> data;

    @SerializedName("predictions")
    private ArrayList<in.swiggy.android.tejas.feature.google.googleplacesearch.model.a> predictions;

    public h() {
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        this.data = emptyList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ArrayList getPredictions() {
        return this.predictions;
    }

    public final ArrayList c(List list) {
        this.predictions = new ArrayList<>();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                i iVar = (i) it.next();
                in.swiggy.android.tejas.feature.google.googleplacesearch.model.a aVar = new in.swiggy.android.tejas.feature.google.googleplacesearch.model.a();
                aVar.k(iVar.getDescription());
                aVar.l(iVar.getPlace_id());
                aVar.i(iVar.getStructured_formatting().getMain_text());
                aVar.h(iVar.getStructured_formatting().getMain_text());
                aVar.j(iVar.getStructured_formatting().getSecondary_text());
                aVar.m(iVar.getTypes());
                ArrayList<in.swiggy.android.tejas.feature.google.googleplacesearch.model.a> arrayList = this.predictions;
                if (arrayList != null) {
                    arrayList.add(aVar);
                }
            }
        }
        return this.predictions;
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
